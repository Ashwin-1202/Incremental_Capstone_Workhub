package entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Manager extends Employee {

    private List<Employee> directReports = new ArrayList<>();

    public Manager() { super(); }

    public Manager(int employeeID, String firstName, String lastName, String email,
                   int departmentID, Integer managerID, LocalDate hireDate, BigDecimal salary) {
        super(employeeID, firstName, lastName, email, departmentID, managerID, hireDate, salary);
    }

    public List<Employee> getDirectReports() { return directReports; }
    public void setDirectReports(List<Employee> directReports) { this.directReports = directReports; }

    public void approveLeave(LeaveRequest leaveRequest) {
        if (leaveRequest == null)
            throw new IllegalArgumentException("Leave request cannot be null");
        if (!leaveRequest.getStatus().equalsIgnoreCase("Pending"))
            throw new IllegalStateException("Only pending leave can be approved");
        leaveRequest.approve();
    }

    public void conductReview(Employee employee) {
        if (employee == null)
            throw new IllegalArgumentException("Employee cannot be null");
    }

    @Override
    public String toString() {
        return "Manager{" + super.toString() + ", reports=" + directReports.size() + "}";
    }
}