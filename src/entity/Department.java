package entity;

import java.util.ArrayList;
import java.util.List;

public class Department {

    private int departmentID;
    private String departmentName;
    private int plantID;
    private List<Employee> employees = new ArrayList<>();   // composition

    public Department() { }

    public Department(int departmentID, String departmentName, int plantID) {
        this.departmentID = departmentID;
        setDepartmentName(departmentName);
        this.plantID = plantID;
    }

    public int getDepartmentID() { return departmentID; }
    public void setDepartmentID(int departmentID) { this.departmentID = departmentID; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.isBlank())
            throw new IllegalArgumentException("Department name cannot be empty");
        this.departmentName = departmentName;
    }

    public int getPlantID() { return plantID; }
    public void setPlantID(int plantID) { this.plantID = plantID; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public void addEmployee(Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Employee cannot be null");
        if (!employees.contains(employee)) employees.add(employee);
    }

    public int headcount() { return employees.size(); }

    @Override
    public String toString() {
        return "Department{id=" + departmentID + ", name='" + departmentName
                + "', plant=" + plantID + ", headcount=" + headcount() + "}";
    }
}