package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import java.net.URL;
import java.util.ResourceBundle;

public class PaymentReceiptController implements Initializable {
    @FXML private Label lblAmount;
    @FXML private Label lblReceiptDetails;

    @FXML void printOnAction(ActionEvent event) { AdminUiNavigator.uiOnly("Print receipt"); }
    @FXML void emailOnAction(ActionEvent event) { AdminUiNavigator.uiOnly("Email receipt"); }
    @FXML void backOnAction(ActionEvent event) { AdminUiNavigator.show((javafx.scene.Node) event.getSource(), "InvoiceDetailsOverview"); }

    @Override public void initialize(URL location, ResourceBundle resources) {}
}
