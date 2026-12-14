package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class PostTbl {
    private int postId;
    private String postCaption;
    private String platform;
    private String client;
    private Date ScheduledDate;
    private String status;

    public PostTbl() {
    }

    public PostTbl(int postId, String postCaption, String platform, String client, Date scheduledDate, String status) {
        this.postId = postId;
        this.postCaption = postCaption;
        this.platform = platform;
        this.client = client;
        ScheduledDate = scheduledDate;
        this.status = status;
    }

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public String getPostCaption() {
        return postCaption;
    }

    public void setPostCaption(String postCaption) {
        this.postCaption = postCaption;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public Date getScheduledDate() {
        return ScheduledDate;
    }

    public void setScheduledDate(Date scheduledDate) {
        ScheduledDate = scheduledDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PostTbl{" +
                "postId=" + postId +
                ", postCaption='" + postCaption + '\'' +
                ", platform='" + platform + '\'' +
                ", client='" + client + '\'' +
                ", ScheduledDate=" + ScheduledDate +
                ", status='" + status + '\'' +
                '}';
    }
}
