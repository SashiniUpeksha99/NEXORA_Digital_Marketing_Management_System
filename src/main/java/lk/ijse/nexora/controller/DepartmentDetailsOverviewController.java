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

public class DepartmentDetailsOverviewController implements Initializable {

    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditDepartmet;

    @FXML
    private Button btnViewHistory;

    @FXML
    private BorderPane userAccountsContainer;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        EmployeeContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editDepartmentOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditDepartmentForm.fxml"));
        StackPane container = (StackPane) btnEditDepartmet.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void viewHistoryOnAction(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/view/DepartmentViewRecordHistory.fxml"));
        StackPane container = (StackPane) btnViewHistory.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
