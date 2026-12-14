package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class NotificationContainerController implements Initializable {

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnDelete2;

    @FXML
    private Button btnDelete3;

    @FXML
    private Button btnDelete4;

    @FXML
    private Button btnDelete5;

    @FXML
    private Button btnDelete6;

    @FXML
    private Button btnMarkAllAsRead;

    @FXML
    private Button btnRead;

    @FXML
    private Button btnRead2;

    @FXML
    private Button btnRead3;

    @FXML
    private Button btnRead4;

    @FXML
    private Button btnRead5;

    @FXML
    private Button btnRead6;

    @FXML
    private Button pillAll;

    @FXML
    private Button pillUnread;

    @FXML
    void delete2OnAction(ActionEvent event) {

    }

    @FXML
    void delete3OnAction(ActionEvent event) {

    }

    @FXML
    void delete4OnAction(ActionEvent event) {

    }

    @FXML
    void delete5OnAction(ActionEvent event) {

    }

    @FXML
    void delete6OnAction(ActionEvent event) {

    }

    @FXML
    void deleteOnAction(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteNotification.fxml"));
        Parent root = null;

        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void markAllAsReadOnAction(ActionEvent event) {

    }

    @FXML
    void pillAllOnAction(ActionEvent event) {

    }

    @FXML
    void pillUnreadOnAction(ActionEvent event) {

    }

    @FXML
    void read2OnAction(ActionEvent event) {

    }

    @FXML
    void read3OnAction(ActionEvent event) {

    }

    @FXML
    void read4OnAction(ActionEvent event) {

    }

    @FXML
    void read5OnAction(ActionEvent event) {

    }

    @FXML
    void read6OnAction(ActionEvent event) {

    }

    @FXML
    void readOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
