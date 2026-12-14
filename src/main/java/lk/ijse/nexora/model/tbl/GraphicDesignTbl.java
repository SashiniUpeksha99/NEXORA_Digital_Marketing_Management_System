package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class GraphicDesignTbl {
    private int designId;
    private String designTitle;
    private String campaignName;
    private String designer;
    private Date dueDate;
    private String status;

    public GraphicDesignTbl() {
    }

    public GraphicDesignTbl(int designId, String designTitle, String campaignName, String designer, Date dueDate, String status) {
        this.designId = designId;
        this.designTitle = designTitle;
        this.campaignName = campaignName;
        this.designer = designer;
        this.dueDate = dueDate;
        this.status = status;
    }

    public int getDesignId() {
        return designId;
    }

    public void setDesignId(int designId) {
        this.designId = designId;
    }

    public String getDesignTitle() {
        return designTitle;
    }

    public void setDesignTitle(String designTitle) {
        this.designTitle = designTitle;
    }

    public String getCampaignName() {
        return campaignName;
    }

    public void setCampaignName(String campaignName) {
        this.campaignName = campaignName;
    }

    public String getDesigner() {
        return designer;
    }

    public void setDesigner(String designer) {
        this.designer = designer;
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
        return "GraphicDesignTbl{" +
                "designId=" + designId +
                ", designTitle='" + designTitle + '\'' +
                ", campaignName='" + campaignName + '\'' +
                ", designer='" + designer + '\'' +
                ", dueDate=" + dueDate +
                ", status='" + status + '\'' +
                '}';
    }
}
