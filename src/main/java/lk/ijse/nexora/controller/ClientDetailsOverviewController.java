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

public class ClientDetailsOverviewController implements Initializable {
    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditClient;

    @FXML
    private Button btnViewClientHistory;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/ClientAccountsContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editClientOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditClientForm.fxml"));
        StackPane container = (StackPane) btnEditClient.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void viewClientHistoryOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/ClientViewRecordHistory.fxml"));
        StackPane container = (StackPane) btnViewClientHistory.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
