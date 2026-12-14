package lk.ijse.nexora.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import lk.ijse.nexora.model.core.AppContext;
import lk.ijse.nexora.enums.UserRole;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class AddUserFormController implements Initializable {
    @FXML private ComboBox<String> accountStatus;
    @FXML private ComboBox<UserRole> role;
    @FXML private PasswordField txtTemPassword;
    @FXML private TextField txtUserEmail;
    @FXML private TextField txtUsername;
    @FXML private Button btnSave;
    @FXML private Button btnCancel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        role.setItems(FXCollections.observableArrayList(UserRole.values()));
        role.setValue(UserRole.EMPLOYEE);
        accountStatus.setItems(FXCollections.observableArrayList("Active", "Disabled"));
        accountStatus.setValue("Active");
    }

    @FXML
    void saveNewUserOnAction(ActionEvent event) {
        try {
            AppContext.backend().create(AppContext.session(), "User", Map.of(
                    "username", txtUsername.getText().trim(),
                    "password_hash", txtTemPassword.getText(),
                    "role", role.getValue().name(),
                    "email", txtUserEmail.getText().trim(),
                    "active", accountStatus.getValue().equals("Active")));
            new Alert(Alert.AlertType.INFORMATION, "User saved successfully.").show();
            showUsers(btnSave);
        } catch (RuntimeException exception) {
            new Alert(Alert.AlertType.ERROR, exception.getMessage()).show();
        }
    }

    @FXML
    void cancelNewUserOnAction(ActionEvent event) {
        showUsers(btnCancel);
    }

    private void showUsers(Button source) {
        StackPane container = (StackPane) source.getScene().lookup("#AdminDashBoardLoder");
        if (container != null) container.getChildren().setAll(new DataWorkspaceController("Users & Access", "User"));
    }
}
