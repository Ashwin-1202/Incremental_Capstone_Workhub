package dao;

import entity.Employee;
import entity.LeaveRequest;
import exception.*;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements IEmployeeService {

    private static Connection connection;

    public EmployeeServiceImpl() {
        connection = DBConnection.getConnection();
    }

    @Override
    public Employee getEmployeeById(int employeeId)
            throws EmployeeNotFoundException, DatabaseOperationException {
        String sql = "SELECT EmployeeID, FirstName, LastName, Email, DepartmentID, " +
                     "ManagerID, HireDate, Salary FROM Employee WHERE EmployeeID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next())
                    throw new EmployeeNotFoundException("No employee with id " + employeeId);
                return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to load employee " + employeeId, e);
        }
    }

    @Override
    public List<Employee> getAllEmployees() throws DatabaseOperationException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT EmployeeID, FirstName, LastName, Email, DepartmentID, " +
                     "ManagerID, HireDate, Salary FROM Employee";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to load employees", e);
        }
    }

    @Override
    public void addEmployee(Employee e) throws DatabaseOperationException {
        String sql = "INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, " +
                     "ManagerID, HireDate, Salary) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, e.getFirstName());
            ps.setString(2, e.getLastName());
            ps.setString(3, e.getEmail());
            ps.setInt(4, e.getDepartmentID());
            if (e.getManagerID() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, e.getManagerID());
            ps.setDate(6, Date.valueOf(e.getHireDate()));
            ps.setBigDecimal(7, e.getSalary());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseOperationException("Failed to add employee", ex);
        }
    }

    @Override
    public void updateEmployee(Employee e)
            throws EmployeeNotFoundException, DatabaseOperationException {
        String sql = "UPDATE Employee SET FirstName=?, LastName=?, Email=?, DepartmentID=?, " +
                     "ManagerID=?, HireDate=?, Salary=? WHERE EmployeeID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, e.getFirstName());
            ps.setString(2, e.getLastName());
            ps.setString(3, e.getEmail());
            ps.setInt(4, e.getDepartmentID());
            if (e.getManagerID() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, e.getManagerID());
            ps.setDate(6, Date.valueOf(e.getHireDate()));
            ps.setBigDecimal(7, e.getSalary());
            ps.setInt(8, e.getEmployeeID());
            int rows = ps.executeUpdate();
            if (rows == 0)
                throw new EmployeeNotFoundException("No employee with id " + e.getEmployeeID());
        } catch (SQLException ex) {
            throw new DatabaseOperationException("Failed to update employee", ex);
        }
    }

    @Override
    public void deleteEmployee(int employeeId)
            throws EmployeeNotFoundException, DatabaseOperationException {
        String sql = "DELETE FROM Employee WHERE EmployeeID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            int rows = ps.executeUpdate();
            if (rows == 0)
                throw new EmployeeNotFoundException("No employee with id " + employeeId);
        } catch (SQLException ex) {
            throw new DatabaseOperationException("Failed to delete employee", ex);
        }
    }

    @Override
    public List<Employee> getDirectReports(int managerId) throws DatabaseOperationException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT EmployeeID, FirstName, LastName, Email, DepartmentID, " +
                     "ManagerID, HireDate, Salary FROM Employee WHERE ManagerID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, managerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException ex) {
            throw new DatabaseOperationException("Failed to load direct reports", ex);
        }
    }

    @Override
    public void requestLeave(int employeeId, LeaveRequest lr)
            throws EmployeeNotFoundException, DatabaseOperationException {
        if (lr.getStartDate() == null || lr.getEndDate() == null)
            throw new IllegalArgumentException("Leave start and end dates are required");
        if (lr.getEndDate().isBefore(lr.getStartDate()))
            throw new IllegalArgumentException("End date cannot be before start date");

        getEmployeeById(employeeId);   // ensures employee exists

        String sql = "INSERT INTO LeaveRequest (EmployeeID, LeaveType, StartDate, EndDate, Status) " +
                     "VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            ps.setString(2, lr.getLeaveType());
            ps.setDate(3, Date.valueOf(lr.getStartDate()));
            ps.setDate(4, Date.valueOf(lr.getEndDate()));
            ps.setString(5, "Pending");
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseOperationException("Failed to create leave request", ex);
        }
    }

    // ---- ResultSet → Employee ----
    private Employee mapRow(ResultSet rs) throws SQLException {
        Employee e = new Employee();                       // no-arg ctor + setters
        e.setEmployeeID(rs.getInt("EmployeeID"));
        e.setFirstName(rs.getString("FirstName"));
        e.setLastName(rs.getString("LastName"));
        e.setEmail(rs.getString("Email"));
        e.setDepartmentID(rs.getInt("DepartmentID"));
        int mgr = rs.getInt("ManagerID");
        e.setManagerID(rs.wasNull() ? null : mgr);         // NULL → null, not 0
        e.setHireDate(rs.getDate("HireDate").toLocalDate());
        e.setSalary(rs.getBigDecimal("Salary"));
        return e;
    }
}