package dao;

import entity.Timesheet;
import exception.InvalidTimesheetException;
import exception.DatabaseOperationException;
import java.util.List;

public interface ITimesheetService {
    Timesheet getTimesheetById(int timesheetId) throws DatabaseOperationException;
    List<Timesheet> getAllTimesheets() throws DatabaseOperationException;
    void addTimesheet(Timesheet timesheetData) throws InvalidTimesheetException, DatabaseOperationException;
    void updateTimesheet(Timesheet timesheetData) throws DatabaseOperationException;
    void deleteTimesheet(int timesheetId) throws DatabaseOperationException;
}