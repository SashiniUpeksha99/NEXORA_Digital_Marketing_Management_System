package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class BudgetDetailsOverviewController implements Initializable {
    @FXML private Button btnBack;
    @FXML private Button btnEdit;

    @FXML void backOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnBack, "BudgetManagementContainer");
    }

    @FXML void editOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnEdit, "EditBudgetForm");
    }

    @FXML void primaryActionOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Budget history");
    }

    @FXML void secondaryActionOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnBack, "BudgetRoiContainer");
    }

    @Override public void initialize(URL location, ResourceBundle resources) {}
}
