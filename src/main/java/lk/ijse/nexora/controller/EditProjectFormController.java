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

public class EditProjectFormController implements Initializable {
    @FXML
    private Button btnAddMember;
    @FXML
    private Button btnCancel;
    @FXML
    private Button btnUpdate;
    @FXML
    private ComboBox<?> cmbCampaign;
    @FXML
    private ComboBox<?> cmbClient;
    @FXML
    private ComboBox<?> cmbMemberRole;
    @FXML
    private ComboBox<?> cmbPriority;
    @FXML
    private ComboBox<?> cmbProjectManager;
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
    private DatePicker dtpDeadline;
    @FXML
    private DatePicker dtpStartDate;
    @FXML
    private TabPane tabForm;
    @FXML
    private TableView<?> tblTeam;
    @FXML
    private TextArea txaDescription;
    @FXML
    private TextField txtProgress;
    @FXML
    private TextField txtProjectName;

    @FXML
    void addMemberOnAction(ActionEvent event) {

    }

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        ProjectAndTaskContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ProjectAndTaskContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        ProjectAndTaskContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ProjectAndTaskContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
