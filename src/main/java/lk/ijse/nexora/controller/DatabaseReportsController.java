package lk.ijse.nexora.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import lk.ijse.nexora.model.core.AppContext;
import lk.ijse.nexora.model.core.BackendException;
import lk.ijse.nexora.model.core.Exports;
import lk.ijse.nexora.model.core.Reports;
import lk.ijse.nexora.model.core.JasperPdf;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class DatabaseReportsController implements Initializable {
    @FXML private VBox root;
    @FXML private ComboBox<String> selector;
    @FXML private TableView<Map<String,Object>> table;
    @FXML private Label databaseInfo;
    @FXML private Label recordCount;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        DataWorkspaceController.style(root);
        databaseInfo.setText("Connected to "+AppContext.database().displayName());
        table.setPlaceholder(new Label("No report rows for the selected report in this database."));
        selector.setItems(FXCollections.observableArrayList(Reports.NAMES));
        selector.getSelectionModel().selectFirst();
        selector.setOnAction(event->refresh());
        refresh();
    }

    @FXML
    private void refreshOnAction(ActionEvent event) {
        refresh();

    }

    private void refresh() {
        DataWorkspaceController.attempt(()->{
            var records=Reports.build(AppContext.backend(),AppContext.session(),selector.getValue());
            table.setItems(FXCollections.observableArrayList(records));
            DataWorkspaceController.columns(table,records.isEmpty()?List.of():new ArrayList<>(records.getFirst().keySet()));
            recordCount.setText(records.size()+" records. Analytics use manually entered campaign reports.");
        });
    }

    @FXML
    private void exportOnAction(ActionEvent event) {
        DataWorkspaceController.attempt(()->{
            FileChooser chooser=new FileChooser();
            chooser.setInitialFileName(selector.getValue()+".csv");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV spreadsheet","*.csv"));
            var file=chooser.showSaveDialog(root.getScene().getWindow());
            if(file==null)return;
            try {
                Exports.csv(file.toPath(),DataWorkspaceController.displayRows(table),
                    table.getColumns().stream().map(column->column.getUserData().toString()).toList());
                DataWorkspaceController.message("Export saved to "+file.getAbsolutePath());
            } catch(IOException ex) {throw new BackendException("Could not export report.",ex);}
        });
    }

    @FXML
    private void exportExcelOnAction(ActionEvent event) {
        DataWorkspaceController.attempt(()->{
            FileChooser chooser=new FileChooser();
            chooser.setInitialFileName(selector.getValue().replace(' ','_')+".xlsx");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel workbook","*.xlsx"));
            var file=chooser.showSaveDialog(root.getScene().getWindow());
            if(file==null)return;
            var rows=Reports.build(AppContext.backend(),AppContext.session(),selector.getValue());
            List<String> columns=rows.isEmpty()?table.getColumns().stream().map(column->column.getUserData().toString()).toList()
                    :new ArrayList<>(rows.getFirst().keySet());
            try {
                Exports.xlsx(file.toPath(),selector.getValue(),rows,columns);
                DataWorkspaceController.message("Excel report saved to "+file.getAbsolutePath());
            } catch(IOException ex) {throw new BackendException("Could not export Excel report.",ex);}
        });
    }

    @FXML
    private void exportPdfOnAction(ActionEvent event) {
        DataWorkspaceController.attempt(() -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Export Jasper report");
            chooser.setInitialFileName(selector.getValue().replaceAll("[^A-Za-z0-9]", "_") + ".pdf");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF report", "*.pdf"));
            var file = chooser.showSaveDialog(root.getScene().getWindow());
            if (file == null) return;
            var records = Reports.build(AppContext.backend(), AppContext.session(), selector.getValue());
            JasperPdf.export(file.toPath(), selector.getValue(), records);
            DataWorkspaceController.message("Jasper report saved to " + file.getAbsolutePath());
        });
    }
}
