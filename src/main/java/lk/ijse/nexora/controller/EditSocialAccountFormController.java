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

public class EditSocialAccountFormController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbClient;

    @FXML
    private ComboBox<?> cmbConnectionMethod;

    @FXML
    private ComboBox<?> cmbConnectionStatus;

    @FXML
    private ComboBox<?> cmbLinkedCampaign;

    @FXML
    private ComboBox<?> cmbPlatform;

    @FXML
    private ComboBox<?> cmbResponsibleEmployee;

    @FXML
    private TabPane tabForm;

    @FXML
    private TextArea txaNotes;

    @FXML
    private TextField txtAccountName;

    @FXML
    private TextField txtHandle;

    @FXML
    private TextField txtProfileUrl;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        SocialMediaContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/SocialMediaContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        SocialMediaContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/SocialMediaContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
