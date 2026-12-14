package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EditLeaveRequestFormController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbApprovalStatus;

    @FXML
    private ComboBox<?> cmbEmployee;

    @FXML
    private ComboBox<?> cmbLeaveType;

    @FXML
    private DatePicker dtpEndDate;

    @FXML
    private DatePicker dtpStartDate;

    @FXML
    private TabPane tabForm;

    @FXML
    private TextArea txaReason;

    @FXML
    private TextField txtAvailableBalance;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 4;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 4;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
