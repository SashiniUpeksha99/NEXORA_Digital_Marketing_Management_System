package lk.ijse.nexora.model;

import java.math.BigDecimal;

public class Employee {
    private int employeeId;
    private Integer userId;
    private int departmentId;
    private String name;
    private String designation;
    private BigDecimal basicSalary;
    private boolean active;

    public Employee(){

    }

    public Employee(int employeeId, Integer userId, int departmentId, String name, String designation, BigDecimal basicSalary, boolean active) {
        this.employeeId = employeeId;
        this.userId = userId;
        this.departmentId = departmentId;
        this.name = name;
        this.designation = designation;
        this.basicSalary = basicSalary;
        this.active = active;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public BigDecimal getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(BigDecimal basicSalary) {
        this.basicSalary = basicSalary;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", userId=" + userId +
                ", departmentId=" + departmentId +
                ", name='" + name + '\'' +
                ", designation='" + designation + '\'' +
                ", basicSalary=" + basicSalary +
                ", active=" + active +
                '}';
    }
}
