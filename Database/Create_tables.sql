USE WorkHubDB;
CREATE TABLE Plant (
    PlantID INT AUTO_INCREMENT PRIMARY KEY,
    PlantName VARCHAR(100),
    City VARCHAR(50)
);
CREATE TABLE Department (
    DepartmentID INT AUTO_INCREMENT PRIMARY KEY,
    DepartmentName VARCHAR(100),
    PlantID INT
);
CREATE TABLE Employee (
    EmployeeID INT AUTO_INCREMENT PRIMARY KEY,
    FirstName VARCHAR(50),
    LastName VARCHAR(50),
    Email VARCHAR(100) UNIQUE,
    DepartmentID INT,
    ManagerID INT,
    HireDate DATE,
    Salary DECIMAL(12,2),
    CHECK (Salary >= 0)
);
CREATE TABLE LeaveRequest (
    LeaveID INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID INT,
    LeaveType VARCHAR(30),
    StartDate DATE,
    EndDate DATE,
    Status VARCHAR(20) DEFAULT 'Pending',

    FOREIGN KEY (EmployeeID)
    REFERENCES Employee(EmployeeID)
);
CREATE TABLE Timesheet (
    TimesheetID INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID INT,
    WorkDate DATE,
    HoursWorked DECIMAL(4,2),
    OvertimeHours DECIMAL(4,2) DEFAULT 0,

    CHECK (HoursWorked >= 0),

    FOREIGN KEY (EmployeeID)
    REFERENCES Employee(EmployeeID)
);
CREATE TABLE PerformanceReview (
    ReviewID INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID INT,
    ReviewerID INT,
    ReviewDate DATE,
    Rating INT,
    Comments VARCHAR(500),

    CHECK (Rating BETWEEN 1 AND 5),

    FOREIGN KEY (EmployeeID)
    REFERENCES Employee(EmployeeID)
);

