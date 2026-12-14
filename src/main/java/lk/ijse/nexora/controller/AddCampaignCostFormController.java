package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class AddCampaignCostFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private ComboBox<String> cmbCampaign;
    @FXML private ComboBox<String> cmbCategory;
    @FXML private DatePicker dtpCostDate;
    @FXML private TextField txtAmount;
    @FXML private TextField txtReference;
    @FXML private TextArea txaNotes;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "BudgetRoiContainer");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Save cost");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
