package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FingerPrintUnavailableController implements Initializable {

    @FXML
    private Button btnManual;

    @FXML
    private Button btnRetryFingerprintEnrollment;

    @FXML
    void manualOnAction(ActionEvent event) throws IOException {

//        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//        stage.close();
//
//        EmployeeContainerController.startTab = 2;
//
//        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
//        StackPane container = (StackPane) btnManual.getScene().lookup("#AdminDashBoardLoder");
//        container.getChildren().setAll(root);

        Stage popup = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Window owner = popup.getOwner();                       // main dashboard window
        StackPane container = (StackPane) owner.getScene().lookup("#AdminDashBoardLoder");

        EmployeeContainerController.startTab = 2;
        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        container.getChildren().setAll(root);
        popup.close();
    }

    @FXML
    void retryOnAction(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();

//        EmployeeContainerController.startTab = 3;
//
//        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
//        StackPane container = (StackPane) btnRetryFingerprintEnrollment.getScene().lookup("#AdminDashBoardLoder");
//        container.getChildren().setAll(root);
//
//        Stage popup = (Stage) ((Node) event.getSource()).getScene().getWindow();
//        Window owner = popup.getOwner();                       // main dashboard window
//        StackPane container = (StackPane) owner.getScene().lookup("#AdminDashBoardLoder");
//
//        EmployeeContainerController.startTab = 3;
//        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
//        container.getChildren().setAll(root);
//        popup.close();

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
