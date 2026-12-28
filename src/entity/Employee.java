package entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Employee {

    private int employeeID;
    private String firstName;
    private String lastName;
    private String email;
    private int departmentID;
    private Integer managerID;       
    private LocalDate hireDate;
    private BigDecimal salary;

    public Employee() { }

    public Employee(int employeeID, String firstName, String lastName, String email,
                    int departmentID, Integer managerID, LocalDate hireDate, BigDecimal salary) {
        this.employeeID = employeeID;
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        this.departmentID = departmentID;
        this.managerID = managerID;
        this.hireDate = hireDate;
        setSalary(salary);
    }

    // ---- getters / setters ----
    public int getEmployeeID() { return employeeID; }
    public void setEmployeeID(int employeeID) { this.employeeID = employeeID; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name cannot be empty");
        this.firstName = firstName;
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("Last name cannot be empty");
        this.lastName = lastName;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Invalid email: " + email);
        this.email = email;
    }

    public int getDepartmentID() { return departmentID; }
    public void setDepartmentID(int departmentID) { this.departmentID = departmentID; }

    public Integer getManagerID() { return managerID; }
    public void setManagerID(Integer managerID) {
        if (managerID != null && managerID == this.employeeID)
            throw new IllegalArgumentException("Employee cannot be their own manager");
        this.managerID = managerID;
    }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) {
        if (salary == null || salary.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Salary must be non-negative");
        this.salary = salary;
    }

    public void requestLeave(LeaveRequest leaveRequest) {
        if (leaveRequest == null)
            throw new IllegalArgumentException("Leave request cannot be null");
        leaveRequest.setEmployee(this);
    }

    public List<Employee> getDirectReports() {
        // TODO Sprint 3/4: delegate to service layer using managerID
        return new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Employee{id=" + employeeID + ", " + firstName + " " + lastName
                + ", dept=" + departmentID + ", salary=" + salary + "}";
    }
}