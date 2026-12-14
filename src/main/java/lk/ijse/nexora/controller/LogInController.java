package lk.ijse.nexora.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LogInController implements Initializable {

    @FXML
    private VBox formContainer;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            loadForm("LogInForm.fxml");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void loadForm(String fxmlName) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/" + fxmlName));
        Parent form = loader.load();
        formContainer.getChildren().setAll(form);
    }

}
