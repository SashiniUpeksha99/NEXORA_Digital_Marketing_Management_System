package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import lk.ijse.nexora.model.tbl.ContentTbl;

import java.net.URL;
import java.util.ResourceBundle;

public class ContentDetailsOverviewController implements Initializable {
    @FXML private Button btnBack;
    private ContentTbl selectedContent;

    @FXML
    private TableColumn<?, ?> actionCol;

    @FXML
    private Button btnClientApprove;

    @FXML
    private Button btnClientReject;

    @FXML
    private Button btnClientRequestChanges;

    @FXML
    private Button btnEdit;

    @FXML
    private Button btnIntApprove1;

    @FXML
    private Button btnIntRequestChanges1;

    @FXML
    private TableColumn<?, ?> clientCol;

    @FXML
    private TableColumn<?, ?> colHistoryAction;

    @FXML
    private TableColumn<?, ?> colHistoryDetails;

    @FXML
    private TableColumn<?, ?> colHistoryUser;

    @FXML
    private TableColumn<?, ?> colHistoryWhen;

    @FXML
    private Label feedbackLine1;

    @FXML
    private Label feedbackLine2;

    @FXML
    private TableView<?> historyTable;

    @FXML
    private TableColumn<?, ?> internalCol;

    @FXML
    private Label lblAttachments;

    @FXML
    private Label lblBrief;

    @FXML
    private Label lblCampaign;

    @FXML
    private Label lblClient;

    @FXML
    private Label lblContentText;

    @FXML
    private Label lblContentType;

    @FXML
    private Label lblCreator;

    @FXML
    private Label lblDueDate;

    @FXML
    private Label lblOwner;

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblStatus11;

    @FXML
    private Label lblStatus111;

    @FXML
    private Label lblSubtitle;

    @FXML
    private Label lblTitle;

    @FXML
    private Label lblVersion;

    @FXML
    private TableColumn<?, ?> ownerCol;

    @FXML
    private TableColumn<?, ?> submittedCol;

    @FXML
    private TableView<?> tblHistory;

    @FXML
    private TextField txtClientFeedback;

    @FXML
    private TextField txtInternalFeedback1;

    @FXML
    private Button uploadButton;

    @FXML
    private TableColumn<?, ?> versionCol;


    @FXML
    void clientApproveOnAction(ActionEvent event) {

    }

    @FXML
    void clientRejectOnAction(ActionEvent event) {

    }

    @FXML
    void clientRequestChangesOnAction(ActionEvent event) {

    }


    @FXML
    void internalApproveOnAction(ActionEvent event) {

    }

    @FXML
    void internalRequestChangesOnAction(ActionEvent event) {

    }

    @FXML
    void onUploadRevision(ActionEvent event) {

    }

    public void setContent(ContentTbl content) {
        selectedContent = content;
        lblSubtitle.setText("Content / " + content.getContentTitle());
        lblTitle.setText(content.getContentTitle());
        lblCampaign.setText(content.getCampaignName());
        lblCreator.setText(content.getCreator());
        lblDueDate.setText(content.getDueDate() == null ? "—" : content.getDueDate().toString());
        lblStatus.setText(content.getStatus());
    }

    @FXML void backOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnBack, "ContentManagementContainer");
    }

    @FXML void editOnAction(ActionEvent event) {
        EditContentFormController form = (EditContentFormController) AdminUiNavigator.show(btnEdit, "EditContentForm");
        if (selectedContent != null) form.setContent(selectedContent);
    }

    @FXML void primaryActionOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Content history");
    }

    @FXML void secondaryActionOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnBack, "ContentCalenderContainer");
    }

    @Override public void initialize(URL location, ResourceBundle resources) {}
}
