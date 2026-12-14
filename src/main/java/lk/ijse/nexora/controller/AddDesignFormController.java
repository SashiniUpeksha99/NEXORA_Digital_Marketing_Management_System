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

public class AddDesignFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private TextField txtDesignTitle;
    @FXML private ComboBox<String> cmbClient;
    @FXML private ComboBox<String> cmbCampaign;
    @FXML private ComboBox<String> cmbDesigner;
    @FXML private ComboBox<String> cmbDesignType;
    @FXML private TextField txtDimensions;
    @FXML private ComboBox<String> cmbFormat;
    @FXML private TextArea txaRequirements;
    @FXML private DatePicker dtpDueDate;
    @FXML private TextField txtRevisionNumber;
    @FXML private TextArea txaFeedback;
    @FXML private TextField txtAttachments;
    @FXML private ComboBox<String> cmbReviewer;
    @FXML private ComboBox<String> cmbStatus;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/GraphicDesignerContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void saveOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/GraphicDesignerContainer.fxml"));
        StackPane container = (StackPane) btnSave.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Reference choices and persistence are connected when the module logic is added.
    }
}
