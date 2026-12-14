package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class PostTypesTbl {
    private String postCaption;
    private String platform;
    private String client;
    private Date date;
    private String engagement;
    private String status;

    public PostTypesTbl() {
    }

    public PostTypesTbl(String postCaption, String platform, String client, Date date, String engagement, String status) {
        this.postCaption = postCaption;
        this.platform = platform;
        this.client = client;
        this.date = date;
        this.engagement = engagement;
        this.status = status;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getEngagement() {
        return engagement;
    }

    public void setEngagement(String engagement) {
        this.engagement = engagement;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PostTypesTbl{" +
                "postCaption='" + postCaption + '\'' +
                ", platform='" + platform + '\'' +
                ", client='" + client + '\'' +
                ", date=" + date +
                ", engagement='" + engagement + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
