package com.gazapayflow.payroll.controller;

import com.gazapayflow.payroll.model.Employee;
import com.gazapayflow.payroll.model.PayrollResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

@RestController
@RequestMapping("/payroll")
public class PayrollController {

    @Autowired
    private RestTemplate restTemplate;

    // URL of Employee Service
    private static final String EMPLOYEE_SERVICE_URL = "http://localhost:8081/employees/";
    private static final double EXCHANGE_RATE = 3.65;
    private static final double DEDUCTION_PERCENTAGE = 0.05;

    @GetMapping("/calculate/{employeeId}/{month}")
    public ResponseEntity<?> calculatePayroll(
            @PathVariable String employeeId,
            @PathVariable String month) {

        // Call Employee Service to get employee data
        Employee employee;
        try {
            employee = restTemplate.getForObject(
                    EMPLOYEE_SERVICE_URL + employeeId,
                    Employee.class
            );
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(503)
                    .body("Employee Service is unavailable. Please try again later.");
        }

        if (employee == null) {
            return ResponseEntity.notFound().build();
        }

        // Calculate payroll
        double baseSalary = employee.getBaseSalary();
        double deductions = baseSalary * DEDUCTION_PERCENTAGE;
        double netAmount = baseSalary - deductions;

        String payrollId = "PR-" + month + "-" + employeeId;

        PayrollResponse response = new PayrollResponse(
                payrollId,
                employee.getEmployeeId(),
                employee.getFullName(),
                month,
                baseSalary,
                EXCHANGE_RATE,
                deductions,
                netAmount,
                employee.getCurrency(),
                "CALCULATED"
        );

        return ResponseEntity.ok(response);
    }
}
