package entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LeaveRequest {

    private int leaveID;
    private Employee employee;        // composition
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status = "Pending";

    public LeaveRequest() { }

    public LeaveRequest(int leaveID, Employee employee, String leaveType,
                        LocalDate startDate, LocalDate endDate, String status) {
        this.leaveID = leaveID;
        this.employee = employee;
        this.leaveType = leaveType;
        setStartDate(startDate);
        setEndDate(endDate);
        this.status = (status == null) ? "Pending" : status;
        validateDateRange();
    }

    public int getLeaveID() { return leaveID; }
    public void setLeaveID(int leaveID) { this.leaveID = leaveID; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    private void validateDateRange() {
        if (startDate != null && endDate != null && endDate.isBefore(startDate))
            throw new IllegalArgumentException("End date cannot be before start date");
    }

    public void approve() { this.status = "Approved"; }
    public void reject()  { this.status = "Rejected"; }

    public long calculateDays() {
        if (startDate == null || endDate == null) return 0;
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    @Override
    public String toString() {
        return "LeaveRequest{id=" + leaveID + ", emp=" + (employee != null ? employee.getEmployeeID() : "?")
                + ", type=" + leaveType + ", " + startDate + "→" + endDate
                + ", status=" + status + ", days=" + calculateDays() + "}";
    }
}