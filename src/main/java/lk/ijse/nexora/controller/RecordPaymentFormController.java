package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class RecordPaymentFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private ComboBox<String> cmbInvoice;
    @FXML private TextField txtPaymentAmount;
    @FXML private ComboBox<String> cmbPaymentType;
    @FXML private ComboBox<String> cmbPaymentMethod;
    @FXML private DatePicker dtpPaymentDate;
    @FXML private TextField txtReference;
    @FXML private TextArea txaNotes;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "InvoicePaymentContainer");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Record payment");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
