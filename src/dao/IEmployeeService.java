package dao;

import entity.Employee;
import exception.EmployeeNotFoundException;
import exception.DatabaseOperationException;
import java.util.List;

public interface IEmployeeService {
    Employee getEmployeeById(int employeeId) throws EmployeeNotFoundException, DatabaseOperationException;
    List<Employee> getAllEmployees() throws DatabaseOperationException;
    void addEmployee(Employee employeeData) throws DatabaseOperationException;
    void updateEmployee(Employee employeeData) throws EmployeeNotFoundException, DatabaseOperationException;
    void deleteEmployee(int employeeId) throws EmployeeNotFoundException, DatabaseOperationException;

    // domain operations from the class table
    List<Employee> getDirectReports(int managerId) throws DatabaseOperationException;
    void requestLeave(int employeeId, entity.LeaveRequest leaveRequest) throws EmployeeNotFoundException, DatabaseOperationException;
}