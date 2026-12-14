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

public class EditSubscriptionController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbAccountManager;

    @FXML
    private ComboBox<?> cmbBillingCycle;

    @FXML
    private ComboBox<?> cmbClient;

    @FXML
    private ComboBox<?> cmbPackage;

    @FXML
    private ComboBox<?> cmbPaymentTerms;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private DatePicker dtpNextBillingDate;

    @FXML
    private DatePicker dtpStartDate;

    @FXML
    private TabPane tabForm;

    @FXML
    private TextArea txaNotes;

    @FXML
    private TextField txtAgreedAgencyFee;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        ServicePackageSubscriptionContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        ServicePackageSubscriptionContainerController.startTab = 2;

        Parent root = FXMLLoader.load(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
