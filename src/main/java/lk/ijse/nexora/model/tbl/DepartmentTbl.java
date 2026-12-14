package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class DepartmentTbl {
    private int departmentId;
    private String departmentName;
    private String manager;
    private int employeesCount;
    private Date updated;
    private boolean status;

    public DepartmentTbl() {

    }

    public DepartmentTbl(int departmentId, String departmentName, String manager, int employeesCount, Date updated, boolean status) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.manager = manager;
        this.employeesCount = employeesCount;
        this.updated = updated;
        this.status = status;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public int getEmployeesCount() {
        return employeesCount;
    }

    public void setEmployeesCount(int employeesCount) {
        this.employeesCount = employeesCount;
    }

    public Date getUpdated() {
        return updated;
    }

    public void setUpdated(Date updated) {
        this.updated = updated;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "DepartmentTbl{" +
                "departmentId=" + departmentId +
                ", departmentName='" + departmentName + '\'' +
                ", manager='" + manager + '\'' +
                ", employeesCount=" + employeesCount +
                ", updated=" + updated +
                ", status=" + status +
                '}';
    }

//    CREATE TABLE department (
//    department_id   VARCHAR(10)  PRIMARY KEY,          -- DEP-024
//    department_name VARCHAR(100) NOT NULL,
//    manager         VARCHAR(100),                      -- Ishara S.
//    updated_date    DATE         NOT NULL DEFAULT (CURRENT_DATE),
//    status          VARCHAR(20)  NOT NULL DEFAULT 'Active'
//            );
}
