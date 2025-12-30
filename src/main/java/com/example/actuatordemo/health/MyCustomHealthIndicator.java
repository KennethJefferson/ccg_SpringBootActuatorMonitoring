package com.example.actuatordemo.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * Custom Health Indicator for Application Health Monitoring
 *
 * This class demonstrates how to create a custom health indicator by implementing
 * the HealthIndicator interface. Health indicators are used by Spring Boot Actuator
 * to report the health status of various components of your application.
 *
 * The health information is collected from all beans implementing HealthIndicator
 * interface configured in your application context.
 *
 * Key concepts from the course:
 * - Health endpoint is sensitive by nature
 * - If authenticated: shows full message details
 * - If not authenticated: shows simple status only
 * - Custom health indicators allow business-specific health checks
 *
 * Built-in health indicators include:
 * - DiskSpaceHealthIndicator
 * - DataSourceHealthIndicator
 * - MongoHealthIndicator
 * - RabbitHealthIndicator
 * - SolrHealthIndicator
 */
@Component
public class MyCustomHealthIndicator implements HealthIndicator {

    /**
     * Main health check method - called by Spring Boot Actuator
     *
     * This method determines the health status of a specific component
     * of your application. You can implement any business logic here
     * to determine if the component is healthy.
     *
     * @return Health object containing status and details
     */
    @Override
    public Health health() {
        // Simulate a health check - in real applications, this could be:
        // - Database connection check
        // - External service availability check
        // - Memory/resource threshold check
        // - Business rule validation

        int errorCode = checkHealth(0); // Pass 0 for healthy, non-zero for unhealthy

        if (errorCode != 0) {
            // Application health is DOWN
            return Health.down()
                    .withDetail("errorCode", errorCode)
                    .withDetail("message", "Custom health check failed")
                    .withDetail("timestamp", System.currentTimeMillis())
                    .build();
        }

        // Application health is UP
        return Health.up()
                .withDetail("message", "Custom health check passed")
                .withDetail("timestamp", System.currentTimeMillis())
                .build();
    }

    /**
     * Simulated health check method
     *
     * In a real application, this method would contain actual business logic
     * such as checking database connections, external API availability,
     * or resource utilization thresholds.
     *
     * @param value Simulated input value (0 = healthy, non-zero = unhealthy)
     * @return Error code (0 = no error, non-zero = error)
     */
    private int checkHealth(int value) {
        if (value == 0) {
            return 0; // No error - healthy
        }
        return 1; // Error - unhealthy
    }
}
