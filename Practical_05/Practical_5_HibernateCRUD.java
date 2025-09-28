package com.epj.main;

import com.epj.model.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.io.Serializable;

/**
 * Practical 5: Main class to demonstrate Hibernate CRUD operations.
 * NOTE: Requires Hibernate and MySQL dependencies configured via Maven/Build Path.
 */
public class Practical_5_HibernateCRUD {

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";
    
    private static void printVerificationDetails() {
        System.out.println("\n" + "*".repeat(65));
        System.out.println("*************** Verification Details ***************");
        System.out.println("Student: " + STUDENT_NAME);
        System.out.println("Enrollment: " + ENROLLMENT_NO);
        System.out.println("Division: " + DIVISION);
        System.out.println("*************** Practical 5 - Hibernate CRUD ***************");
        System.out.println("*".repeat(65));
    }

    public static void main(String[] args) {
        printVerificationDetails();
        
        SessionFactory sessionFactory = null;
        try {
            Configuration configuration = new Configuration().configure();
            System.out.println("Hibernate Configuration successfully loaded.");
            
            sessionFactory = configuration.buildSessionFactory();
            System.out.println("Session factory created.");

            Serializable savedId = createEmployee(sessionFactory);
            if (savedId != null) {
                retrieveEmployee(sessionFactory, (int) savedId);
                updateEmployee(sessionFactory, (int) savedId);
                retrieveEmployee(sessionFactory, (int) savedId); // Verify update
                deleteEmployee(sessionFactory, (int) savedId);
            }

        } catch (Exception e) {
            System.err.println("A serious error occurred during Hibernate operation: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (sessionFactory != null) {
                sessionFactory.close();
                System.out.println("Hibernate session closed. Program finished.");
            }
        }
    }

    private static Serializable createEmployee(SessionFactory sessionFactory) {
        System.out.println("\n--- 1. CREATE Operation (SAVE) ---");
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        Serializable savedId = null;
        try {
            tx = session.beginTransaction();
            Employee emp = new Employee(STUDENT_NAME, 65000.0);
            System.out.println("Saving Employee object (Name: " + emp.getName() + ")...");
            savedId = session.save(emp); 
            tx.commit();
            System.out.println("Employee created successfully: " + emp.getName());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error saving employee: " + e.getMessage());
        } finally {
            session.close();
        }
        return savedId;
    }

    private static void retrieveEmployee(SessionFactory sessionFactory, int id) {
        System.out.println("\n--- 2. RETRIEVE Operation (GET) ---");
        Session session = sessionFactory.openSession();
        try {
            System.out.println("Retrieving Employee with ID: " + id + "...");
            Employee emp = session.get(Employee.class, id);
            if (emp != null) {
                System.out.println("Employee Found: " + emp);
            } else {
                System.out.println("Employee with ID " + id + " not found.");
            }
        } catch (Exception e) {
            System.err.println("Error retrieving employee: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    private static void updateEmployee(SessionFactory sessionFactory, int id) {
        System.out.println("\n--- 3. UPDATE Operation ---");
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Employee emp = session.get(Employee.class, id);
            if (emp != null) {
                System.out.println("Updating Employee ID " + id + "...");
                emp.setSalary(75000.0); 
                System.out.println("New Salary: " + emp.getSalary());
                session.update(emp);
                tx.commit();
                System.out.println("Employee updated successfully.");
            } else {
                System.out.println("Cannot update: Employee with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error updating employee: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    private static void deleteEmployee(SessionFactory sessionFactory, int id) {
        System.out.println("\n--- 4. DELETE Operation ---");
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Employee emp = session.get(Employee.class, id);
            if (emp != null) {
                System.out.println("Deleting Employee ID " + id + "...");
                session.delete(emp);
                tx.commit();
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Cannot delete: Employee with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error deleting employee: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}
