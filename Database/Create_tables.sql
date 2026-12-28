USE WorkHubDB;

CREATE TABLE Plant (
    PlantID INT AUTO_INCREMENT PRIMARY KEY,
    PlantName VARCHAR(100) NOT NULL,
    City VARCHAR(50) NOT NULL
);

CREATE TABLE Department (
    DepartmentID INT AUTO_INCREMENT PRIMARY KEY,
    DepartmentName VARCHAR(100) NOT NULL,
    PlantID INT NOT NULL,
    CONSTRAINT fk_dept_plant FOREIGN KEY (PlantID) REFERENCES Plant(PlantID)
);

CREATE TABLE Employee (
    EmployeeID INT AUTO_INCREMENT PRIMARY KEY,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50) NOT NULL,
    Email VARCHAR(100) UNIQUE NOT NULL,
    DepartmentID INT NOT NULL,
    ManagerID INT NULL,
    HireDate DATE NOT NULL,
    Salary DECIMAL(12,2) NOT NULL,
    CONSTRAINT chk_salary CHECK (Salary >= 0),
    CONSTRAINT fk_emp_dept FOREIGN KEY (DepartmentID) REFERENCES Department(DepartmentID),
    CONSTRAINT fk_emp_manager FOREIGN KEY (ManagerID) REFERENCES Employee(EmployeeID)
);

CREATE TABLE LeaveRequest (
    LeaveID INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID INT NOT NULL,
    LeaveType VARCHAR(30) NOT NULL,
    StartDate DATE NOT NULL,
    EndDate DATE NOT NULL,
    Status VARCHAR(20) DEFAULT 'Pending',
    CONSTRAINT fk_leave_emp FOREIGN KEY (EmployeeID) REFERENCES Employee(EmployeeID)
);

CREATE TABLE Timesheet (
    TimesheetID INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID INT NOT NULL,
    WorkDate DATE NOT NULL,
    HoursWorked DECIMAL(4,2) NOT NULL DEFAULT 0,
    OvertimeHours DECIMAL(4,2) DEFAULT 0,
    CONSTRAINT chk_hours CHECK (HoursWorked >= 0),
    CONSTRAINT fk_ts_emp FOREIGN KEY (EmployeeID) REFERENCES Employee(EmployeeID)
);

CREATE TABLE PerformanceReview (
    ReviewID INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID INT NOT NULL,
    ReviewerID INT NOT NULL,
    ReviewDate DATE NOT NULL,
    Rating INT NOT NULL,
    Comments VARCHAR(500),
    CONSTRAINT chk_rating CHECK (Rating BETWEEN 1 AND 5),
    CONSTRAINT fk_rev_emp FOREIGN KEY (EmployeeID) REFERENCES Employee(EmployeeID)
);