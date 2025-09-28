package com.epj.controller;

import com.epj.model.Employee;
import com.epj.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Practical 7: Controller Layer (REST API).
 * Handles HTTP requests mapped to /api/employees.
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 1. CREATE (POST: /api/employees)
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee savedEmployee = employeeService.save(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    // 2. RETRIEVE ALL (GET: /api/employees)
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    // 3. RETRIEVE BY ID (GET: /api/employees/{id})
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 4. UPDATE (PUT: /api/employees/{id})
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        return employeeService.findById(id)
                .map(employee -> {
                    employee.setName(employeeDetails.getName());
                    employee.setSalary(employeeDetails.getSalary());
                    return new ResponseEntity<>(employeeService.save(employee), HttpStatus.OK);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 5. DELETE (DELETE: /api/employees/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        if (employeeService.findById(id).isPresent()) {
            employeeService.deleteById(id);
            return ResponseEntity.noContent().build(); // HTTP 204 No Content
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
