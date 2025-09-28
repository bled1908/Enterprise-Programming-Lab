package com.epj.runner;

import com.epj.data.Employee;
import com.epj.data.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Practical 6: Component to execute and demonstrate Spring Data JPA CRUD operations.
 * Implements CommandLineRunner to run logic immediately after the application starts.
 */
@Component
public class Practical_6_SpringCRUD implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";

    private void printVerificationDetails() {
        System.out.println("\n" + "*".repeat(65));
        System.out.println("*************** Verification Details ***************");
        System.out.println("Student: " + STUDENT_NAME);
        System.out.println("Enrollment: " + ENROLLMENT_NO);
        System.out.println("Division: " + DIVISION);
        System.out.println("*************** Practical 6 - Spring CRUD ***************");
        System.out.println("*".repeat(65));
    }

    @Override
    public void run(String... args) throws Exception {
        printVerificationDetails();

        long employeeId = 101L;

        System.out.println("\n--- 1. CREATE Operation ---");
        Employee newEmp = new Employee(employeeId, STUDENT_NAME, 90000.0);
        System.out.println("Saving new Employee: " + newEmp.getName() + "...");
        employeeRepository.save(newEmp);
        System.out.println("Employee saved successfully: " + newEmp);

        System.out.println("\n--- 2. RETRIEVE Operation ---");
        retrieveEmployee(employeeId);

        System.out.println("\n--- 3. UPDATE Operation ---");
        Employee empToUpdate = employeeRepository.findById(employeeId).orElse(null);
        if (empToUpdate != null) {
            System.out.println("Employee ID " + employeeId + " found. Updating salary to 100000.0...");
            empToUpdate.setSalary(100000.0);
            employeeRepository.save(empToUpdate); 
            System.out.println("Employee updated successfully: " + empToUpdate);
        }

        System.out.println("\n--- 4. RETRIEVE (Verification) ---");
        retrieveEmployee(employeeId);

        System.out.println("\n--- 5. DELETE Operation ---");
        System.out.println("Deleting Employee ID " + employeeId + "...");
        employeeRepository.deleteById(employeeId);
        System.out.println("Employee deleted successfully. Checking database...");
        
        System.out.println("Employee with ID " + employeeId + " still exists? " + employeeRepository.existsById(employeeId));
        
    }

    private void retrieveEmployee(Long id) {
        Optional<Employee> empOpt = employeeRepository.findById(id);
        if (empOpt.isPresent()) {
            System.out.println("Employee Found: " + empOpt.get());
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
}
