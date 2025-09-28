package com.epj.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Practical 6: The main entry point for the Spring Boot application.
 * This class triggers auto-configuration and component scanning.
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.epj.app", "com.epj.data", "com.epj.runner"})
@EnableJpaRepositories(basePackages = "com.epj.data")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
