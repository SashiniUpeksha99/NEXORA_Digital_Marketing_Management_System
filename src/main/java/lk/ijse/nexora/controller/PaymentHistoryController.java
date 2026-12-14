package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableView;
import java.net.URL;
import java.util.ResourceBundle;

public class PaymentHistoryController implements Initializable {
    @FXML private TableView<?> tblPayments;

    @FXML void backOnAction(ActionEvent event) { AdminUiNavigator.show((javafx.scene.Node) event.getSource(), "InvoiceDetailsOverview"); }
    @FXML void recordPaymentOnAction(ActionEvent event) { AdminUiNavigator.show((javafx.scene.Node) event.getSource(), "RecordPaymentForm"); }

    @Override public void initialize(URL location, ResourceBundle resources) {}
}
