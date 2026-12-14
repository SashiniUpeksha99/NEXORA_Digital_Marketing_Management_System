package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class RequestTbl {
    private int requestId;
    private String clientName;
    private String serviceOrPackageName;
    private Date requestStartDate;
    private String status;

    public RequestTbl() {
    }

    public RequestTbl(int requestId, String clientName, String serviceOrPackageName, Date requestStartDate, String status) {
        this.requestId = requestId;
        this.clientName = clientName;
        this.serviceOrPackageName = serviceOrPackageName;
        this.requestStartDate = requestStartDate;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getServiceOrPackageName() {
        return serviceOrPackageName;
    }

    public void setServiceOrPackageName(String serviceOrPackageName) {
        this.serviceOrPackageName = serviceOrPackageName;
    }

    public Date getRequestStartDate() {
        return requestStartDate;
    }

    public void setRequestStartDate(Date requestStartDate) {
        this.requestStartDate = requestStartDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "RequestTbl{" +
                "requestId=" + requestId +
                ", clientName='" + clientName + '\'' +
                ", serviceOrPackageName='" + serviceOrPackageName + '\'' +
                ", requestStartDate=" + requestStartDate +
                ", status='" + status + '\'' +
                '}';
    }
}
