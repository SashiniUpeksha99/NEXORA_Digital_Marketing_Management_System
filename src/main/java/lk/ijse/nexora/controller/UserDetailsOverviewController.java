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

public class UserDetailsOverviewController implements Initializable {
    @FXML
    private Button btnViewUserHistory;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditUser;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    void viewUserHistoryOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/UserViewRecordHistory.fxml"));
        StackPane container = (StackPane) btnViewUserHistory.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/UserAccountsContainer.fxml"));
        StackPane container = (StackPane) btnEditUser.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editUserOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditUserForm.fxml"));
        StackPane container = (StackPane) btnEditUser.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }
}
