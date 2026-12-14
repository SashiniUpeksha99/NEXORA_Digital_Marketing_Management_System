package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import lk.ijse.nexora.model.tbl.GraphicDesignTbl;

import java.net.URL;
import java.util.ResourceBundle;

public class EditDesignFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnUpdate;
    @FXML private TextField txtDesignTitle;
    @FXML private ComboBox<String> cmbClient;
    @FXML private ComboBox<String> cmbCampaign;
    @FXML private ComboBox<String> cmbDesigner;
    @FXML private ComboBox<String> cmbDesignType;
    @FXML private TextField txtDimensions;
    @FXML private ComboBox<String> cmbFormat;
    @FXML private TextArea txaRequirements;
    @FXML private DatePicker dtpDueDate;
    @FXML private TextField txtRevisionNumber;
    @FXML private TextArea txaFeedback;
    @FXML private TextField txtAttachments;
    @FXML private ComboBox<String> cmbReviewer;
    @FXML private ComboBox<String> cmbStatus;

    @FXML
    void cancelOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnCancel, "GraphicDesignerContainer");
    }

    @FXML
    void UpdateOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnUpdate, "GraphicDesignerContainer");
    }

    public void setDesign(GraphicDesignTbl design) {
        txtDesignTitle.setText(design.getDesignTitle());
        select(cmbCampaign, design.getCampaignName());
        select(cmbDesigner, design.getDesigner());
        if (design.getDueDate() instanceof java.sql.Date date) dtpDueDate.setValue(date.toLocalDate());
        select(cmbStatus, design.getStatus());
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
