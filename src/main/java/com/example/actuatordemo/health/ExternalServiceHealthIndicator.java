package com.example.actuatordemo.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * External Service Health Indicator
 *
 * This custom health indicator demonstrates monitoring the health
 * of external service dependencies (APIs, microservices, etc.)
 *
 * In production applications, this would:
 * - Make actual HTTP calls to external services
 * - Check response times and status codes
 * - Implement circuit breaker patterns
 * - Monitor service availability
 */
@Component
public class ExternalServiceHealthIndicator implements HealthIndicator {

    private static final int RESPONSE_TIME_THRESHOLD_MS = 500;

    @Override
    public Health health() {
        // Simulate checking external service
        ExternalServiceStatus status = checkExternalService();

        if (!status.isAvailable()) {
            return Health.down()
                    .withDetail("externalService", "Payment Gateway")
                    .withDetail("status", "Unavailable")
                    .withDetail("message", status.getMessage())
                    .withDetail("lastChecked", System.currentTimeMillis())
                    .build();
        }

        if (status.getResponseTimeMs() > RESPONSE_TIME_THRESHOLD_MS) {
            return Health.up()
                    .withDetail("externalService", "Payment Gateway")
                    .withDetail("status", "Degraded Performance")
                    .withDetail("responseTimeMs", status.getResponseTimeMs())
                    .withDetail("threshold", RESPONSE_TIME_THRESHOLD_MS)
                    .withDetail("warning", "Response time exceeds threshold")
                    .build();
        }

        return Health.up()
                .withDetail("externalService", "Payment Gateway")
                .withDetail("status", "Available")
                .withDetail("responseTimeMs", status.getResponseTimeMs())
                .withDetail("message", "External service is responding normally")
                .build();
    }

    /**
     * Simulates checking an external service
     * In a real application, this would make HTTP calls
     */
    private ExternalServiceStatus checkExternalService() {
        Random random = new Random();
        int responseTime = random.nextInt(400) + 50; // 50-450ms
        boolean available = random.nextInt(10) > 0; // 90% availability

        return new ExternalServiceStatus(
                available,
                responseTime,
                available ? "Service responding" : "Service timeout"
        );
    }

    /**
     * Inner class to hold external service status information
     */
    private static class ExternalServiceStatus {
        private final boolean available;
        private final int responseTimeMs;
        private final String message;

        public ExternalServiceStatus(boolean available, int responseTimeMs, String message) {
            this.available = available;
            this.responseTimeMs = responseTimeMs;
            this.message = message;
        }

        public boolean isAvailable() {
            return available;
        }

        public int getResponseTimeMs() {
            return responseTimeMs;
        }

        public String getMessage() {
            return message;
        }
    }
}
