package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AttendanceRecordOverviewController implements Initializable {
    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditAttendace;

    @FXML
    private Button btnViewEmployeeAttendanceHistory;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editEmployeeAttendanceOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AttendanceManualEdit.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void viewEmployeeAttendanceHistoryOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
