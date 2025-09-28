package com.epj.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Practical 6: Employee Repository Interface.
 * Extends JpaRepository to inherit all standard CRUD methods automatically.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Custom query methods can be added here if needed, but standard CRUD is inherited.
}
