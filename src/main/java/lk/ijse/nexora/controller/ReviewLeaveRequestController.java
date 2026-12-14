package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ReviewLeaveRequestController implements Initializable {

    @FXML
    private Button btnApproveRequest;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnRejectRequest;

    @FXML
    private TextArea txaManagerComment;

    @FXML
    void approveRequestOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 4;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnApproveRequest.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 4;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void rejectRequestOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 4;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnRejectRequest.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
