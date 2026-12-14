package lk.ijse.nexora.model.tbl;

public class SocialAccountsTbl {
    private int accountId;
    private String accountName;
    private String platform;
    private String client;
    private String lastCheckedDateTime;
    private String status;

    public SocialAccountsTbl() {
    }

    public SocialAccountsTbl(int accountId, String accountName, String platform, String client, String lastCheckedDateTime, String status) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.platform = platform;
        this.client = client;
        this.lastCheckedDateTime = lastCheckedDateTime;
        this.status = status;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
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

    public String getLastCheckedDateTime() {
        return lastCheckedDateTime;
    }

    public void setLastCheckedDateTime(String lastCheckedDateTime) {
        this.lastCheckedDateTime = lastCheckedDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SocialAccountsTbl{" +
                "accountId=" + accountId +
                ", accountName='" + accountName + '\'' +
                ", platform='" + platform + '\'' +
                ", client='" + client + '\'' +
                ", lastCheckedDateTime='" + lastCheckedDateTime + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
