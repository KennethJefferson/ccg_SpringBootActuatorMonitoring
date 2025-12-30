package com.example.actuatordemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Application Class for Spring Boot Actuator Demo
 *
 * This application demonstrates Spring Boot Actuator features including:
 * - Health endpoints for monitoring application health
 * - Metrics endpoints for performance monitoring
 * - Environment endpoints for configuration inspection
 * - Custom health indicators for business-specific health checks
 *
 * Spring Boot Actuator provides production-ready features to help you
 * monitor and manage your application when deployed to production.
 *
 * @author Spring Boot Actuator Demo
 * @version 0.0.1-SNAPSHOT
 */
@SpringBootApplication
public class ActuatorDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ActuatorDemoApplication.class, args);
        System.out.println("========================================");
        System.out.println("Spring Boot Actuator Demo Started!");
        System.out.println("========================================");
        System.out.println("Access actuator endpoints at:");
        System.out.println("  - Health: http://localhost:8080/actuator/health");
        System.out.println("  - Metrics: http://localhost:8080/actuator/metrics");
        System.out.println("  - Info: http://localhost:8080/actuator/info");
        System.out.println("  - Environment: http://localhost:8080/actuator/env");
        System.out.println("  - Beans: http://localhost:8080/actuator/beans");
        System.out.println("  - All Endpoints: http://localhost:8080/actuator");
        System.out.println("========================================");
    }
}
