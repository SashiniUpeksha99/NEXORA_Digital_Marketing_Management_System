package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DesignDetailsOverviewController implements Initializable {
    @FXML
    private TableColumn<?, ?> actionCol;
    @FXML
    private Button btnBack;

    @FXML
    private Button btnClientApprove;

    @FXML
    private Button btnClientReject;

    @FXML
    private Button btnClientRequestChanges;

    @FXML
    private Button btnEdit;

    @FXML
    private Button btnIntApprove;

    @FXML
    private Button btnIntRequestChanges;

    @FXML
    private Button btnReviewInternally;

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
    private ImageView imgPreview;

    @FXML
    private ImageView imgPreview1;

    @FXML
    private ImageView imgProfile;

    @FXML
    private ImageView imgProfile1;

    @FXML
    private TableColumn<?, ?> internalCol;

    @FXML
    private Label lblBreadcrumb;

    @FXML
    private Label lblPreviewAccount;

    @FXML
    private Label lblPreviewAccount1;

    @FXML
    private Label lblPreviewCaption;

    @FXML
    private Label lblPreviewCaption1;

    @FXML
    private Label lblPreviewHashtags;

    @FXML
    private Label lblPreviewHashtags1;

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblStatus1;

    @FXML
    private Label lblStatus11;

    @FXML
    private TableColumn<?, ?> ownerCol;

    @FXML
    private TableColumn<?, ?> submittedCol;

    @FXML
    private TabPane tabPost;

    @FXML
    private TableView<?> tblHistory;

    @FXML
    private TextField txtClientFeedback;

    @FXML
    private TextField txtInternalFeedback;

    @FXML
    private Button uploadButton;

    @FXML
    private TableColumn<?, ?> versionCol;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/GraphicDesignerContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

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
    void editOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditDesignForm.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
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

    @FXML
    void reviewInternallyOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
