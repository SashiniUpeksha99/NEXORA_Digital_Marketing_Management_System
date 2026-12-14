package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class QuotationTbl {
    private int quotationId;
    private String clientName;
    private String packageName;
    private double agencyFee;
    private Date validUntilDate;
    private boolean status;

    public QuotationTbl() {
    }

    public QuotationTbl(int quotationId, String clientName, String packageName, double agencyFee, Date validUntilDate, boolean status) {
        this.quotationId = quotationId;
        this.clientName = clientName;
        this.packageName = packageName;
        this.agencyFee = agencyFee;
        this.validUntilDate = validUntilDate;
        this.status = status;
    }

    public int getQuotationId() {
        return quotationId;
    }

    public void setQuotationId(int quotationId) {
        this.quotationId = quotationId;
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

    public Date getValidUntilDate() {
        return validUntilDate;
    }

    public void setValidUntilDate(Date validUntilDate) {
        this.validUntilDate = validUntilDate;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "QuotationTbl{" +
                "quotationId=" + quotationId +
                ", clientName='" + clientName + '\'' +
                ", packageName='" + packageName + '\'' +
                ", agencyFee=" + agencyFee +
                ", validUntilDate=" + validUntilDate +
                ", status=" + status +
                '}';
    }
}
