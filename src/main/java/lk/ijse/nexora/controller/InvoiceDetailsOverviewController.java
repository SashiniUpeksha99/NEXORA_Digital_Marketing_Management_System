package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class InvoiceDetailsOverviewController implements Initializable {
    @FXML private Button btnBack;
    @FXML private Button btnEdit;

    @FXML void backOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnBack, "InvoicePaymentContainer");
    }

    @FXML void editOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnEdit, "EditInvoiceForm");
    }

    @FXML void primaryActionOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnEdit, "RecordPaymentForm");
    }

    @FXML void secondaryActionOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnEdit, "InvoicePreview");
    }

    @Override public void initialize(URL location, ResourceBundle resources) {}
}
