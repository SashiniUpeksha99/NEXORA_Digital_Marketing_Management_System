package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AuditTrailController implements Initializable {
    @FXML
    private Button btnExportAuditLog;

    @FXML
    private ComboBox<?> cmbAction;

    @FXML
    private ComboBox<?> cmbDate;

    @FXML
    private ComboBox<?> cmbModule;

    @FXML
    private ComboBox<?> cmbUser;

    @FXML
    private TableColumn<?, ?> colAuditA;

    @FXML
    private TableColumn<?, ?> colAuditD;

    @FXML
    private TableColumn<?, ?> colAuditDesc;

    @FXML
    private TableColumn<?, ?> colAuditDev;

    @FXML
    private TableColumn<?, ?> colAuditM;

    @FXML
    private TableColumn<?, ?> colAuditR;

    @FXML
    private TableColumn<?, ?> colAuditU;

    @FXML
    private TableView<?> tblAudit;

    @FXML
    void exportAuditLogOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        // Base CSS
        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Export / Print");
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
