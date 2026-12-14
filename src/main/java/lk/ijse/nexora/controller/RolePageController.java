package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBase;

public class RolePageController {

    @FXML
    public void openPage(ActionEvent event) {
        ButtonBase button = (ButtonBase) event.getSource();
        String page = String.valueOf(button.getUserData());
        RoleDashboardSupport.show((Node) event.getSource(), page);
    }

    @FXML
    public void notice(ActionEvent event) {
        ButtonBase button = (ButtonBase) event.getSource();
        String action = String.valueOf(button.getUserData());
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(action);
        alert.setHeaderText(action);
        alert.setContentText("This screen is ready for the database workflow. No record has been saved or changed.");
        alert.show();
    }
}
