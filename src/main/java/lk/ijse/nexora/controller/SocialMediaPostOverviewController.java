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

public class SocialMediaPostOverviewController implements Initializable {
    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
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
    private TableColumn<?, ?> internalCol;

    @FXML
    private Label lblBreadcrumb;

    @FXML
    private Label lblStatus;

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
        SocialMediaContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/SocialMediaContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditSocialPostForm.fxml"));
        StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    // overview tab
    @FXML
    void reviewInternallyOnAction(ActionEvent event) {
        tabPost.getSelectionModel().select(2);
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
    void internalApproveOnAction(ActionEvent event) {
    }

    @FXML
    void internalRequestChangesOnAction(ActionEvent event) {

    }

    @FXML
    void onUploadRevision(ActionEvent event) {

    }


}
