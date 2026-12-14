package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class EditBudgetFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private ComboBox<String> cmbCampaign;
    @FXML private ComboBox<String> cmbClient;
    @FXML private TextField txtAllocatedBudget;
    @FXML private TextField txtAgencyFee;
    @FXML private TextField txtAdvertisingSpend;
    @FXML private TextField txtExternalContentCost;
    @FXML private TextField txtExternalDesignCost;
    @FXML private TextField txtInfluencerCost;
    @FXML private TextField txtOtherCost;
    @FXML private TextField txtAttributedRevenue;
    @FXML private TextField txtAttributionBasis;
    @FXML private TextArea txaNotes;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "BudgetManagementContainer");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Update");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
