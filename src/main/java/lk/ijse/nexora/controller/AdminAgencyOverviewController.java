package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Button;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminAgencyOverviewController implements Initializable {
    @FXML
    private Button btnCampaign;

    @FXML
    private Button btnClient;

    @FXML
    private Button btnGenerateReport;

    @FXML
    private Button btnOpenApprovalQueue;

    @FXML
    private Button btnSocialPost;

    @FXML
    private Button btnTask;

    @FXML
    private BarChart<?, ?> chartCampaigns;

    @FXML
    private BarChart<?, ?> chartEngagement;

    @FXML
    private LineChart<?, ?> chartClients;

    @FXML
    private LineChart<?, ?> chartRevenue;

    @FXML
    private TableColumn<?, ?> colDeliveryOwner;

    @FXML
    private TableColumn<?, ?> colDeliveryProgress;

    @FXML
    private TableColumn<?, ?> colDeliveryProject;

    @FXML
    private TableColumn<?, ?> colDeliveryStatus;

    @FXML
    private TableColumn<?, ?> colTopcampaignsCampaign;

    @FXML
    private TableColumn<?, ?> colTopcampaignsConv;

    @FXML
    private TableColumn<?, ?> colTopcampaignsCtr;

    @FXML
    private TableColumn<?, ?> colTopcampaignsPlatform;

    @FXML
    private TableColumn<?, ?> colTopcampaignsRoi;

    @FXML
    private TabPane tabOverview;

    @FXML
    private TableView<?> tblDelivery;

    @FXML
    private TableView<?> tblTopCampaigns;

    @FXML
    void campaignOnAction(ActionEvent event) {

    }

    @FXML
    void clientOnAction(ActionEvent event) {

    }

    @FXML
    void generateReportOnAction(ActionEvent event) {

    }

    @FXML
    void openApprovalQueueOnAction(ActionEvent event) {

    }

    @FXML
    void socialPostOnAction(ActionEvent event) {

    }

    @FXML
    void taskOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
