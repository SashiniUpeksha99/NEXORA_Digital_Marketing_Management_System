package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class BudgetRoiContainerController implements Initializable {
    @FXML private Button btnManageBudgets;
    @FXML private TableView<?> tblCosts;

    @FXML void manageBudgetsOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnManageBudgets, "BudgetManagementContainer");
    }

    @FXML void addCostOnAction(ActionEvent event) {
        AdminUiNavigator.show((Button) event.getSource(), "AddCampaignCostForm");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Cost and ROI values are left empty until database queries are connected.
    }
}
