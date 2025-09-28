package com.epj.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Practical 7: Main Spring Boot Application Entry Point.
 * Sets up the application context and prints mandatory verification details.
 */
@SpringBootApplication
public class Practical_7_Application {

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";

    public static void main(String[] args) {
        SpringApplication.run(Practical_7_Application.class, args);
    }

    @Bean
    public CommandLineRunner runner() {
        return args -> {
            System.out.println("\n" + "#".repeat(70));
            System.out.println("*************** PRACTICAL 7 - SPRING BOOT WEB APP STARTED ***************");
            System.out.println("Student: " + STUDENT_NAME + " | Enrollment: " + ENROLLMENT_NO + " | Division: " + DIVISION);
            System.out.println("Access REST API at: http://localhost:8080/api/employees");
            System.out.println("#".repeat(70));
        };
    }
}
