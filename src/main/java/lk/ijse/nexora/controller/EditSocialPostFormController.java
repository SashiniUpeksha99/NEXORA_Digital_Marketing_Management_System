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

public class EditSocialPostFormController implements Initializable {
    @FXML
    private Button btnCancel;
    @FXML
    private Button btnUpdate;
    @FXML
    private ComboBox<?> cmbAssignedEmployee;
    @FXML
    private ComboBox<?> cmbCallToAction;
    @FXML
    private ComboBox<?> cmbCampaign;
    @FXML
    private ComboBox<?> cmbClient;
    @FXML
    private ComboBox<?> cmbPlatform;
    @FXML
    private ComboBox<?> cmbPostStatus;
    @FXML
    private DatePicker dtpScheduleDate;
    @FXML
    private TabPane tabForm;
    @FXML
    private TextArea txaCaption;
    @FXML
    private TextField txtApprovalVersion2;
    @FXML
    private TextField txtHashtags;
    @FXML
    private TextField txtMedia;
    @FXML
    private TextField txtScheduleTime;
    @FXML
    private TextField txtTargetUrl;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        SocialMediaContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/SocialMediaContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        SocialMediaContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/SocialMediaContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
