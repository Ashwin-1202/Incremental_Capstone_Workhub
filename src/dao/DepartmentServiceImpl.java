package dao;

import entity.Department;
import exception.DepartmentNotFoundException;
import exception.DatabaseOperationException;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentServiceImpl implements IDepartmentService {

    private static Connection connection;

    public DepartmentServiceImpl() {
        connection = DBConnection.getConnection();
    }

    @Override
    public Department getDepartmentById(int departmentId)
            throws DepartmentNotFoundException, DatabaseOperationException {
        String sql = "SELECT DepartmentID, DepartmentName, PlantID FROM Department WHERE DepartmentID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, departmentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next())
                    throw new DepartmentNotFoundException("No department with id " + departmentId);
                return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to load department " + departmentId, e);
        }
    }

    @Override
    public List<Department> getAllDepartments() throws DatabaseOperationException {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT DepartmentID, DepartmentName, PlantID FROM Department";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to load departments", e);
        }
    }

    @Override
    public void addDepartment(Department d) throws DatabaseOperationException {
        String sql = "INSERT INTO Department (DepartmentName, PlantID) VALUES (?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, d.getDepartmentName());
            ps.setInt(2, d.getPlantID());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to add department", e);
        }
    }

    @Override
    public void updateDepartment(Department d)
            throws DepartmentNotFoundException, DatabaseOperationException {
        String sql = "UPDATE Department SET DepartmentName=?, PlantID=? WHERE DepartmentID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, d.getDepartmentName());
            ps.setInt(2, d.getPlantID());
            ps.setInt(3, d.getDepartmentID());
            if (ps.executeUpdate() == 0)
                throw new DepartmentNotFoundException("No department with id " + d.getDepartmentID());
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to update department", e);
        }
    }

    @Override
    public void deleteDepartment(int departmentId)
            throws DepartmentNotFoundException, DatabaseOperationException {
        String sql = "DELETE FROM Department WHERE DepartmentID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, departmentId);
            if (ps.executeUpdate() == 0)
                throw new DepartmentNotFoundException("No department with id " + departmentId);
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to delete department", e);
        }
    }

    @Override
    public int getHeadcount(int departmentId) throws DatabaseOperationException {
        String sql = "SELECT COUNT(*) FROM Employee WHERE DepartmentID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, departmentId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to count headcount", e);
        }
    }

    private Department mapRow(ResultSet rs) throws SQLException {
        Department d = new Department();
        d.setDepartmentID(rs.getInt("DepartmentID"));
        d.setDepartmentName(rs.getString("DepartmentName"));
        d.setPlantID(rs.getInt("PlantID"));
        return d;
    }
}