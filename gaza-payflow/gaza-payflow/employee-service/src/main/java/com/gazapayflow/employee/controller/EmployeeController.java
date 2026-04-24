package com.gazapayflow.employee.controller;

import com.gazapayflow.employee.model.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    // Simulated in-memory database
    private static final Map<String, Employee> employees = new HashMap<>();

    static {
        employees.put("E001", new Employee("E001", "Ahmad Al-Najjar", "123456789",
                "PS00 PALS 0000 1234 5678 9012", 1200.00, "ILS"));
        employees.put("E002", new Employee("E002", "Sara Al-Masri", "987654321",
                "PS00 PALS 0000 9876 5432 1098", 1500.00, "ILS"));
        employees.put("E003", new Employee("E003", "Mahmoud Abu Karsh", "456789123",
                "PS00 PALS 0000 4567 8912 3456", 1100.00, "ILS"));
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> getEmployee(@PathVariable String employeeId) {
        Employee employee = employees.get(employeeId);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employee);
    }

    @GetMapping
    public ResponseEntity<?> getAllEmployees() {
        return ResponseEntity.ok(employees.values());
    }
}
