package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class EmployeeTbl {
    private int employeeId;
    private String employeeFullName;
    private String employeeDepartment;
    private String employeeDesignation;
    private Date employeeHired;
    private boolean employeesStatus;

    public EmployeeTbl() {

    }

    public EmployeeTbl(int employeeId, String employeeFullName, String employeeDepartment, String employeeDesignation, Date employeeHired, boolean employeesStatus) {
        this.employeeId = employeeId;
        this.employeeFullName = employeeFullName;
        this.employeeDepartment = employeeDepartment;
        this.employeeDesignation = employeeDesignation;
        this.employeeHired = employeeHired;
        this.employeesStatus = employeesStatus;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }

    public String getEmployeeDepartment() {
        return employeeDepartment;
    }

    public void setEmployeeDepartment(String employeeDepartment) {
        this.employeeDepartment = employeeDepartment;
    }

    public String getEmployeeDesignation() {
        return employeeDesignation;
    }

    public void setEmployeeDesignation(String employeeDesignation) {
        this.employeeDesignation = employeeDesignation;
    }

    public Date getEmployeeHired() {
        return employeeHired;
    }

    public void setEmployeeHired(Date employeeHired) {
        this.employeeHired = employeeHired;
    }

    public boolean isEmployeesStatus() {
        return employeesStatus;
    }

    public void setEmployeesStatus(boolean employeesStatus) {
        this.employeesStatus = employeesStatus;
    }

    @Override
    public String toString() {
        return "EmployeeTbl{" +
                "employeeId=" + employeeId +
                ", employeeFullName='" + employeeFullName + '\'' +
                ", employeeDepartment='" + employeeDepartment + '\'' +
                ", employeeDesignation='" + employeeDesignation + '\'' +
                ", employeeHired=" + employeeHired +
                ", employeesStatus=" + employeesStatus +
                '}';
    }
}
