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

public class ClientDashBoardContainerController implements Initializable {
    @FXML
    private Label lblDate;

    @FXML
    private HBox searchContainer;

    @FXML
    private TextField txtGlobalSearch;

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
                "DashBoard", "ClientOverview",
                "My Requests", "ClientRequests",
                "Quotations", "ClientQuotations",
                "Campaigns", "ClientCampaigns",
                "Review creative work", "ClientCreativeReviews",
                "Invoices & Payments", "ClientInvoices",
                "Reports", "ClientReports",
                "Notifications", "ClientNotifications",
                "My Profile", "ClientProfile"
        ), "ClientOverview", false);
    }
}
