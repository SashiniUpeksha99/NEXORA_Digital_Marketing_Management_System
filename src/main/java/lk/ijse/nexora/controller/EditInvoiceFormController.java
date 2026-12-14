package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class EditInvoiceFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private ComboBox<String> cmbClient;
    @FXML private ComboBox<String> cmbQuotation;
    @FXML private ComboBox<String> cmbCampaignService;
    @FXML private DatePicker dtpInvoiceDate;
    @FXML private DatePicker dtpDueDate;
    @FXML private TextField txtDescription;
    @FXML private TextField txtQuantity;
    @FXML private TextField txtUnitPrice;
    @FXML private TextField txtTaxRate;
    @FXML private TextField txtDiscount;
    @FXML private TextField txtInvoiceNumber;
    @FXML private ComboBox<String> cmbStatus;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "InvoicePaymentContainer");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Update");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
