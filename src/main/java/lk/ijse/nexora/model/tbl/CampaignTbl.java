package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class CampaignTbl {
    private int campaignId;
    private String campaignName;
    private String campaignClient;
    private String campaignManager;
    private Date endDate;
    private boolean status;

    public CampaignTbl() {
    }

    public CampaignTbl(int campaignId, String campaignName, String campaignClient, String campaignManager, Date endDate, boolean status) {
        this.campaignId = campaignId;
        this.campaignName = campaignName;
        this.campaignClient = campaignClient;
        this.campaignManager = campaignManager;
        this.endDate = endDate;
        this.status = status;
    }

    public int getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(int campaignId) {
        this.campaignId = campaignId;
    }

    public String getCampaignName() {
        return campaignName;
    }

    public void setCampaignName(String campaignName) {
        this.campaignName = campaignName;
    }

    public String getCampaignClient() {
        return campaignClient;
    }

    public void setCampaignClient(String campaignClient) {
        this.campaignClient = campaignClient;
    }

    public String getCampaignManager() {
        return campaignManager;
    }

    public void setCampaignManager(String campaignManager) {
        this.campaignManager = campaignManager;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CampaignTbl{" +
                "campaignId=" + campaignId +
                ", campaignName='" + campaignName + '\'' +
                ", campaignClient='" + campaignClient + '\'' +
                ", campaignManager='" + campaignManager + '\'' +
                ", endDate=" + endDate +
                ", status=" + status +
                '}';
    }
}
