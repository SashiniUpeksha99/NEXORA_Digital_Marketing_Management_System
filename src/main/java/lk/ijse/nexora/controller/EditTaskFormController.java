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

public class EditTaskFormController implements Initializable {
    @FXML
    private Button btnBrowseMedia;
    @FXML
    private Button btnCancel;
    @FXML
    private Button btnUpdate;
    @FXML
    private ComboBox<?> cmbAssignedEmployee;
    @FXML
    private ComboBox<?> cmbCampaign;
    @FXML
    private ComboBox<?> cmbPriority;
    @FXML
    private ComboBox<?> cmbProject;
    @FXML
    private ComboBox<?> cmbStatus;
    @FXML
    private DatePicker dtpDueDate;
    @FXML
    private DatePicker dtpStartDate;
    @FXML
    private Label lblMediaName;
    @FXML
    private TabPane tabForm;
    @FXML
    private TextField txaAttachments;
    @FXML
    private TextArea txaComments;
    @FXML
    private TextArea txaDescription;
    @FXML
    private TextField txtProgress;
    @FXML
    private TextField txtTaskName;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        ProjectAndTaskContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ProjectAndTaskContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        ProjectAndTaskContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ProjectAndTaskContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
