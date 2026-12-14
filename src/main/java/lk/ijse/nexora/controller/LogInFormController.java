package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lk.ijse.nexora.model.core.AppContext;
import lk.ijse.nexora.model.core.Backend;

import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class LogInFormController implements Initializable {
    @FXML private VBox logInForm;
    @FXML private TextField txtIdentity;
    @FXML private PasswordField txtPassword;
    @FXML private TextField txtVisiblePassword;
    @FXML private Button btnShowPassword;
    @FXML private Button btnLogIn;
    @FXML private Label lblError;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtVisiblePassword.textProperty().bindBidirectional(txtPassword.textProperty());
        try {
            if (AppContext.backend().needsSetup()) {
                btnLogIn.setText("Create administrator account");
                lblError.setText("First use: enter a username and password (8 or more characters).");
            }
        } catch (RuntimeException exception) {
            lblError.setText(exception.getMessage());
        }
    }

    @FXML
    void showPasswordOnAction(ActionEvent event) {
        boolean show = !txtVisiblePassword.isVisible();
        txtVisiblePassword.setVisible(show);
        txtVisiblePassword.setManaged(show);
        txtPassword.setVisible(!show);
        txtPassword.setManaged(!show);
        btnShowPassword.setText(show ? "Hide" : "Show");
    }

    @FXML
    void forgotPasswordOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION,
                "Ask an administrator to reset your password in Users & Access. " +
                "If this is the only administrator account, restore it from your database backup.").showAndWait();
    }

    @FXML
    void logInOnAction(ActionEvent event) {
        String identity = txtIdentity.getText().trim();
        String password = txtPassword.getText();
        if (identity.isEmpty() || password.isEmpty()) {
            lblError.setText("Enter your username and password.");
            return;
        }
        try {
            Backend backend = AppContext.backend();

            Backend.Session session = backend.needsSetup()
                    ? backend.setup(identity, password)
                    : backend.login(identity, password);

            AppContext.signIn(session);
            Map<String, Object> profile = backend.profile(session);

            String role = String.valueOf(profile.get("role"));

            String page = switch (role) {
                case "ADMIN" -> "AdminDashBoardContainer";
                case "MANAGER" -> "ManagerDashBoardContainer";
                case "EMPLOYEE" -> "EmployeeDashBoardContainer";
                case "CLIENT" -> "ClientDashBoardContainer";
                default -> throw new IllegalStateException("Unknown account role: " + role);
            };
            Parent root = FXMLLoader.load(getClass().getResource("/view/" + page + ".fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
            ThemeManager.apply(scene);
            stage.setScene(scene);
            stage.show();
            stage.setMaximized(true);
        } catch (IOException | RuntimeException exception) {
            lblError.setText(exception.getMessage());
        }
    }
}
