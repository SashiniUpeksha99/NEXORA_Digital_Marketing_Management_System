package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class NewPasswordFormController {
    @FXML
    private VBox newPasswordForm;

    @FXML
    void backToLogInOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LoginForm.fxml"));
        Parent form = loader.load();
        newPasswordForm.getChildren().setAll(form);
    }

    @FXML
    void updatePasswordOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LoginForm.fxml"));
        Parent form = loader.load();
        newPasswordForm.getChildren().setAll(form);
    }

}
