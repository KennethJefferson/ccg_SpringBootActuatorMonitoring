# Claude AI Instructions for Spring Boot Actuator Demo

## Project Overview

This is a Spring Boot 3.2.0 application demonstrating Spring Boot Actuator features for production monitoring. The project is based on a Java Spring Boot course covering actuator endpoints, custom health indicators, and security configuration.

## Key Files

### Main Application
- `src/main/java/com/example/actuatordemo/ActuatorDemoApplication.java` - Entry point

### Configuration
- `src/main/java/com/example/actuatordemo/config/SecurityConfig.java` - Security rules
- `src/main/java/com/example/actuatordemo/config/ActuatorInfoContributor.java` - Dynamic info
- `src/main/resources/application.properties` - Main configuration
- `src/main/resources/application-nosecurity.properties` - Development profile

### Health Indicators
- `src/main/java/com/example/actuatordemo/health/MyCustomHealthIndicator.java` - Basic custom health
- `src/main/java/com/example/actuatordemo/health/DatabaseHealthIndicator.java` - DB health simulation
- `src/main/java/com/example/actuatordemo/health/ExternalServiceHealthIndicator.java` - External service health

### Controller
- `src/main/java/com/example/actuatordemo/controller/SampleController.java` - Sample REST API with custom metrics

## Build & Run Commands

```bash
# Build
mvn clean install

# Run with security
mvn spring-boot:run

# Run without security (development)
mvn spring-boot:run -Dspring-boot.run.profiles=nosecurity

# Run tests
mvn test
```

## Authentication

Default credentials:
- Admin: `admin` / `admin123` (ADMIN role)
- User: `user` / `user123` (USER role)

## Important Endpoints

| Endpoint | Auth Required | Description |
|----------|---------------|-------------|
| `/actuator/health` | No | Application health |
| `/actuator/info` | No | Application info |
| `/actuator/metrics` | Yes (ADMIN) | Metrics data |
| `/actuator/env` | Yes (ADMIN) | Environment properties |
| `/actuator/beans` | Yes (ADMIN) | Spring beans list |
| `/api/hello` | No | Sample API endpoint |

## When Modifying This Project

### Adding a New Health Indicator

1. Create class in `com.example.actuatordemo.health` package
2. Implement `HealthIndicator` interface
3. Add `@Component` annotation
4. Implement `health()` method returning `Health` object

Example pattern:
```java
@Component
public class NewHealthIndicator implements HealthIndicator {
    @Override
    public Health health() {
        if (isHealthy()) {
            return Health.up()
                .withDetail("key", "value")
                .build();
        }
        return Health.down()
            .withDetail("error", "description")
            .build();
    }
}
```

### Adding Custom Metrics

Use `MeterRegistry` injection in controllers/services:
```java
Counter.builder("metric.name")
    .description("Metric description")
    .register(meterRegistry);
```

### Changing Endpoint Configuration

Modify `application.properties`:
```properties
# Endpoint exposure
management.endpoints.web.exposure.include=health,info,metrics

# Health details visibility
management.endpoint.health.show-details=always|never|when-authorized

# Context path
management.endpoints.web.base-path=/actuator
```

## Course Reference

This project implements concepts from:
- Lecture 51: Introduction to Spring Boot Actuator
- Lecture 52: Customize End Point Spring Boot Actuator
- Lecture 53: Example of Spring Boot Actuator
- Lecture 54: Health Indicator Spring Boot Actuator
- Lectures 55-56: Health Indicator Examples

## Dependencies

- Java 17+
- Spring Boot 3.2.0
- Spring Boot Starter Web
- Spring Boot Starter Actuator
- Spring Boot Starter Security
- Micrometer Prometheus Registry
