package dao;

import entity.LeaveRequest;
import exception.LeaveRequestNotFoundException;
import exception.InvalidLeaveRequestException;
import exception.DatabaseOperationException;
import java.util.List;

public interface ILeaveRequestService {
    LeaveRequest getLeaveRequestById(int leaveRequestId) throws LeaveRequestNotFoundException, DatabaseOperationException;
    List<LeaveRequest> getAllLeaveRequests() throws DatabaseOperationException;
    void addLeaveRequest(LeaveRequest leaveRequestData) throws InvalidLeaveRequestException, DatabaseOperationException;
    void updateLeaveRequest(LeaveRequest leaveRequestData) throws LeaveRequestNotFoundException, DatabaseOperationException;
    void deleteLeaveRequest(int leaveRequestId) throws LeaveRequestNotFoundException, DatabaseOperationException;

    // domain operations
    void approveLeave(int leaveRequestId) throws LeaveRequestNotFoundException, DatabaseOperationException;
    void rejectLeave(int leaveRequestId) throws LeaveRequestNotFoundException, DatabaseOperationException;
}