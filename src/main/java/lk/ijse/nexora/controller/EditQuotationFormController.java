package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EditQuotationFormController implements Initializable {

    @FXML
    private Button btnAddLineItem;
    @FXML
    private Button btnCancel;
    @FXML
    private Button btnUpdate;
    @FXML
    private ComboBox<?> cmbInternalReviewer;
    @FXML
    private ComboBox<?> cmbPaymentTerms;
    @FXML
    private ComboBox<?> cmbServiceRequest;
    @FXML
    private ComboBox<?> cmbStatus;
    @FXML
    private TableColumn<?, ?> colAction;
    @FXML
    private TableColumn<?, ?> colAmount;
    @FXML
    private TableColumn<?, ?> colDescription;
    @FXML
    private TableColumn<?, ?> colQty;
    @FXML
    private TableColumn<?, ?> colUnitPrice;
    @FXML
    private DatePicker dpIssueDate;
    @FXML
    private DatePicker dpValidUntil;
    @FXML
    private Label lblDiscount;
    @FXML
    private Label lblSubtotal;
    @FXML
    private Label lblTax;
    @FXML
    private Label lblTotal;
    @FXML
    private TableView<?> tblLineItems;
    @FXML
    private TextField txtAdvertisingAllocation;
    @FXML
    private TextField txtCampaign;
    @FXML
    private TextField txtClient;
    @FXML
    private TextField txtDiscount;
    @FXML
    private TextField txtNotes;
    @FXML
    private TextField txtPackage;
    @FXML
    private TextField txtTaxRate;

    @FXML
    void addLineItemOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AddQuotationLineItem.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());

        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/QuotationContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void updateOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/QuotationContainer.fxml"));
        StackPane container = (StackPane) btnUpdate.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
