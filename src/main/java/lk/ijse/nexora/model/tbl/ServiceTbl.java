package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class ServiceTbl {
    private int serviceId;
    private String serviceName;
    private double unitPrice;
    private double basePrice;
    private Date updateDate;
    private boolean status;

    public ServiceTbl() {
    }

    public ServiceTbl(int serviceId, String serviceName, double unitPrice, double basePrice, Date updateDate, boolean status) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.unitPrice = unitPrice;
        this.basePrice = basePrice;
        this.updateDate = updateDate;
        this.status = status;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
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
        return "ServiceTbl{" +
                "serviceId=" + serviceId +
                ", serviceName='" + serviceName + '\'' +
                ", unitPrice=" + unitPrice +
                ", basePrice=" + basePrice +
                ", updateDate=" + updateDate +
                ", status=" + status +
                '}';
    }
}
