package lk.ijse.nexora.model.tbl;

public class AttendanceTbl {

    private int attendanceId;
    private int employeeId;
    private String employeeName;
    private String checkIn;
    private String checkOut;
    private String workingHours;
    private String status;

    public AttendanceTbl() {

    }

    public AttendanceTbl(int attendanceId, int employeeId, String employeeName, String checkIn, String checkOut, String workingHours, String status) {
        this.attendanceId = attendanceId;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.workingHours = workingHours;
        this.status = status;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }

    public String getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(String workingHours) {
        this.workingHours = workingHours;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "AttendanceTbl{" +
                "attendanceId=" + attendanceId +
                ", employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", checkIn='" + checkIn + '\'' +
                ", checkOut='" + checkOut + '\'' +
                ", workingHours='" + workingHours + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}