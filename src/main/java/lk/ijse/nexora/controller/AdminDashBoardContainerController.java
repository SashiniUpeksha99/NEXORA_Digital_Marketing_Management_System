package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class AdminDashBoardContainerController implements Initializable {
    @FXML private Label lblProfileName;
    @FXML private Label lblProfileRole;
    @FXML private VBox sidebarNavigation;
    private void showModule(String... entities) {
        DataWorkspaceController.attempt(() -> {
            txtGlobalSearch.clear();
            var workspace = new DataWorkspaceController(lk.ijse.nexora.model.core.Schema.entity(entities[0]).label(), entities);
            AdminDashBoardLoder.getChildren().setAll(workspace);
        });
    }

    @FXML
    private Label lblDate;

    @FXML
    private HBox searchContainer;

    @FXML
    private TextField txtGlobalSearch;

    @FXML
    private StackPane AdminDashBoardLoder;

    @FXML
    private Button btnLogOut;

    @FXML
    private Button btnUserAction;

    @FXML
    private Button btnSettings;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ThemeManager.install(txtGlobalSearch);
        var profile = lk.ijse.nexora.model.core.AppContext.backend().profile(lk.ijse.nexora.model.core.AppContext.session());
        lblProfileName.setText(profile.get("username").toString());
        lblProfileRole.setText(profile.get("role").toString());
        String role=profile.get("role").toString();
        for(Node node:sidebarNavigation.getChildren())if(node instanceof Button button) {
            String title=button.getText().trim();
            boolean visible=true;
            if(title.equals("AI Assistant"))visible=false;
            if(!role.equals("ADMIN") && java.util.Set.of("Users & Access","Audit Trail","Settings").contains(title))visible=false;
            if(java.util.Set.of("CLIENT","EMPLOYEE").contains(role) && java.util.Set.of("Budget & ROI").contains(title))visible=false;
            if(role.equals("EMPLOYEE") && java.util.Set.of("Clients","Quotations","Invoices & Payments","Social Media","Content Calendar","KPI & Analytics").contains(title))visible=false;
            button.setVisible(visible);button.setManaged(visible);
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        lblDate.setText(LocalDate.now().format(formatter));
        AdminDashBoardLoder.getChildren().setAll(DataWorkspaceController.overview());
        txtGlobalSearch.textProperty().addListener((o,a,b) -> {
            if (!AdminDashBoardLoder.getChildren().isEmpty() && AdminDashBoardLoder.getChildren().getFirst() instanceof DataWorkspaceController view) view.search(b);
        });


        txtGlobalSearch.focusedProperty().addListener(
                (observable, oldValue, focused) -> {
                    if (focused) {
                        searchContainer.getStyleClass().add("focused-search");
                    } else {
                        searchContainer.getStyleClass().remove("focused-search");
                    }
                }
        );
    }

    @FXML
    void adminAgencyOverviewOnAction(ActionEvent event) throws IOException {
        AdminDashBoardLoder.getChildren().setAll(DataWorkspaceController.overview());
    }

    @FXML
    void userAccessOnAction(ActionEvent event) throws IOException {
        showModule("User");
    }

    @FXML
    void clientsContainerOnAction(ActionEvent event) throws IOException {
        showModule("Client", "ServiceRequest", "RequestItem");
    }

    @FXML
    void EmployeeContainerOnAction(ActionEvent event) throws IOException {
        showModule("Employee", "Department", "Attendance", "LeaveRequest", "Payroll", "SalaryPayment");
    }

    @FXML
    void servicesPackagesSubscriptionsContainerOnAction(ActionEvent event) throws IOException {
        showModule("Service", "Package", "PackageService", "Subscription");
    }

    @FXML
    void NotificationContainerOnAction(ActionEvent event) throws IOException {
        showModule("Notification");
    }

    @FXML
    void aiAssistantContainerOnAction(ActionEvent event) throws IOException {
        // External integrations are outside this local application.
    }

    @FXML
    void auditTrailContainerOnAction(ActionEvent event) throws IOException {
        showModule("AuditLog");
    }

    @FXML
    void settingsContainerOnAction(ActionEvent event) throws IOException {
        showModule("SystemSetting");
    }

    @FXML
    void adminLogOutOnAction(ActionEvent event) throws IOException {
        lk.ijse.nexora.model.core.AppContext.signOut();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LogIn.fxml"));

        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        ThemeManager.apply(scene);

        stage.setMaximized(false);   // property eka reset karanawa
        stage.setScene(scene);
        stage.sizeToScene();         // login scene eke size ekata
        stage.centerOnScreen();      // screen eke mediyata
        stage.show();
    }

    @FXML
    void budgetRoiOnAction(ActionEvent event) {
        showModule("AdExpense", "CampaignReport");
    }

    @FXML
    void campaignsOnAction(ActionEvent event) throws IOException {
        showModule("Campaign", "CampaignAssignment", "CampaignSocialAccount", "AdExpense", "CampaignReport");
    }

    @FXML
    void contentAndApprovalsOnAction(ActionEvent event) throws IOException {
        showModule("Content", "ContentVersion", "Approval");
    }

    @FXML
    void contentCalendarOnAction(ActionEvent event) throws IOException {
        showModule("SocialPost", "Content", "ContentVersion");
    }

    @FXML
    void graphicDesignOnAction(ActionEvent event) throws IOException {
        showModule("Design", "DesignRevision", "Approval");
    }

    @FXML
    void invoicePaymentOnAction(ActionEvent event) {
        showModule("Invoice", "InvoiceItem", "Payment");
    }

    @FXML
    void kpiAnalyticsOnAction(ActionEvent event) {
        showModule("CampaignReport");
    }

    @FXML
    void projectTasksOnAction(ActionEvent event) throws IOException {
        showModule("Project", "ProjectMember", "Task", "ProjectTask");
    }


    @FXML
    void quotationsOnAction(ActionEvent event) throws IOException {
        showModule("ServiceRequest", "RequestItem", "Quotation", "QuotationItem", "Approval");
    }

    @FXML
    void reportsOnAction(ActionEvent event) throws IOException {
        AdminDashBoardLoder.getChildren().setAll(DataWorkspaceController.reports());
    }

    @FXML
    void socialMediaOnAction(ActionEvent event) throws IOException {
        showModule("SocialAccount", "CampaignSocialAccount", "SocialPost");
    }
}

