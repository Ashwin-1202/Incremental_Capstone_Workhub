package entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Timesheet {

    private int timesheetID;
    private Employee employee;         // composition
    private LocalDate workDate;
    private BigDecimal hoursWorked;
    private BigDecimal overtimeHours;

    public Timesheet() { }

    public Timesheet(int timesheetID, Employee employee, LocalDate workDate,
                     BigDecimal hoursWorked, BigDecimal overtimeHours) {
        this.timesheetID = timesheetID;
        this.employee = employee;
        setWorkDate(workDate);
        setHoursWorked(hoursWorked);
        setOvertimeHours(overtimeHours);
    }

    public int getTimesheetID() { return timesheetID; }
    public void setTimesheetID(int timesheetID) { this.timesheetID = timesheetID; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public LocalDate getWorkDate() { return workDate; }
    public void setWorkDate(LocalDate workDate) { this.workDate = workDate; }

    public BigDecimal getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(BigDecimal hoursWorked) {
        if (hoursWorked == null || hoursWorked.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Hours worked cannot be negative");
        if (hoursWorked.compareTo(new BigDecimal("24")) > 0)
            throw new IllegalArgumentException("Hours worked cannot exceed 24 in a day");
        this.hoursWorked = hoursWorked;
    }

    public BigDecimal getOvertimeHours() { return overtimeHours; }
    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = (overtimeHours == null) ? BigDecimal.ZERO : overtimeHours;
    }

    public boolean validateHours() {
        if (hoursWorked == null) return false;
        return hoursWorked.compareTo(BigDecimal.ZERO) >= 0
            && hoursWorked.compareTo(new BigDecimal("24")) <= 0;
    }

    @Override
    public String toString() {
        return "Timesheet{id=" + timesheetID + ", emp=" + (employee != null ? employee.getEmployeeID() : "?")
                + ", date=" + workDate + ", hours=" + hoursWorked + ", ot=" + overtimeHours + "}";
    }
}