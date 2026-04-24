package com.gazapayflow.payroll.model;

public class PayrollResponse {
    private String payrollId;
    private String employeeId;
    private String fullName;
    private String month;
    private double baseSalary;
    private double exchangeRate;
    private double deductions;
    private double netAmount;
    private String currency;
    private String status;

    public PayrollResponse() {}

    public PayrollResponse(String payrollId, String employeeId, String fullName,
                           String month, double baseSalary, double exchangeRate,
                           double deductions, double netAmount, String currency, String status) {
        this.payrollId = payrollId;
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.month = month;
        this.baseSalary = baseSalary;
        this.exchangeRate = exchangeRate;
        this.deductions = deductions;
        this.netAmount = netAmount;
        this.currency = currency;
        this.status = status;
    }

    public String getPayrollId() { return payrollId; }
    public void setPayrollId(String payrollId) { this.payrollId = payrollId; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public double getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(double exchangeRate) { this.exchangeRate = exchangeRate; }

    public double getDeductions() { return deductions; }
    public void setDeductions(double deductions) { this.deductions = deductions; }

    public double getNetAmount() { return netAmount; }
    public void setNetAmount(double netAmount) { this.netAmount = netAmount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
