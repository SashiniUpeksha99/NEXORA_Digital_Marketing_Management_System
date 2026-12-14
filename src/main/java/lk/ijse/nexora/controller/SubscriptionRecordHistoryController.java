package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SubscriptionRecordHistoryController implements Initializable {
    @FXML
    private Button btnBack;

    @FXML
    private TableColumn<?, ?> colHistoryAction;

    @FXML
    private TableColumn<?, ?> colHistoryDetails;

    @FXML
    private TableColumn<?, ?> colHistoryUser;

    @FXML
    private TableColumn<?, ?> colHistoryWhen;

    @FXML
    private TableView<?> tblHistory;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        ServicePackageSubscriptionContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
