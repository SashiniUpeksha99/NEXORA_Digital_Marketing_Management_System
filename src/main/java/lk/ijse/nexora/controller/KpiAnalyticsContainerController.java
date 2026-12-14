package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class KpiAnalyticsContainerController implements Initializable {
    @FXML private Button btnRecordMetrics;
    @FXML private Label lblSummary;

    @FXML void recordMetricsOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnRecordMetrics, "AddKpiObservationForm");
    }

    @FXML void observationsOnAction(ActionEvent event) {
        AdminUiNavigator.show((Button) event.getSource(), "KpiObservationsContainer");
    }

    @FXML void budgetRoiOnAction(ActionEvent event) {
        AdminUiNavigator.show((Button) event.getSource(), "BudgetRoiContainer");
    }

    @FXML void exportOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Export report");
    }

    @FXML void filterOnAction(ActionEvent event) {
        AdminUiNavigator.uiOnly("Filter analytics");
    }

    @FXML void dailyOnAction(ActionEvent event) { showPeriod("Daily"); }
    @FXML void weeklyOnAction(ActionEvent event) { showPeriod("Weekly"); }
    @FXML void monthlyOnAction(ActionEvent event) { showPeriod("Monthly"); }
    @FXML void quarterlyOnAction(ActionEvent event) { showPeriod("Quarterly"); }
    @FXML void yearlyOnAction(ActionEvent event) { showPeriod("Yearly"); }

    private void showPeriod(String period) {
        lblSummary.setText(period + " view | No observations have been loaded yet.");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Metric cards and charts show database observations when module logic is connected.
    }
}
