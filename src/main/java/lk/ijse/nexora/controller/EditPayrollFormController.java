package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EditPayrollFormController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbEmployee;

    @FXML
    private ComboBox<?> cmbPayrollPeriod;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private Label lblRecordCount;

    @FXML
    private TextField txtAllowances;

    @FXML
    private TextField txtApprovedLeaveDays;

    @FXML
    private TextField txtBasicSalary;

    @FXML
    private TextField txtDeductions;

    @FXML
    private TextField txtNetSalary;

    @FXML
    private TextField txtPaidAttendanceDays;

    @FXML
    private TextField txtUnpaidLeaveDays;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 5;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updatePayrollOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 5;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
