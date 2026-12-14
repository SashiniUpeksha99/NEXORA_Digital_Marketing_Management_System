package lk.ijse.nexora.model.tbl;

public class AccountHealthTbl {
    private String accountName;
    private String platform;
    private String lastCheckTime;
    private String status;

    public AccountHealthTbl() {
    }

    public AccountHealthTbl(String accountName, String platform, String lastCheckTime, String status) {
        this.accountName = accountName;
        this.platform = platform;
        this.lastCheckTime = lastCheckTime;
        this.status = status;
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

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "AccountHealthTbl{" +
                "accountName='" + accountName + '\'' +
                ", platform='" + platform + '\'' +
                ", lastCheckTime='" + lastCheckTime + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
