package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class PayrollDetailsOverviewController implements Initializable {
    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditPayroll;

    @FXML
    private Button btnViewHistory;

    @FXML
    private BorderPane userAccountsContainer;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 5;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editPayrollOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditPayrollForm.fxml"));
        StackPane container = (StackPane) btnEditPayroll.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void viewHistoryOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/PayrollRecordHistory.fxml"));
        StackPane container = (StackPane) btnViewHistory.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
