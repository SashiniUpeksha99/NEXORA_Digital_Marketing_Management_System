package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableView;
import java.net.URL;
import java.util.ResourceBundle;

public class InvoicePreviewController implements Initializable {
    @FXML private TableView<?> tblItems;

    @FXML void printOnAction(ActionEvent event) { AdminUiNavigator.uiOnly("Print invoice"); }
    @FXML void emailOnAction(ActionEvent event) { AdminUiNavigator.uiOnly("Email invoice"); }
    @FXML void pdfOnAction(ActionEvent event) { AdminUiNavigator.uiOnly("Export invoice PDF"); }
    @FXML void recordPaymentOnAction(ActionEvent event) { AdminUiNavigator.show((javafx.scene.Node) event.getSource(), "RecordPaymentForm"); }
    @FXML void historyOnAction(ActionEvent event) { AdminUiNavigator.show((javafx.scene.Node) event.getSource(), "PaymentHistory"); }
    @FXML void backOnAction(ActionEvent event) { AdminUiNavigator.show((javafx.scene.Node) event.getSource(), "InvoiceDetailsOverview"); }

    @Override public void initialize(URL location, ResourceBundle resources) {}
}
