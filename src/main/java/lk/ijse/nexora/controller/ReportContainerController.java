package lk.ijse.nexora.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

import java.net.URL;
import java.util.ResourceBundle;

public class ReportContainerController implements Initializable {
    @FXML
    private ComboBox<?> cmbCampaign;
    @FXML
    private ComboBox<?> cmbClient;
    @FXML
    private ComboBox<?> cmbDateRange;
    @FXML
    private ComboBox<?> cmbEmployee;
    @FXML
    private ComboBox<?> cmbPlatform;
    @FXML
    private ComboBox<?> cmbStatus;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
