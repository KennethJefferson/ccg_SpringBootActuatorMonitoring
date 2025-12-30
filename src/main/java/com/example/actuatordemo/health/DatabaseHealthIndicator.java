package com.example.actuatordemo.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * Database Health Indicator
 *
 * This custom health indicator simulates checking the health of a database connection.
 * In a real application, you would inject a DataSource or JdbcTemplate
 * and perform actual database connectivity checks.
 *
 * Example use cases:
 * - Check if database connection pool is healthy
 * - Verify database is accepting queries
 * - Monitor connection count thresholds
 */
@Component
public class DatabaseHealthIndicator implements HealthIndicator {

    // Simulated connection pool settings
    private static final int MAX_CONNECTIONS = 100;
    private static final int WARNING_THRESHOLD = 80;

    @Override
    public Health health() {
        // Simulate current active connections
        int activeConnections = simulateActiveConnections();

        if (activeConnections >= MAX_CONNECTIONS) {
            return Health.down()
                    .withDetail("database", "Connection pool exhausted")
                    .withDetail("activeConnections", activeConnections)
                    .withDetail("maxConnections", MAX_CONNECTIONS)
                    .build();
        }

        if (activeConnections >= WARNING_THRESHOLD) {
            return Health.up()
                    .withDetail("database", "Connection pool high usage")
                    .withDetail("activeConnections", activeConnections)
                    .withDetail("maxConnections", MAX_CONNECTIONS)
                    .withDetail("warning", "Connection count approaching limit")
                    .build();
        }

        return Health.up()
                .withDetail("database", "Healthy")
                .withDetail("activeConnections", activeConnections)
                .withDetail("maxConnections", MAX_CONNECTIONS)
                .withDetail("status", "Connection pool is healthy")
                .build();
    }

    /**
     * Simulates getting the number of active database connections
     * In a real application, this would query the actual connection pool
     */
    private int simulateActiveConnections() {
        // Returns a random number between 10 and 70 for demonstration
        return new Random().nextInt(60) + 10;
    }
}
