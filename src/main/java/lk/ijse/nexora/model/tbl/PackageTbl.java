package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class PackageTbl {
    private int packageId;
    private String packageName;
    private String billingCycle;
    private double agencyFee;
    private Date updateDate;
    private boolean status;

    public PackageTbl() {
    }

    public PackageTbl(int packageId, String packageName, String billingCycle, double agencyFee, Date updateDate, boolean status) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.billingCycle = billingCycle;
        this.agencyFee = agencyFee;
        this.updateDate = updateDate;
        this.status = status;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public double getAgencyFee() {
        return agencyFee;
    }

    public void setAgencyFee(double agencyFee) {
        this.agencyFee = agencyFee;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PackageTbl{" +
                "packageId=" + packageId +
                ", packageName='" + packageName + '\'' +
                ", billingCycle='" + billingCycle + '\'' +
                ", agencyFee=" + agencyFee +
                ", updateDate=" + updateDate +
                ", status=" + status +
                '}';
    }
}
