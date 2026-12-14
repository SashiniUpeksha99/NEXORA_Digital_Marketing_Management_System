package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import lk.ijse.nexora.model.tbl.ContentTbl;

import java.net.URL;
import java.util.ResourceBundle;

public class EditContentFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private TextField txtContentTitle;
    @FXML private ComboBox<String> cmbClient;
    @FXML private ComboBox<String> cmbCampaign;
    @FXML private ComboBox<String> cmbContentType;
    @FXML private TextArea txaBrief;
    @FXML private ComboBox<String> cmbCreator;
    @FXML private DatePicker dtpDueDate;
    @FXML private TextField txtVersion;
    @FXML private TextArea txaContentText;
    @FXML private TextField txtAttachments;
    @FXML private ComboBox<String> cmbReviewer;
    @FXML private ComboBox<String> cmbStatus;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "ContentManagementContainer");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Update");
    }

    public void setContent(ContentTbl content) {
        txtContentTitle.setText(content.getContentTitle());
        select(cmbCampaign, content.getCampaignName());
        select(cmbCreator, content.getCreator());
        if (content.getDueDate() instanceof java.sql.Date date) dtpDueDate.setValue(date.toLocalDate());
        select(cmbStatus, content.getStatus());
    }

    private void select(ComboBox<String> combo, String value) {
        if (value != null && !value.isBlank()) {
            combo.getItems().add(value);
            combo.setValue(value);
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
