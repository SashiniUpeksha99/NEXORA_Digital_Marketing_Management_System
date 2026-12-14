package lk.ijse.nexora.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class ManagerDashBoardContainerController  implements Initializable {

    @FXML
    private HBox searchContainer;

    @FXML
    private TextField txtGlobalSearch;

    @FXML
    private Label lblDate;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ThemeManager.install(txtGlobalSearch);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        lblDate.setText(LocalDate.now().format(formatter));

        txtGlobalSearch.focusedProperty().addListener(
                (observable, oldValue, focused) -> {
                    if (focused) {
                        searchContainer.getStyleClass().add("focused-search");
                    } else {
                        searchContainer.getStyleClass().remove("focused-search");
                    }

                }
        );
        RoleDashboardSupport.attach(txtGlobalSearch, RoleDashboardSupport.pages(
                "DashBoard", "ManagerOverview",
                "Clients", "ClientAccountsContainer",
                "Services & Packages", "ServicePackageSubscriptionContainer",
                "Quotations", "QuotationContainer",
                "Campaigns", "CampaignContainer",
                "Social Media", "SocialMediaContainer",
                "Content Calendar", "ContentCalenderContainer",
                "Content & Approvals", "ContentManagementContainer",
                "Graphic Design", "GraphicDesignerContainer",
                "Projects & Tasks", "ProjectAndTaskContainer",
                "Employees", "EmployeeContainer",
                "KPI & Analytics", "KpiAnalyticsContainer",
                "Budget & ROI", "BudgetRoiContainer",
                "Invoices & Payments", "InvoicePaymentContainer",
                "Reports", "ReportContainer",
                "Notifications", "NotificationContainer",
                "AI Assistant", "AiAssistant",
                "Users & Access", "UserAccountsContainer",
                "Audit Trail", "AuditTrail",
                "Settings", "SettingsContainer"
        ), "ManagerOverview", true);
    }
}
