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

public class AttendanceManualEditController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbEmployee;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private DatePicker dtpDate;

    @FXML
    private TextArea txaReason;

    @FXML
    private TextField txtCheckIn;

    @FXML
    private TextField txtCheckOut;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
