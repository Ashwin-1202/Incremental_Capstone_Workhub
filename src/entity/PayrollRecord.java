package entity;

import java.math.BigDecimal;

public class PayrollRecord {

    private int payrollID;
    private Employee employee;
    private BigDecimal grossPay;
    private BigDecimal deductions;
    private BigDecimal netPay;

    public PayrollRecord() { }

    public PayrollRecord(int payrollID, Employee employee,
                         BigDecimal grossPay, BigDecimal deductions) {
        this.payrollID = payrollID;
        this.employee = employee;
        setGrossPay(grossPay);
        setDeductions(deductions);
        calculateNetPay();
    }

    public int getPayrollID() { return payrollID; }
    public void setPayrollID(int payrollID) { this.payrollID = payrollID; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public BigDecimal getGrossPay() { return grossPay; }
    public void setGrossPay(BigDecimal grossPay) { this.grossPay = grossPay; }

    public BigDecimal getDeductions() { return deductions; }
    public void setDeductions(BigDecimal deductions) { this.deductions = deductions; }

    public BigDecimal getNetPay() { return netPay; }

    public void calculateNetPay() {
        if (grossPay == null || deductions == null) {
            netPay = BigDecimal.ZERO;
            return;
        }
        this.netPay = grossPay.subtract(deductions);
        if (netPay.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Net pay cannot be negative");
    }

    @Override
    public String toString() {
        return "PayrollRecord{id=" + payrollID + ", emp="
                + (employee != null ? employee.getEmployeeID() : "?")
                + ", net=" + netPay + "}";
    }
}