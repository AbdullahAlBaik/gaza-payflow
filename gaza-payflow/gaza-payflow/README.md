# Gaza PayFlow - Microservices Implementation
## Advanced Software Engineering - SDEV 4304
### Student: Abdullah Tharwat Al-Baik | ID: 120210411

---

## Project Overview
Gaza PayFlow is a salary and financial entitlements management system built using Spring Boot microservices architecture.

## Microservices

### 1. Employee Service (Port 8081)
Manages employee data and exposes employee information to other services.

**Endpoints:**
- `GET /employees` — Get all employees
- `GET /employees/{employeeId}` — Get employee by ID

**Example:**
```
GET http://localhost:8081/employees/E001
```

### 2. Payroll Service (Port 8082)
Calculates employee payroll by calling the Employee Service via REST.

**Endpoints:**
- `GET /payroll/calculate/{employeeId}/{month}` — Calculate payroll for an employee

**Example:**
```
GET http://localhost:8082/payroll/calculate/E001/2026-04
```

---

## Communication Style
- **REST over HTTP** (Request-Response) between Payroll Service and Employee Service
- Payroll Service calls Employee Service synchronously to fetch employee data before calculating salary

## Technologies Used
- Java 17
- Spring Boot 3.2.0
- REST over HTTP
- Maven

---

## How to Run

### Prerequisites
- Java 17 or higher
- Maven

### Steps
1. Start Employee Service first:
```bash
cd employee-service
mvn spring-boot:run
```

2. Start Payroll Service:
```bash
cd payroll-service
mvn spring-boot:run
```

3. Test:
```
GET http://localhost:8082/payroll/calculate/E001/2026-04
```

---

## Sample Response
```json
{
  "payrollId": "PR-2026-04-E001",
  "employeeId": "E001",
  "fullName": "Ahmad Al-Najjar",
  "month": "2026-04",
  "baseSalary": 1200.0,
  "exchangeRate": 3.65,
  "deductions": 60.0,
  "netAmount": 1140.0,
  "currency": "ILS",
  "status": "CALCULATED"
}
```
