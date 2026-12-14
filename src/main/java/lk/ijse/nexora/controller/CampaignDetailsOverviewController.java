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

public class CampaignDetailsOverviewController implements Initializable {
    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    private Button btnBack;

    @FXML
    private Button btnEdit;

    @FXML
    private Button btnOpenPerformance;

    @FXML
    private Button btnViewHistory;

    @FXML
    private TableColumn<?, ?> colHistoryAction;

    @FXML
    private TableColumn<?, ?> colHistoryDetails;

    @FXML
    private TableColumn<?, ?> colHistoryUser;

    @FXML
    private TableColumn<?, ?> colHistoryWhen;

    @FXML
    private Label lblAllocatedBudget;

    @FXML
    private Label lblBreadcrumb;

    @FXML
    private Label lblCampaignId;

    @FXML
    private Label lblCampaignManager;

    @FXML
    private Label lblCampaignName;

    @FXML
    private Label lblCampaignType;

    @FXML
    private Label lblClient;

    @FXML
    private Label lblCreated;

    @FXML
    private Label lblDescription;

    @FXML
    private Label lblEndDate;

    @FXML
    private Label lblObjective;

    @FXML
    private Label lblOwner;

    @FXML
    private Label lblPlatforms;

    @FXML
    private Label lblQuotation;

    @FXML
    private Label lblStartDate;

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblTargetAudience;

    @FXML
    private Label lblTeamMembers;

    @FXML
    private Label lblUpdated;

    @FXML
    private TabPane tabCampaign;

    @FXML
    private Tab tabHistory;

    @FXML
    private Tab tabOverview;

    @FXML
    private Tab tabPerformance;

    @FXML
    private Tab tabRelatedPosts;

    @FXML
    private Tab tabTasks;

    @FXML
    private TableView<?> tblHistory;

    @FXML
    void backOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/CampaignContainer.fxml"));
        StackPane container = (StackPane) btnBack.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void editOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EditCampaignForm.fxml"));
        StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void openPerformanceOnAction(ActionEvent event) {
        tabCampaign.getSelectionModel().select(2);
    }

    @FXML
    void viewHistoryOnAction(ActionEvent event) {
        tabCampaign.getSelectionModel().select(1);
    }
}
