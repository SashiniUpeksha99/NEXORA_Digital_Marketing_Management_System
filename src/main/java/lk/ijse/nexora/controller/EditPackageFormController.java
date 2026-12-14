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

public class EditPackageFormController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbBillingCycle;

    @FXML
    private ComboBox<?> cmbPlatforms;

    @FXML
    private ComboBox<?> cmbServices;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private TabPane tabForm;

    @FXML
    private TextArea txaDeliverables;

    @FXML
    private TextArea txaDescription;

    @FXML
    private TextField txtAdvertisingBudget;

    @FXML
    private TextField txtAgencyFee;

    @FXML
    private TextField txtPackageName;

    @FXML
    private TextField txtRevisionAllowance;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        ServicePackageSubscriptionContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        ServicePackageSubscriptionContainerController.startTab = 1;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
