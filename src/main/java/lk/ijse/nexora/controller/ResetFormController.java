package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ResetFormController implements Initializable {

    @FXML
    private VBox resetForm;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    void backToLogInOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LoginForm.fxml"));
        Parent form = loader.load();
        resetForm.getChildren().setAll(form);
    }

    @FXML
    void sendResetLinkOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/NewPasswordForm.fxml"));
        Parent form = loader.load();
        resetForm.getChildren().setAll(form);
    }
}
