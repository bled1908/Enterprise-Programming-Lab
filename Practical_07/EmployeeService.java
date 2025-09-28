package com.epj.service;

import com.epj.model.Employee;
import com.epj.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Practical 7: Service Layer.
 * Contains the business logic for managing Employee entities.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE / UPDATE
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    // RETRIEVE (All)
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    // RETRIEVE (By ID)
    public Optional<Employee> findById(Long id) {
        return employeeRepository.findById(id);
    }

    // DELETE
    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }
}
