package com.gazapayflow.employee.model;

public class Employee {
    private String employeeId;
    private String fullName;
    private String nationalId;
    private String bankAccount;
    private double baseSalary;
    private String currency;

    public Employee() {}

    public Employee(String employeeId, String fullName, String nationalId,
                    String bankAccount, double baseSalary, String currency) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.nationalId = nationalId;
        this.bankAccount = bankAccount;
        this.baseSalary = baseSalary;
        this.currency = currency;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getNationalId() { return nationalId; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }

    public String getBankAccount() { return bankAccount; }
    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
