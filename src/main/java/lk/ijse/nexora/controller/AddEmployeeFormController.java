package lk.ijse.nexora.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import lk.ijse.nexora.model.core.AppContext;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class AddEmployeeFormController implements Initializable {
    @FXML private Button btnCancel;
    @FXML private Button btnSave;
    @FXML private ComboBox<DepartmentChoice> cmbDepartment;
    @FXML private ComboBox<String> cmbJobRoleDesignation;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TextField txtBasicSalary;
    @FXML private TextField txtFullName;

    private record DepartmentChoice(long id, String name) {
        @Override public String toString() { return name; }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            for (Map<String,Object> department : AppContext.backend().list(AppContext.session(), "Department")) {
                cmbDepartment.getItems().add(new DepartmentChoice(
                        ((Number) department.get("department_id")).longValue(),
                        String.valueOf(department.get("name"))));
            }
            cmbJobRoleDesignation.setItems(FXCollections.observableArrayList(
                    "Manager", "Designer", "Content Creator", "Social Media Executive", "Analyst"));
            cmbJobRoleDesignation.setEditable(true);
            cmbStatus.setItems(FXCollections.observableArrayList("Active", "Disabled"));
            cmbStatus.setValue("Active");
        } catch (RuntimeException exception) {
            new Alert(Alert.AlertType.ERROR, exception.getMessage()).show();
        }
    }

    @FXML
    void cancelOnAction(ActionEvent event) {
        showEmployees(btnCancel);
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        if (cmbDepartment.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Choose a department.").show();
            return;
        }
        try {
            String designation = cmbJobRoleDesignation.getEditor().getText().trim();
            AppContext.backend().create(AppContext.session(), "Employee", Map.of(
                    "department_id", cmbDepartment.getValue().id(),
                    "name", txtFullName.getText().trim(),
                    "designation", designation,
                    "basic_salary", txtBasicSalary.getText().trim(),
                    "active", cmbStatus.getValue().equals("Active")));
            new Alert(Alert.AlertType.INFORMATION, "Employee saved successfully.").show();
            showEmployees(btnSave);
        } catch (RuntimeException exception) {
            new Alert(Alert.AlertType.ERROR, exception.getMessage()).show();
        }
    }

    private void showEmployees(Button source) {
        StackPane container = (StackPane) source.getScene().lookup("#AdminDashBoardLoder");
        if (container != null) container.getChildren().setAll(new DataWorkspaceController("Employees", "Employee", "Department", "Attendance", "LeaveRequest", "Payroll", "SalaryPayment"));
    }
}
