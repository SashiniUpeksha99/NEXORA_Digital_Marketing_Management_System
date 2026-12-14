package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import lk.ijse.nexora.model.core.AppContext;

import java.util.Map;

public class AddClientFormController {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private TextField txtSearch;   // Company name in the original FXML
    @FXML private TextField txtSearch2;  // Email
    @FXML private TextField txtSearch1;  // Contact person
    @FXML private TextField txtSearch11; // Phone

    @FXML
    void addNewClientCancelOnAction(ActionEvent event) {
        showClients(btnCancel);
    }

    @FXML
    void saveNewClientOnAction(ActionEvent event) {
        try {
            AppContext.backend().create(AppContext.session(), "Client", Map.of(
                    "business_name", txtSearch.getText().trim(),
                    "contact_name", txtSearch1.getText().trim(),
                    "email", txtSearch2.getText().trim(),
                    "phone", txtSearch11.getText().trim(),
                    "active", true));
            new Alert(Alert.AlertType.INFORMATION, "Client saved successfully.").show();
            showClients(btnSave);
        } catch (RuntimeException exception) {
            new Alert(Alert.AlertType.ERROR, exception.getMessage()).show();
        }
    }

    private void showClients(Button source) {
        StackPane container = (StackPane) source.getScene().lookup("#AdminDashBoardLoder");
        if (container != null) container.getChildren().setAll(new DataWorkspaceController("Clients", "Client", "ServiceRequest", "RequestItem"));
    }
}
