package lk.ijse.nexora.controller;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import lk.ijse.nexora.model.core.AppContext;

public class RoleDashboardSupport {

    private RoleDashboardSupport() {
    }

    public static void attach(TextField search, Map<String, String> pages, String home, boolean manager) {
        search.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                Platform.runLater(() -> connect(search, pages, home, manager));
            }
        });
        if (search.getScene() != null) {
            Platform.runLater(() -> connect(search, pages, home, manager));
        }
    }

    private static void connect(TextField search, Map<String, String> pages, String home, boolean manager) {
        Node shell = search;
        while (shell != null && !shell.getStyleClass().contains("dashboard-root")) {
            shell = shell.getParent();
        }
        if (shell == null) {
            return;
        }
        VBox main = (VBox) shell.lookup(".dashboard-main");
        HBox layout = (HBox) ((StackPane) shell).getChildren().get(0);
        VBox sidebar = (VBox) layout.getChildren().get(0);
        StackPane navigationHolder = (StackPane) sidebar.getChildren().stream()
                .filter(node -> node instanceof StackPane)
                .findFirst()
                .orElseThrow();
        VBox navigation = (VBox) navigationHolder.getChildren().get(0);
        ScrollPane navigationScroll = new ScrollPane(navigation);
        navigationScroll.setFitToWidth(true);
        navigationScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        navigationScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        navigationScroll.setMinHeight(0);
        navigationScroll.setStyle("-fx-background: #172554; -fx-background-color: #172554; -fx-border-color: transparent;");
        navigationHolder.getChildren().setAll(navigationScroll);
        navigationHolder.setMinHeight(0);
        navigationHolder.setPrefHeight(0);
        VBox.setVgrow(navigationHolder, Priority.ALWAYS);
        sidebar.setMinHeight(0);
        main.setMinHeight(0);
        layout.setMinHeight(0);
        ((StackPane) shell).setMinHeight(0);
        StackPane content = (StackPane) main.getChildren().get(1);
        content.setId(manager ? "AdminDashBoardLoder" : "RoleContent");
        content.setMinSize(0, 0);
        main.setMinSize(0, 0);
        Map<String,Object> profile = AppContext.backend().profile(AppContext.session());
        for (Node node : shell.lookupAll(".profile-name")) {
            if (node instanceof javafx.scene.control.Label label) label.setText(String.valueOf(profile.get("username")));
        }
        for (Node node : shell.lookupAll(".profile-role")) {
            if (node instanceof javafx.scene.control.Label label) label.setText(String.valueOf(profile.get("role")));
        }
        search.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!content.getChildren().isEmpty() && content.getChildren().getFirst() instanceof DataWorkspaceController view) {
                view.search(newValue);
            }
        });

        for (Node node : navigation.getChildren()) {
            if (node instanceof Button button && pages.containsKey(button.getText().trim())) {
                String role = String.valueOf(profile.get("role"));
                if (button.getText().contains("AI Assistant") ||
                        (role.equals("MANAGER") && (button.getText().contains("Users & Access") ||
                                button.getText().contains("Audit Trail") || button.getText().contains("Settings")))) {
                    button.setVisible(false);
                    button.setManaged(false);
                    continue;
                }
                String page = pages.get(button.getText().trim());
                button.setOnAction(event -> {
                    show(button, page);
                    for (Node other : navigation.getChildren()) {
                        if (other instanceof Button item) {
                            item.getStyleClass().remove("active");
                        }
                    }
                    button.getStyleClass().add("active");
                });
            }
        }

        for (Node node : shell.lookupAll(".notification-button")) {
            if (node instanceof Button button) {
                String page = pages.get("Notifications");
                if (page != null) {
                    button.setOnAction(event -> show(button, page));
                }
            }
        }

        for (Node node : shell.lookupAll(".logout-button")) {
            if (node instanceof Button button) {
                button.setOnAction(event -> logOut(button));
            }
        }

        show(search, home);
    }

    public static void show(Node source, String page) {
        if (source.getScene() == null) {
            return;
        }
        Node found = source.getScene().getRoot().lookup("#RoleContent");
        if (found == null) {
            found = source.getScene().getRoot().lookup("#AdminDashBoardLoder");
        }
        if (!(found instanceof StackPane content)) {
            return;
        }
        try {
            Node workspace = workspace(page);
            Parent view = workspace instanceof Parent parent ? parent
                    : FXMLLoader.load(RoleDashboardSupport.class.getResource("/view/" + page + ".fxml"));
            content.getChildren().setAll(view);
            StackPane.setAlignment(view, javafx.geometry.Pos.TOP_LEFT);
        } catch (IOException | RuntimeException exception) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Unable to open page");
            alert.setHeaderText(page);
            alert.setContentText(exception.getMessage());
            alert.show();
        }
    }

    private static Node workspace(String page) {
        return switch (page) {
            case "ManagerOverview", "ClientOverview", "EmployeeOverview" -> DataWorkspaceController.overview();
            case "ReportContainer", "ClientReports" -> DataWorkspaceController.reports();
            case "ClientAccountsContainer" -> new DataWorkspaceController("Clients", "Client", "ServiceRequest", "RequestItem");
            case "ServicePackageSubscriptionContainer" -> new DataWorkspaceController("Services & Packages", "Service", "Package", "PackageService", "Subscription");
            case "QuotationContainer" -> new DataWorkspaceController("Quotations", "ServiceRequest", "RequestItem", "Quotation", "QuotationItem", "Approval");
            case "CampaignContainer" -> new DataWorkspaceController("Campaigns", "Campaign", "CampaignAssignment", "AdExpense", "CampaignReport");
            case "SocialMediaContainer" -> new DataWorkspaceController("Social Media", "SocialAccount", "CampaignSocialAccount", "SocialPost");
            case "ContentCalenderContainer" -> new DataWorkspaceController("Content Calendar", "SocialPost", "Content", "ContentVersion");
            case "ContentManagementContainer" -> new DataWorkspaceController("Content & Approvals", "Content", "ContentVersion", "Approval");
            case "GraphicDesignerContainer" -> new DataWorkspaceController("Graphic Design", "Design", "DesignRevision", "Approval");
            case "ProjectAndTaskContainer" -> new DataWorkspaceController("Projects & Tasks", "Project", "ProjectMember", "Task", "ProjectTask");
            case "EmployeeContainer" -> new DataWorkspaceController("Employees", "Employee", "Department", "Attendance", "LeaveRequest", "Payroll", "SalaryPayment");
            case "KpiAnalyticsContainer" -> new DataWorkspaceController("KPI & Analytics", "CampaignReport");
            case "BudgetRoiContainer" -> new DataWorkspaceController("Budget & ROI", "AdExpense", "CampaignReport");
            case "InvoicePaymentContainer" -> new DataWorkspaceController("Invoices & Payments", "Invoice", "InvoiceItem", "Payment");
            case "NotificationContainer", "ClientNotifications", "EmployeeNotifications" -> new DataWorkspaceController("Notifications", "Notification");
            case "ManagerServiceRequests" -> new DataWorkspaceController("Service Requests", "ServiceRequest", "RequestItem");
            case "ManagerApprovalQueue" -> new DataWorkspaceController("Approval Queue", "Quotation", "Content", "Design", "Approval");
            case "ManagerLeaveRequests" -> new DataWorkspaceController("Leave Requests", "LeaveRequest");
            case "ManagerOperations" -> new DataWorkspaceController("Operations", "Campaign", "Project", "Task");
            case "ManagerPerformance" -> new DataWorkspaceController("Performance", "CampaignReport", "AdExpense");
            case "ClientRequests", "ClientRequestForm" -> new DataWorkspaceController("My Requests", "ServiceRequest", "RequestItem");
            case "ClientQuotations", "ClientQuotationReview" -> new DataWorkspaceController("Quotations", "Quotation", "QuotationItem", "Approval");
            case "ClientCampaigns", "ClientCampaignPerformance" -> new DataWorkspaceController("Campaigns", "Campaign", "Project", "Task");
            case "ClientCreativeReviews", "ClientCreativeReview" -> new DataWorkspaceController("Creative Reviews", "Content", "ContentVersion", "Design", "DesignRevision", "Approval");
            case "ClientInvoices", "ClientInvoiceDetail", "ClientPaymentHistory", "ClientPaymentInstructions" -> new DataWorkspaceController("Invoices & Payments", "Invoice", "InvoiceItem", "Payment");
            case "ClientProfile" -> new DataWorkspaceController("My Profile", "Client");
            case "EmployeeTasks", "EmployeeTaskDetails" -> new DataWorkspaceController("My Tasks", "Task", "Project", "ProjectTask");
            case "EmployeeContent", "EmployeeContentSubmission" -> new DataWorkspaceController("Content", "Content", "ContentVersion");
            case "EmployeeDesign", "EmployeeDesignRevision" -> new DataWorkspaceController("Graphic Design", "Design", "DesignRevision");
            case "EmployeeSocialMedia", "EmployeeSocialPostForm" -> new DataWorkspaceController("Social Media", "SocialPost", "ContentVersion");
            case "EmployeeCalendar" -> new DataWorkspaceController("Calendar", "Task", "Content", "Design");
            case "EmployeeAttendancePage" -> new DataWorkspaceController("Attendance", "Attendance");
            case "EmployeeLeave", "EmployeeLeaveForm" -> new DataWorkspaceController("Leave Requests", "LeaveRequest");
            case "EmployeePayslips", "EmployeePayslipDetail" -> new DataWorkspaceController("My Payslips", "Payroll", "SalaryPayment");
            case "EmployeeReports" -> new DataWorkspaceController("My Work", "Task", "Content", "Design");
            case "EmployeeProfile" -> new DataWorkspaceController("My Profile", "Employee");
            default -> null;
        };
    }

    private static void logOut(Button source) {
        try {
            AppContext.signOut();
            Parent view = FXMLLoader.load(RoleDashboardSupport.class.getResource("/view/LogIn.fxml"));
            Scene scene = new Scene(view, 1000, 600);
            scene.getStylesheets().add(RoleDashboardSupport.class.getResource("/css/base.css").toExternalForm());
            ThemeManager.apply(scene);
            Stage stage = (Stage) source.getScene().getWindow();
            stage.setMaximized(false);
            stage.setScene(scene);
            stage.show();
        } catch (IOException exception) {
            Alert alert = new Alert(Alert.AlertType.ERROR, exception.getMessage());
            alert.show();
        }
    }

    public static Map<String, String> pages(String... names) {
        Map<String, String> pages = new LinkedHashMap<>();
        for (int index = 0; index < names.length; index += 2) {
            pages.put(names[index], names[index + 1]);
        }
        return pages;
    }
}
