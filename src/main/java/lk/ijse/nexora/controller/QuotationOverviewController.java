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

public class QuotationOverviewController implements Initializable {

    @FXML
    private TabPane tabQuotation;
    @FXML
    private Label lblBreadcrumb;
    @FXML
    private Button btnBack;
    @FXML
    private Button btnEdit;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/QuotationContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditQuotationForm.fxml"));
        StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    // Overview Tab
    @FXML
    private Tab tabOverview;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblClient;
    @FXML
    private Label lblPackage;
    @FXML
    private Label lblIssueDate;
    @FXML
    private Label lblDiscountValue;
    @FXML
    private Label lblAgencyFee;
    @FXML
    private Label lblPaymentTerms;
    @FXML
    private Label lblServiceRequest;
    @FXML
    private Label lblCampaign;
    @FXML
    private Label lblValidUntil;
    @FXML
    private Label lblTaxRate;
    @FXML
    private Label lblAdAllocation;
    @FXML
    private Label lblInternalReviewer;
    @FXML
    private Label lblOwner;
    @FXML
    private Label lblCreated;
    @FXML
    private Label lblUpdated;
    @FXML
    private Button btnReviewInternally;
    @FXML
    private Button btnCreateInvoice;
    @FXML
    void createInvoiceOnAction(ActionEvent event) {

    }

    @FXML
    void reviewInternallyOnAction(ActionEvent event) {
        tabQuotation.getSelectionModel().select(2);
    }

    // Versions Tab
    @FXML
    private Tab tabVersions;
    @FXML
    private Label lblVersionSubtitle;
    @FXML
    private TableView<?> tblVersions;
    @FXML
    private Label lblVersionNotes;
    @FXML
    private TableColumn<?, ?> colVersionsV;
    @FXML
    private TableColumn<?, ?> colVersionsCreated;
    @FXML
    private TableColumn<?, ?> colVersionsInternal;
    @FXML
    private TableColumn<?, ?> colVersionsClient;
    @FXML
    private TableColumn<?, ?> colVersionsFee;


    // Internal review Tab
    @FXML
    private Tab tabInternalReview;
    @FXML
    private Label lblInternalTitle;
    @FXML
    private Label lblInternalSubtitle;
    @FXML
    private Label lblInternalDecision;
    @FXML
    private Label lblIntFee;
    @FXML
    private Label lblIntDeliverables;
    @FXML
    private Label lblIntValid;
    @FXML
    private Label lblIntPayment;
    @FXML
    private Label lblIntAd;
    @FXML
    private TextField txtInternalFeedback;
    @FXML
    private Button btnIntApprove;
    @FXML
    private Button btnIntRequestChanges;
    @FXML
    void internalRequestChangesOnAction(ActionEvent event) {

    }

    @FXML
    void internalApproveOnAction(ActionEvent event) {

    }


    // Client review Tab
    @FXML
    private Tab tabClientReview;
    @FXML
    private Label lblClientSubtitle;
    @FXML
    private Label lblClientDecision;
    @FXML
    private Label lblClientReleased;
    @FXML
    private Label lblClientResponded;
    @FXML
    private Label lblClientContact;
    @FXML
    private Label lblClientValid;
    @FXML
    private TextField txtClientFeedback;

    // History Tab
    @FXML
    private Tab tabHistory;
    @FXML
    private TableView<?> tblHistory;
    @FXML
    private TableColumn<?, ?> colHistoryWhen;
    @FXML
    private TableColumn<?, ?> colHistoryUser;
    @FXML
    private TableColumn<?, ?> colHistoryAction;
    @FXML
    private TableColumn<?, ?> colHistoryDetails;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
