package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class SubscriptionTbl {
    private int subscriptionId;
    private String clientName;
    private String packageName;
    private double agencyFee;
    private Date nextInvoiceDate;
    private boolean status;

    public SubscriptionTbl() {
    }

    public SubscriptionTbl(int subscriptionId, String clientName, String packageName, double agencyFee, Date nextInvoiceDate, boolean status) {
        this.subscriptionId = subscriptionId;
        this.clientName = clientName;
        this.packageName = packageName;
        this.agencyFee = agencyFee;
        this.nextInvoiceDate = nextInvoiceDate;
        this.status = status;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(int subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public double getAgencyFee() {
        return agencyFee;
    }

    public void setAgencyFee(double agencyFee) {
        this.agencyFee = agencyFee;
    }

    public Date getNextInvoiceDate() {
        return nextInvoiceDate;
    }

    public void setNextInvoiceDate(Date nextInvoiceDate) {
        this.nextInvoiceDate = nextInvoiceDate;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SubscriptionTbl{" +
                "subscriptionId=" + subscriptionId +
                ", clientName='" + clientName + '\'' +
                ", packageName='" + packageName + '\'' +
                ", agencyFee=" + agencyFee +
                ", nextInvoiceDate=" + nextInvoiceDate +
                ", status=" + status +
                '}';
    }
}
