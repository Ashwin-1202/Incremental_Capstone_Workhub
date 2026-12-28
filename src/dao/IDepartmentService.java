package dao;

import entity.Department;
import exception.DepartmentNotFoundException;
import exception.DatabaseOperationException;
import java.util.List;

public interface IDepartmentService {
    Department getDepartmentById(int departmentId) throws DepartmentNotFoundException, DatabaseOperationException;
    List<Department> getAllDepartments() throws DatabaseOperationException;
    void addDepartment(Department departmentData) throws DatabaseOperationException;
    void updateDepartment(Department departmentData) throws DepartmentNotFoundException, DatabaseOperationException;
    void deleteDepartment(int departmentId) throws DepartmentNotFoundException, DatabaseOperationException;
    int getHeadcount(int departmentId) throws DatabaseOperationException;
}