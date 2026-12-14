package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class PayrollTbl {
    private int payrollId;
    private String employeeName;
    private double basicSalary;
    private double netSalary;
    private Date period;
    private boolean status;

    public PayrollTbl() {
    }

    public PayrollTbl(int payrollId, String employeeName, double basicSalary, double netSalary, Date period, boolean status) {
        this.payrollId = payrollId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        this.netSalary = netSalary;
        this.period = period;
        this.status = status;
    }

    public int getPayrollId() {
        return payrollId;
    }

    public void setPayrollId(int payrollId) {
        this.payrollId = payrollId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public Date getPeriod() {
        return period;
    }

    public void setPeriod(Date period) {
        this.period = period;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PayrollTbl{" +
                "payrollId=" + payrollId +
                ", employeeName='" + employeeName + '\'' +
                ", basicSalary=" + basicSalary +
                ", netSalary=" + netSalary +
                ", period=" + period +
                ", status=" + status +
                '}';
    }
}
