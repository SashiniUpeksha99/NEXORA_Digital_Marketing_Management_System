package lk.ijse.nexora.controller;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import lk.ijse.nexora.model.core.*;

import java.io.IOException;
import java.time.*;
import java.util.*;
import java.util.function.Supplier;

/** FXML controller for the active database workspace in the NEXORA shell. */
public final class DataWorkspaceController extends VBox {

    private static final ButtonType SAVE = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
    private final Backend backend=AppContext.backend();
    private final Backend.Session session=AppContext.session();

    @FXML
    private Label heading;
    @FXML
    private Label databaseInfo;
    @FXML
    private TabPane tabs;
    @FXML
    private TextField search;

    private final List<Runnable> refreshers=new ArrayList<>();

    public DataWorkspaceController(String title,String...entities) {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/view/DataWorkspace.fxml"));
        loader.setRoot(this);
        loader.setController(this);

        try {
            loader.load();

        } catch (IOException e) {
            throw new IllegalStateException("Could not open the data workspace.",e);
        }

        setSpacing(14);
        setPadding(new Insets(24));
        getStyleClass().add("content-card");
        style(this);

        heading.setText(title);
        heading.getStyleClass().add("workspace-title-"+moduleColor(entities.length==0?"":entities[0]));
        databaseInfo.setText("Connected to "+AppContext.database().displayName());
        databaseInfo.getStyleClass().add("workspace-database-info");
        search.setPromptText("Search records in this module");
        search.setMaxWidth(420);
        search.getStyleClass().add("workspace-search");
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        for(String entity:entities)addEntity(entity);
        search.textProperty().addListener((o,a,b)->
                refreshers.forEach(Runnable::run)
        );
    }

    public void search(String text) {
        search.setText(text);
    }

    private static String moduleColor(String entity) {
        return switch(entity) {
            case "Client","ServiceRequest","RequestItem" -> "client";
            case "Campaign","CampaignAssignment","CampaignSocialAccount","CampaignReport","AdExpense" -> "campaign";
            case "Project","ProjectMember","ProjectTask","Task" -> "project";
            case "Content","ContentVersion","ContentReview","SocialPost" -> "content";
            case "Design","DesignRevision","DesignReview" -> "design";
            case "Invoice","InvoiceItem","Payment","Quotation","QuotationItem","QuotationReview",
                    "Subscription","Package","PackageService","Service" -> "finance";
            case "Employee","EmployeeBiometric","Department","Attendance","LeaveRequest","Payroll","SalaryPayment" -> "people";
            default -> "system";
        };
    }

    private void addEntity(String name) {

        Schema.Entity entity=Schema.entity(name);

        VBox page=new VBox(12);
        page.setPadding(new Insets(16,0,0,0));

        TableView<Map<String,Object>> table=new TableView<>();

        Label emptyMessage=new Label();
        table.setPlaceholder(emptyMessage);
        List<String> fields=visibleFields(entity);
        columns(table,fields);

        Label count=new Label();
        count.getStyleClass().add("workspace-record-count");

        Runnable refresh=()->attempt(()->{
            var all=backend.list(session,name);
            var records=all.stream().filter(this::matches).toList();

            table.setItems(FXCollections.observableArrayList(records));
            count.setText(records.size()+" of "+all.size()+" accessible records");
            emptyMessage.setText(all.isEmpty()?"No accessible "+entity.label().toLowerCase(Locale.ROOT)+" records in "+AppContext.database().displayName()+".":"No records match your search.");
        });

        refreshers.add(refresh);

        FlowPane actions=new FlowPane(8,8);actions.getStyleClass().add("workspace-actions");
        boolean appendOnly=Set.of("Payment","SalaryPayment","ContentVersion","DesignRevision").contains(name);
        boolean readonly=Set.of("AuditLog","Approval","QuotationReview","ContentReview","DesignReview","Invoice","InvoiceItem","Notification").contains(name);
        String role=backend.profile(session).get("role").toString();
        boolean staff=role.equals("ADMIN")||role.equals("MANAGER");
        boolean mayAdd=staff || (role.equals("CLIENT")?Set.of("ServiceRequest","RequestItem").contains(name):Set.of("LeaveRequest","ContentVersion","DesignRevision").contains(name));
        boolean mayEdit=staff || (role.equals("CLIENT")?Set.of("Client","ServiceRequest","RequestItem").contains(name):Set.of("Task","LeaveRequest").contains(name));
        if(role.equals("MANAGER") && Set.of("User","SystemSetting").contains(name)){mayAdd=false;mayEdit=false;}
        if(!readonly&&mayAdd)button(actions,"Add",()->edit(entity,null,refresh));
        if(!readonly && !appendOnly&&mayEdit)button(actions,"Edit",()->edit(entity,selected(table),refresh));
        boolean mayDelete=staff || (role.equals("CLIENT") && Set.of("ServiceRequest","RequestItem").contains(name))
                || (role.equals("EMPLOYEE") && name.equals("LeaveRequest"));
        if(!readonly && !appendOnly && !name.equals("User")&&mayDelete)button(actions,"Delete",()->{
            var row=selected(table);Alert confirm=new Alert(Alert.AlertType.CONFIRMATION,"Delete the selected "+entity.label()+" record?",ButtonType.CANCEL,ButtonType.OK);
            if(confirm.showAndWait().orElse(ButtonType.CANCEL)==ButtonType.OK){backend.delete(session,name,row);refresh.run();}
        });

        button(actions,"View details",()->details(entity,selected(table)));
        button(actions,"Refresh",refresh);
        button(actions,"Export CSV",()->exportCsv(name,table));
        button(actions,"Export Excel",()->exportExcel(name,table));
        button(actions,"Download PDF",()->exportPdf(name,table));

        if(Set.of("Quotation","Content","Design").contains(name)) {
            if(!role.equals("CLIENT"))button(actions,"Submit for review",()->{backend.submit(session,name,id(entity,selected(table)));refresh.run();});
            if(staff||role.equals("CLIENT")) {
                button(actions,"Approve",()->review(table,entity,"APPROVED",refresh));
                button(actions,"Request revision",()->review(table,entity,"REVISION_REQUESTED",refresh));
                button(actions,"Reject",()->review(table,entity,"REJECTED",refresh));
            }
        }
        if(name.equals("Quotation")&&staff) {
            button(actions,"Revise quotation",()->{backend.reviseQuotation(session,id(entity,selected(table)));refresh.run();});
            button(actions,"Convert to invoice",()->{
                var value=text("Invoice due date","Due date (YYYY-MM-DD)",LocalDate.now().plusDays(14).toString());
                if(value.isPresent()){var invoice=backend.convertToInvoice(session,id(entity,selected(table)),LocalDate.parse(value.get()));message("Invoice #"+invoice.get("invoice_id")+" created with a snapshot of the approved items.");}
            });
        }
        if(name.equals("Invoice"))button(actions,"View balance",()->message(backend.invoiceSummary(session,id(entity,selected(table))).toString()));
        if(name.equals("Subscription")&&staff)button(actions,"Bill subscription",()->{var invoice=backend.billSubscription(session,id(entity,selected(table)));message("Invoice #"+invoice.get("invoice_id")+" created.");refresh.run();});
        if(name.equals("LeaveRequest")&&staff) {
            button(actions,"Approve leave",()->{backend.reviewLeave(session,id(entity,selected(table)),true);refresh.run();});
            button(actions,"Reject leave",()->{backend.reviewLeave(session,id(entity,selected(table)),false);refresh.run();});
        }
        if(name.equals("Payroll")&&staff)button(actions,"Process payroll",()->{backend.update(session,name,selected(table),Map.of("status","PROCESSED"));refresh.run();});
        if(name.equals("SocialPost")&&staff)button(actions,"Record published",()->{
            var url=text("Record a manually published post","Public post URL","");if(url.isPresent()){backend.recordPublished(session,id(entity,selected(table)),url.get());refresh.run();}
        });
        if(name.equals("Notification")) {
            button(actions,"Mark read",()->{backend.markNotificationRead(session,id(entity,selected(table)));refresh.run();});
            if(staff)button(actions,"Generate reminders",()->{backend.refreshReminders(session);refresh.run();});
        }
        if(name.equals("User")&&role.equals("ADMIN"))button(actions,"Reset password",()->{
            var password=password("Reset user password");if(password.isPresent())backend.resetPassword(session,id(entity,selected(table)),password.get());
        });
        page.getChildren().addAll(actions,table,count);VBox.setVgrow(table,Priority.ALWAYS);tabs.getTabs().add(new Tab(entity.label(),page));
        refresh.run();
    }

    private boolean matches(Map<String,Object> row) {
        String needle=search.getText().toLowerCase(Locale.ROOT).trim();
        return needle.isEmpty()||row.entrySet().stream().anyMatch(e->
                displayValue(e.getKey(),e.getValue()).toLowerCase(Locale.ROOT).contains(needle));
    }

    private static List<String> visibleFields(Schema.Entity entity) {
        List<String> fields=new ArrayList<>();
        for(String key:entity.keys())if(!key.equals("password_hash"))fields.add(key);
        for(String field:List.of("name","business_name","contact_name","invoice_no","username","title","email","status","active","amount","total","base_price","start_date","due_on","description","requirements"))
            if(entity.columns().stream().anyMatch(column->column.name().equals(field))&&!fields.contains(field)&&fields.size()<5)fields.add(field);
        for(var column:entity.columns())if(fields.size()<5&&!fields.contains(column.name())&&!column.name().equals("password_hash"))fields.add(column.name());
        return fields;
    }
    private void details(Schema.Entity entity,Map<String,Object> record) {
        GridPane grid=new GridPane();grid.getStyleClass().add("record-details");grid.setHgap(20);grid.setVgap(12);grid.setPadding(new Insets(18));
        int row=0;
        for(var column:entity.columns()) {
            if(column.name().equals("password_hash"))continue;
            Label name=new Label(Rules.label(column.name()));name.getStyleClass().add("record-field-name");
            Label value=new Label(displayValue(column.name(),record.get(column.name())));value.getStyleClass().add("record-field-value");value.setWrapText(true);value.setMaxWidth(420);
            grid.add(name,0,row);grid.add(value,1,row++);
        }
        ScrollPane scroll=new ScrollPane(grid);scroll.getStyleClass().add("record-details-scroll");scroll.setFitToWidth(true);scroll.setPrefViewportWidth(650);scroll.setPrefViewportHeight(Math.min(540,row*34+36));
        Alert dialog=new Alert(Alert.AlertType.INFORMATION);dialog.setTitle(entity.label()+" details");
        dialog.setHeaderText(entity.label()+" record");dialog.getDialogPane().setContent(scroll);ThemeManager.styleDialog(dialog);dialog.showAndWait();
    }
    private void review(TableView<Map<String,Object>> table,Schema.Entity entity,String decision,Runnable refresh) {
        var comments=text("Review decision","Comments","");if(comments.isPresent()){backend.review(session,entity.name(),id(entity,selected(table)),decision,comments.get());refresh.run();}
    }
    private void edit(Schema.Entity entity,Map<String,Object> record,Runnable refresh) {
        Dialog<ButtonType> dialog=new Dialog<>();dialog.setTitle((record==null?"Add ":"Edit ")+entity.label());
        ThemeManager.styleDialog(dialog);
        dialog.initOwner(getScene().getWindow());dialog.getDialogPane().getButtonTypes().addAll(SAVE,ButtonType.CANCEL);
        GridPane form=new GridPane();form.setHgap(18);form.setVgap(12);form.setPadding(new Insets(18));
        Map<String,Supplier<Object>> inputs=new LinkedHashMap<>();int row=0;
        String role=backend.profile(session).get("role").toString();
        for(var col:entity.columns()) {
            if(col.generated() || (record!=null && entity.keys().contains(col.name())) || Set.of("recorded_by","updated_by","updated_at","created_at").contains(col.name()))continue;
            String field=col.name();Object value=record==null?null:record.get(field);Node input;
            if(record!=null && role.equals("CLIENT") && entity.name().equals("Client") &&
                    !Set.of("contact_name","email","phone").contains(field))continue;
            if(record!=null && role.equals("EMPLOYEE") && entity.name().equals("Task") && !field.equals("status"))continue;
            var ref=entity.references().stream().filter(r->r.column().equals(field)).findFirst();
            if(field.equals("password_hash")) {
                PasswordField control=new PasswordField();control.setPromptText(record==null?"At least 8 characters":"Leave blank to keep current password");input=control;
                inputs.put(field,()->control.getText().isEmpty()?null:control.getText());
            } else if(ref.isPresent()) {
                ComboBox<Choice> control=new ComboBox<>();control.setMaxWidth(Double.MAX_VALUE);control.getItems().add(new Choice(null,"— None —"));
                for(var parent:backend.list(session,ref.get().table())) {
                    Object key=parent.get(ref.get().target());String label=parent.entrySet().stream().filter(e->Set.of("name","username","business_name","title","description","requirements","brief","period","handle","setting_key").contains(e.getKey())).map(e->Objects.toString(e.getValue(),"")).findFirst().orElse(ref.get().table());
                    if(label.length()>70)label=label.substring(0,70)+"…";
                    Choice choice=new Choice(key,key+" · "+label);control.getItems().add(choice);if(value!=null&&key.toString().equals(value.toString()))control.setValue(choice);
                }
                input=control;inputs.put(field,()->control.getValue()==null?null:control.getValue().id());
            } else if(col.type().equals("BOOLEAN")) {
                CheckBox control=new CheckBox();control.setSelected(value==null?!"FALSE".equalsIgnoreCase(col.defaultValue()):Boolean.TRUE.equals(value));input=control;inputs.put(field,control::isSelected);
            } else if(col.type().equals("DATE")) {
                DatePicker control=new DatePicker(value instanceof LocalDate date?date:null);control.setPromptText("YYYY-MM-DD");input=control;inputs.put(field,control::getValue);
            } else if(!Rules.choices(entity.name(),field).isEmpty()) {
                ComboBox<String> control=new ComboBox<>(FXCollections.observableArrayList(Rules.choices(entity.name(),field)));control.setMaxWidth(Double.MAX_VALUE);
                control.setValue(value==null?control.getItems().getFirst():value.toString());input=control;inputs.put(field,control::getValue);
            } else if(col.type().contains("TEXT")) {
                TextArea control=new TextArea(Objects.toString(value,""));control.setPrefRowCount(3);control.setWrapText(true);input=control;inputs.put(field,control::getText);
            } else {
                String initial=Objects.toString(value,Objects.toString(col.defaultValue(),""));
                if(value==null&&Set.of("version_no","revision_no").contains(field))initial="1";
                if(value==null&&Set.of("paid_at","scheduled_at","reviewed_at").contains(field))initial=LocalDateTime.now().withNano(0).toString();
                TextField control=new TextField(initial);if(col.type().equals("DATETIME"))control.setPromptText("YYYY-MM-DDTHH:MM:SS");
                input=control;inputs.put(field,control::getText);
            }
            Label label=new Label((field.equals("password_hash")?"Password":Rules.label(field))+(col.required()?" *":""));label.setMinWidth(160);
            form.add(label,0,row);form.add(input,1,row++);GridPane.setHgrow(input,Priority.ALWAYS);
        }
        Label error=new Label();error.setWrapText(true);error.setStyle("-fx-text-fill: #b42318;");form.add(error,0,row,2,1);
        ScrollPane scroll=new ScrollPane(form);scroll.setFitToWidth(true);scroll.setPrefViewportWidth(620);scroll.setPrefViewportHeight(Math.min(580,100+row*48));dialog.getDialogPane().setContent(scroll);
        Node save=dialog.getDialogPane().lookupButton(SAVE);
        save.addEventFilter(javafx.event.ActionEvent.ACTION,event->{
            try {
                Map<String,Object> data=new LinkedHashMap<>();inputs.forEach((k,v)->{Object value=v.get();if(!(k.equals("password_hash")&&record!=null&&value==null))data.put(k,value);});
                if(record==null)backend.create(session,entity.name(),data);else backend.update(session,entity.name(),record,data);
            }catch(RuntimeException ex){error.setText(Objects.toString(ex.getMessage(),"Unable to save."));event.consume();}
        });
        if(dialog.showAndWait().orElse(ButtonType.CANCEL)==SAVE)refresh.run();
    }

    private record Choice(Object id,String label) {
        public String toString(){
            return label;
        }
    }

    private void exportCsv(String title,TableView<Map<String,Object>> table) {
        FileChooser chooser=new FileChooser();chooser.setTitle("Export "+title);chooser.setInitialFileName(title+".csv");chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV spreadsheet","*.csv"));
        var file=chooser.showSaveDialog(getScene().getWindow());if(file==null)return;
        try {var rows=businessRows(title,table);Exports.csv(file.toPath(),rows,rows.isEmpty()?table.getColumns().stream().map(c->Objects.toString(c.getUserData())).toList():new ArrayList<>(rows.getFirst().keySet()));message("CSV saved to "+file.getAbsolutePath());}
        catch(java.io.IOException ex){throw new BackendException("Could not write the CSV file.",ex);}
    }
    private void exportExcel(String title,TableView<Map<String,Object>> table) {
        FileChooser chooser=new FileChooser();chooser.setTitle("Export "+title+" to Excel");chooser.setInitialFileName(title+".xlsx");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel workbook","*.xlsx"));
        var file=chooser.showSaveDialog(getScene().getWindow());if(file==null)return;
        try {var rows=businessRows(title,table);Exports.xlsx(file.toPath(),title,rows,rows.isEmpty()?table.getColumns().stream().map(c->Objects.toString(c.getUserData())).toList():new ArrayList<>(rows.getFirst().keySet()));message("Excel file saved to "+file.getAbsolutePath());}
        catch(java.io.IOException ex){throw new BackendException("Could not write the Excel file.",ex);}
    }
    private void exportPdf(String title,TableView<Map<String,Object>> table) {
        FileChooser chooser=new FileChooser();chooser.setTitle("Download "+title+" report");chooser.setInitialFileName(title+"_Report.pdf");chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF report","*.pdf"));
        var file=chooser.showSaveDialog(getScene().getWindow());if(file==null)return;
        if(Set.of("Invoice","Quotation","Payment","SalaryPayment").contains(title)) {
            Map<String,Object> record=selected(table);
            JasperPdf.exportBusinessDocument(file.toPath(),backend,session,title,record);
            message(title+" PDF saved to "+file.getAbsolutePath());
            return;
        }
        var rows=businessRows(title,table);
        JasperPdf.export(file.toPath(),title+" Records",rows);
        message("PDF report saved to "+file.getAbsolutePath());
    }
    private List<Map<String,Object>> businessRows(String title,TableView<Map<String,Object>> table) {
        Schema.Entity reportEntity=Schema.entity(title);
        Map<String,Map<String,String>> names=new HashMap<>();
        for(var reference:reportEntity.references()) {
            try {
                Map<String,String> byId=new HashMap<>();
                for(var parent:backend.list(session,reference.table())) {
                    String label=parent.entrySet().stream()
                            .filter(e->Set.of("business_name","name","username","title","description","period","handle").contains(e.getKey()))
                            .map(e->Objects.toString(e.getValue(),"")).findFirst().orElse(reference.table());
                    byId.put(Objects.toString(parent.get(reference.target())),label);
                }
                names.put(reference.column(),byId);
            } catch(BackendException ignored) { /* Keep this relation private for the current role. */ }
        }
        List<Map<String,Object>> rows=new ArrayList<>();
        for(Map<String,Object> record:table.getItems()) {
            Map<String,Object> visible=new LinkedHashMap<>();
            for(var field:record.entrySet()) {
                String key=field.getKey();
                if(Set.of("password_hash","template_ref","finger_code").contains(key) || reportEntity.keys().contains(key))continue;
                var reference=reportEntity.references().stream().filter(r->r.column().equals(key)).findFirst();
                if(reference.isPresent()) {
                    String label=names.getOrDefault(key,Map.of()).get(Objects.toString(field.getValue()));
                    if(label!=null)visible.put(reference.get().table(),label);
                } else if(!key.endsWith("_id"))visible.put(key,displayValue(key,field.getValue()));
            }
            rows.add(visible);
        }
        return rows;
    }
    static List<Map<String,Object>> displayRows(TableView<Map<String,Object>> table) {
        List<Map<String,Object>> rows=new ArrayList<>();
        for(Map<String,Object> row:table.getItems()) {
            Map<String,Object> visible=new LinkedHashMap<>();
            for(TableColumn<Map<String,Object>,?> column:table.getColumns()) {
                String field=Objects.toString(column.getUserData());
                Object value=row.get(field);
                visible.put(field,value==null?"":displayValue(field,value));
            }
            rows.add(visible);
        }
        return rows;
    }
    static void columns(TableView<Map<String,Object>> table,List<String> fields) {
        table.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        table.setMaxWidth(Double.MAX_VALUE);
        table.getColumns().clear();
        double totalWidth=fields.stream().mapToDouble(DataWorkspaceController::columnWidth).sum();
        for(String field:fields) {
            TableColumn<Map<String,Object>,String> column=new TableColumn<>(Rules.label(field));
            column.setUserData(field);
            double width=columnWidth(field);
            column.setMinWidth(field.endsWith("_id") ? 80 : Math.min(width, 125));
            column.prefWidthProperty().bind(table.widthProperty().subtract(19).multiply(width/totalWidth));
            column.setMaxWidth(Double.MAX_VALUE);
            column.setCellValueFactory(cell->new ReadOnlyStringWrapper(displayValue(field,cell.getValue().get(field))));
            column.setCellFactory(col->new TableCell<>() {
                @Override protected void updateItem(String value,boolean empty) {
                    super.updateItem(value,empty);
                    getStyleClass().removeAll("active-indicator","disabled-indicator");
                    setText(empty?null:value);
                    setAlignment(columnAlignment(field));
                    setTextOverrun(OverrunStyle.ELLIPSIS);
                    setTooltip(!empty && value!=null && value.length()>36?new Tooltip(value):null);
                    if(!empty && field.equalsIgnoreCase("active"))
                        getStyleClass().add("Active".equals(value)?"active-indicator":"disabled-indicator");
                }
            });
            table.getColumns().add(column);
        }
    }
    private static String displayValue(String field,Object value) {
        if(value==null)return "—";
        if(field.equalsIgnoreCase("active")) {
            boolean active=Boolean.TRUE.equals(value) || value instanceof Number number && number.intValue()!=0
                || "true".equalsIgnoreCase(value.toString()) || "1".equals(value.toString());
            return active?"Active":"Disabled";
        }
        if(value instanceof Boolean yes)return yes?"Yes":"No";
        return value.toString();
    }
    private static Pos columnAlignment(String field) {
        String name=field.toLowerCase(Locale.ROOT);
        if(name.equals("active") || name.endsWith("_id") || name.equals("id") || name.equals("status")
                || name.equals("role") || name.equals("type") || name.equals("priority") || name.equals("stage")
                || name.equals("decision") || name.equals("platform") || name.equals("period")
                || name.endsWith("_date") || name.endsWith("_at") || name.endsWith("_on") || name.equals("deadline"))return Pos.CENTER;
        if(name.matches(".*(amount|price|fee|budget|salary|discount|revenue|cost|balance|quantity|rate|count|reach|clicks|impressions|conversions|progress|roi|ctr).*"))return Pos.CENTER_RIGHT;
        return Pos.CENTER_LEFT;
    }
    private static double columnWidth(String field) {
        String name=field.toLowerCase(Locale.ROOT);
        double base;
        if(name.equals("active"))base=112;
        else if(name.endsWith("_id") || name.equals("id"))base=112;
        else if(name.contains("description") || name.contains("requirements") || name.contains("brief") || name.contains("comments"))base=300;
        else if(name.contains("email") || name.contains("url") || name.contains("uri"))base=250;
        else if(name.contains("name") || name.contains("title"))base=230;
        else if(columnAlignment(field)==Pos.CENTER_RIGHT)base=155;
        else if(columnAlignment(field)==Pos.CENTER)base=165;
        else base=180;
        return Math.max(base,Math.min(280,Rules.label(field).length()*9.0+28));
    }
    private Map<String,Object> selected(TableView<Map<String,Object>> table) {var row=table.getSelectionModel().getSelectedItem();if(row==null)throw new BackendException("Select a record first.");return row;}
    private long id(Schema.Entity entity,Map<String,Object> row) {return ((Number)row.get(entity.keys().getFirst())).longValue();}
    private static void button(FlowPane pane,String text,Runnable action) {
        Button button=new Button(text);
        button.getStyleClass().addAll("workspace-action",switch(text) {
            case "Add" -> "action-add";
            case "Edit" -> "action-edit";
            case "Delete" -> "action-delete";
            case "View details" -> "action-view";
            case "Refresh" -> "action-refresh";
            case "Export CSV" -> "action-csv";
            case "Download PDF" -> "action-pdf";
            default -> "action-review";
        });
        button.setOnAction(e->attempt(action));pane.getChildren().add(button);
    }
    public static void attempt(Runnable action) {try{action.run();}catch(RuntimeException ex){Alert dialog=new Alert(Alert.AlertType.ERROR,Objects.toString(ex.getMessage(),"The operation failed."),ButtonType.OK);ThemeManager.styleDialog(dialog);dialog.showAndWait();}}
    public static void message(String text) {Alert dialog=new Alert(Alert.AlertType.INFORMATION,text,ButtonType.OK);ThemeManager.styleDialog(dialog);dialog.showAndWait();}
    private Optional<String> text(String title,String header,String value) {TextInputDialog dialog=new TextInputDialog(value);dialog.setTitle(title);dialog.setHeaderText(header);dialog.initOwner(getScene().getWindow());ThemeManager.styleDialog(dialog);return dialog.showAndWait();}
    static Optional<String> password(String title) {
        Dialog<String> dialog=new Dialog<>();dialog.setTitle(title);
        ThemeManager.styleDialog(dialog);
        PasswordField field=new PasswordField();field.setPromptText("At least 8 characters");
        dialog.getDialogPane().setContent(field);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK,ButtonType.CANCEL);
        dialog.setResultConverter(button->button==ButtonType.OK?field.getText():null);
        return dialog.showAndWait();
    }
    public static Node reports() {
        return loadView("/view/DatabaseReports.fxml");
    }

    public static Node overview() {
        return loadView("/view/DatabaseOverview.fxml");
    }

    private static Node loadView(String path) {
        try {
            return FXMLLoader.load(DataWorkspaceController.class.getResource(path));

        }catch(IOException e){
            throw new IllegalStateException("Could not open "+path,e);}
    }

    static void style(VBox box) {
        box.getStyleClass().add("database-workspace");
        box.getStylesheets().add(DataWorkspaceController.class.getResource("/css/backend.css").toExternalForm());
        ThemeManager.applyWorkspace(box);
    }
}
