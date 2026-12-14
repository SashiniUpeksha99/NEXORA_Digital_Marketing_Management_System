package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashBoardContainerController implements Initializable {

    @FXML
    private Button btnClose;
    @FXML
    private Button btnMinimize;
    @FXML
    private StackPane dashBoardContainer;
    @FXML
    private HBox windowControlsContainer;

    @FXML
    void minimizeOnAction(ActionEvent actionEvent) {
        Stage stage = (Stage) btnMinimize.getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    void closeOnAction(ActionEvent actionEvent) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        //FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ManagerDashBoardContainer.fxml"));
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AdminDashBoardContainer.fxml"));

        Parent form = null;
        try {
            form = loader.load();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        dashBoardContainer.getChildren().setAll(form);
    }
}
