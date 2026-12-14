package lk.ijse.nexora.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;

import java.io.IOException;

final class AdminUiNavigator {
    private AdminUiNavigator() {}

    static Object show(Node source, String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(AdminUiNavigator.class.getResource("/view/" + fxml + ".fxml"));
            Parent form = loader.load();
            StackPane container = (StackPane) source.getScene().lookup("#AdminDashBoardLoder");
            if (container == null) throw new IllegalStateException("Admin dashboard container was not found.");
            container.getChildren().setAll(form);
            return loader.getController();
        } catch (IOException e) {
            throw new IllegalStateException("Could not open " + fxml + ".", e);
        }
    }

    static void uiOnly(String action) {
        new Alert(Alert.AlertType.INFORMATION,
            action + " UI is ready. Database saving is not connected in this UI design step.").showAndWait();
    }
}
