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

public class SubscriptionDetailsOverviewController implements Initializable {
    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditSub;

    @FXML
    private Button btnViewHistory;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        ServicePackageSubscriptionContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editSubscriptionOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditSubscription.fxml"));
        StackPane container = (StackPane) btnEditSub.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void viewHistoryOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/SubscriptionRecordHistory.fxml"));
        StackPane container = (StackPane) btnViewHistory.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
