package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;

public class InvoicePaymentContainerController implements Initializable {
    @FXML private Button btnAdd;
    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private ComboBox<String> cmbDateCategory;
    @FXML private TableView<?> tblRecords;
    @FXML private Label lblRecordCount;
    @FXML private TableView<?> tblPayments;

    @FXML
    void addOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnAdd, "AddInvoiceForm");
    }

    @FXML
    void filtersOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Filter");
    }

    @FXML
    void exportOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Export");
    }

    @FXML
    void previousOnAction(ActionEvent event) {
        // Pagination is connected when records are loaded from the database.
    }

    @FXML
    void nextOnAction(ActionEvent event) {
        // Pagination is connected when records are loaded from the database.
    }

    @FXML
    void recordPaymentOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnAdd, "RecordPaymentForm");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        lblRecordCount.setText(tblRecords.getItems().size() + " records | Page 1 of 1");
    }
}
