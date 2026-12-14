package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class AddKpiObservationFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private ComboBox<String> cmbCampaign;
    @FXML private ComboBox<String> cmbPlatform;
    @FXML private DatePicker dtpPeriodStart;
    @FXML private DatePicker dtpPeriodEnd;
    @FXML private TextField txtImpressions;
    @FXML private TextField txtReach;
    @FXML private TextField txtEngagements;
    @FXML private TextField txtClicks;

    @FXML private TextField txtConversions;
    @FXML private TextField txtAdSpend;
    @FXML private TextField txtAttributedRevenue;
    @FXML private TextField txtNewFollowers;
    @FXML private TextField txtSourceEvidence;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "KpiAnalyticsContainer");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Save");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
