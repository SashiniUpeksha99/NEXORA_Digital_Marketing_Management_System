package lk.ijse.nexora.model.tbl;

import java.util.Date;

public class ProjectTbl {
    private int projectId;
    private String projectName;
    private String clientName;
    private String managerName;
    private Date deadline;
    private String status;

    public ProjectTbl() {
    }

    public ProjectTbl(int projectId, String projectName, String clientName, String managerName, Date deadline, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.clientName = clientName;
        this.managerName = managerName;
        this.deadline = deadline;
        this.status = status;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ProjectTbl{" +
                "projectId=" + projectId +
                ", projectName='" + projectName + '\'' +
                ", clientName='" + clientName + '\'' +
                ", managerName='" + managerName + '\'' +
                ", deadline=" + deadline +
                ", status='" + status + '\'' +
                '}';
    }
}
