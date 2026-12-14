package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class ContentTbl {
    private int contentId;
    private String contentTitle;
    private String campaignName;
    private String creator;
    private Date dueDate;
    private String status;

    public ContentTbl() {
    }

    public ContentTbl(int contentId, String contentTitle, String campaignName, String creator, Date dueDate, String status) {
        this.contentId = contentId;
        this.contentTitle = contentTitle;
        this.campaignName = campaignName;
        this.creator = creator;
        this.dueDate = dueDate;
        this.status = status;
    }

    public int getContentId() {
        return contentId;
    }

    public void setContentId(int contentId) {
        this.contentId = contentId;
    }

    public String getContentTitle() {
        return contentTitle;
    }

    public void setContentTitle(String contentTitle) {
        this.contentTitle = contentTitle;
    }

    public String getCampaignName() {
        return campaignName;
    }

    public void setCampaignName(String campaignName) {
        this.campaignName = campaignName;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ContentTbl{" +
                "contentId=" + contentId +
                ", contentTitle='" + contentTitle + '\'' +
                ", campaignName='" + campaignName + '\'' +
                ", creator='" + creator + '\'' +
                ", dueDate=" + dueDate +
                ", status='" + status + '\'' +
                '}';
    }
}
