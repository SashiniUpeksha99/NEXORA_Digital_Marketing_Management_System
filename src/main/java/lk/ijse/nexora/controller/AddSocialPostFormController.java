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

public class AddSocialPostFormController implements Initializable {
    @FXML
    private Button btnBrowseMedia;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnPublishNow;

    @FXML
    private Button btnSaveDraft;

    @FXML
    private Button btnSchedule;

    @FXML
    private Button btnSubmitReview;

    @FXML
    private ComboBox<?> cmbAssignedEmployee;

    @FXML
    private ComboBox<?> cmbCampaign;

    @FXML
    private ComboBox<?> cmbClient;

    @FXML
    private ComboBox<?> cmbPlatform;

    @FXML
    private ImageView imgPreview;

    @FXML
    private ImageView imgProfile;

    @FXML
    private Label lblMediaName;

    @FXML
    private Label lblPreviewAccount;

    @FXML
    private Label lblPreviewCaption;

    @FXML
    private Label lblPreviewHashtags;

    @FXML
    private Label lblPreviewStatus;

    @FXML
    private TextArea txaCaption;

    @FXML
    private TextField txtApprovalStatus;

    @FXML
    private TextField txtHashtags;

    @FXML
    private TextField txtScheduleTime;

    @FXML
    private TextField txtTargetUrl;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        SocialMediaContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/SocialMediaContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }
}
