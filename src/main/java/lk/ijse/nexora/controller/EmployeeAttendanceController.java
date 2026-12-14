package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class EmployeeAttendanceController implements Initializable {
    @FXML
    private Button btnFingerprintEnrolment;

    @FXML
    private Button btnManualCorrection;

    @FXML
    private Button btnRecordCheckInOut;

    @FXML
    private TableColumn<?, ?> colAttendanceActions;

    @FXML
    private TableColumn<?, ?> colAttendanceE;

    @FXML
    private TableColumn<?, ?> colAttendanceH;

    @FXML
    private TableColumn<?, ?> colAttendanceIn;

    @FXML
    private TableColumn<?, ?> colAttendanceOut;

    @FXML
    private TableColumn<?, ?> colAttendanceS;

    @FXML
    private Button tabAttendance;

    @FXML
    private Button tabDepartments;

    @FXML
    private Button tabEmployees;

    @FXML
    private Button tabLeaveRequests;

    @FXML
    private Button tabPayroll;

    @FXML
    private Button tabPerformance;

    @FXML
    private TableView<?> tblAttendance;

    @FXML
    void fingerprintEnrolmentOnAction(ActionEvent event) {

    }

    @FXML
    void manualCorrectionOnAction(ActionEvent event) {

    }

    @FXML
    void recordCheckInOutOnAction(ActionEvent event) {

    }

    @FXML
    void tabAttendanceOnAction(ActionEvent event) {

    }

    @FXML
    void tabDepartmentsOnAction(ActionEvent event) {

    }

    @FXML
    void tabEmployeesOnAction(ActionEvent event) {

    }

    @FXML
    void tabLeaveRequestsOnAction(ActionEvent event) {

    }

    @FXML
    void tabPayrollOnAction(ActionEvent event) {

    }

    @FXML
    void tabPerformanceOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
