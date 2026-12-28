package dao;

import entity.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ReportGenerator {

    /**
     * Group employees by departmentID and count, sorted descending by headcount.
     * Streams: groupingBy gives Map<dept, List<Employee>>, counting() reduces to Long.
     */
    public Map<Integer, Long> getDepartmentsByHeadcount(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) return Collections.emptyMap();
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartmentID,
                        Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));   // preserve sort order
    }

    /**
     * Approved leave requests whose date range includes today.
     * Streams: filter with two conditions (start <= today AND end >= today).
     */
    public List<LeaveRequest> getEmployeesOnLeaveToday(List<LeaveRequest> requests) {
        if (requests == null || requests.isEmpty()) return Collections.emptyList();
        LocalDate today = LocalDate.now();
        return requests.stream()
                .filter(r -> "Approved".equalsIgnoreCase(r.getStatus()))
                .filter(r -> !r.getStartDate().isAfter(today)
                          && !r.getEndDate().isBefore(today))
                .collect(Collectors.toList());
    }

    /**
     * Average overtime per department. deptLookup maps employeeID → departmentID.
     * Streams: map each timesheet to its dept via lookup, then groupingBy + averagingDouble.
     */
    public Map<Integer, Double> getAverageOvertimeByDepartment(
            List<Timesheet> timesheets, Map<Integer, Integer> deptLookup) {
        if (timesheets == null || timesheets.isEmpty()) return Collections.emptyMap();
        return timesheets.stream()
                .filter(t -> t.getEmployee() != null
                          && deptLookup.containsKey(t.getEmployee().getEmployeeID()))
                .collect(Collectors.groupingBy(
                        t -> deptLookup.get(t.getEmployee().getEmployeeID()),
                        Collectors.averagingDouble(
                                t -> t.getOvertimeHours().doubleValue())));
    }

    /**
     * Top N employees by average review rating.
     * Streams: groupingBy employee → averagingInt rating, then sort desc, limit N.
     * Returns a List of employeeIDs (or pairs) — simplest is Map.Entry list.
     */
    public List<Map.Entry<Integer, Double>> getTopRatedEmployees(
            List<PerformanceReview> reviews, int topN) {
        if (reviews == null || reviews.isEmpty() || topN <= 0) return Collections.emptyList();
        return reviews.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getEmployee().getEmployeeID(),
                        Collectors.averagingInt(PerformanceReview::getRating)))
                .entrySet().stream()
                .sorted(Map.Entry.<Integer, Double>comparingByValue().reversed())
                .limit(topN)
                .collect(Collectors.toList());
    }

    /**
     * Pending leave requests for a manager's direct reports.
     * Streams: collect direct report IDs into a Set, then filter requests against it.
     */
    public List<LeaveRequest> getPendingLeaveApprovals(
            List<LeaveRequest> requests, Manager manager) {
        if (requests == null || requests.isEmpty() || manager == null)
            return Collections.emptyList();
        Set<Integer> reportIds = manager.getDirectReports().stream()
                .map(Employee::getEmployeeID)
                .collect(Collectors.toSet());
        return requests.stream()
                .filter(r -> "Pending".equalsIgnoreCase(r.getStatus()))
                .filter(r -> r.getEmployee() != null
                          && reportIds.contains(r.getEmployee().getEmployeeID()))
                .collect(Collectors.toList());
    }

    /**
     * Min / max / average salary per department.
     * Streams: summarizingDouble gives count, sum, min, max, average in one pass.
     */
    public Map<Integer, DoubleSummaryStatistics> getSalaryDistributionByDepartment(
            List<Employee> employees) {
        if (employees == null || employees.isEmpty()) return Collections.emptyMap();
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartmentID,
                        Collectors.summarizingDouble(e -> e.getSalary().doubleValue())));
    }
}