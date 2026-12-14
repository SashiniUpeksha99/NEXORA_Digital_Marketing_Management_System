package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EditCampaignFormController implements Initializable {
    @FXML
    private Button btnAddMember;
    @FXML
    private Button btnCancel;
    @FXML
    private Button btnUpdate;
    @FXML
    private CheckBox chkFacebook;
    @FXML
    private CheckBox chkInstagram;
    @FXML
    private CheckBox chkLinkedIn;
    @FXML
    private CheckBox chkTikTok;
    @FXML
    private CheckBox chkYouTube;
    @FXML
    private ComboBox<?> cmbApprovedQuotation;
    @FXML
    private ComboBox<?> cmbCampaignManager;
    @FXML
    private ComboBox<?> cmbCampaignType;
    @FXML
    private ComboBox<?> cmbMemberRole;
    @FXML
    private ComboBox<?> cmbStatus;
    @FXML
    private ComboBox<?> cmbTeamMember;
    @FXML
    private TableColumn<?, ?> colMemberAction;
    @FXML
    private TableColumn<?, ?> colMemberName;
    @FXML
    private TableColumn<?, ?> colMemberRole;
    @FXML
    private DatePicker dtpEndDate;
    @FXML
    private DatePicker dtpStartDate;
    @FXML
    private Tab tabDetails;
    @FXML
    private TabPane tabForm;
    @FXML
    private Tab tabGeneral;
    @FXML
    private TableView<?> tblTeam;
    @FXML
    private TextArea txaObjective;
    @FXML
    private TextArea txaTargetAudience1;
    @FXML
    private TextField txtAllocatedBudget;
    @FXML
    private TextField txtCampaignId1;
    @FXML
    private TextField txtCampaignName;
    @FXML
    private TextField txtClient;
    @FXML
    private TextField txtDescription;

    @FXML
    void addMemberOnAction(ActionEvent event) {

    }

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/CampaignContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/CampaignContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
