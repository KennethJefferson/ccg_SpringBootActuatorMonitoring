# Spring Boot Actuator Monitoring Demo

A comprehensive Spring Boot application demonstrating Spring Boot Actuator endpoints for application monitoring, including health checks, metrics, environment inspection, beans listing, and custom health indicators.

## Overview

Spring Boot Actuator provides production-ready features to help you monitor and manage your application. This project demonstrates:

- **Health Endpoints**: Monitor application health with built-in and custom health indicators
- **Metrics Endpoints**: View JVM, system, and custom application metrics
- **Environment Endpoints**: Inspect configuration properties and environment variables
- **Beans Endpoints**: List all Spring beans in the application context
- **Info Endpoints**: Display arbitrary application information
- **Security**: Securing actuator endpoints with Spring Security

## Features

### Built-in Actuator Endpoints

| Endpoint | Description | Default Access |
|----------|-------------|----------------|
| `/actuator` | Discovery page with all available endpoints | Public |
| `/actuator/health` | Shows application health information | Public (limited) |
| `/actuator/info` | Displays arbitrary application info | Public |
| `/actuator/metrics` | Shows metrics information | Authenticated |
| `/actuator/env` | Exposes environment properties | Authenticated |
| `/actuator/beans` | Displays all Spring beans | Authenticated |
| `/actuator/mappings` | Shows all @RequestMapping paths | Authenticated |
| `/actuator/configprops` | Shows configuration properties | Authenticated |
| `/actuator/prometheus` | Prometheus-format metrics | Public |

### Custom Health Indicators

This project includes three custom health indicators:

1. **MyCustomHealthIndicator**: Demonstrates basic custom health checking logic
2. **DatabaseHealthIndicator**: Simulates database connection pool monitoring
3. **ExternalServiceHealthIndicator**: Monitors external service availability

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code with Java extensions)

## Quick Start

### 1. Clone and Navigate

```bash
cd Project_SpringBootActuatorMonitoring
```

### 2. Build the Application

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run with no security profile:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=nosecurity
```

### 4. Access Endpoints

- Application: http://localhost:8080
- Actuator Root: http://localhost:8080/actuator
- Health: http://localhost:8080/actuator/health
- Info: http://localhost:8080/actuator/info

## Authentication

Default credentials (configured in `application.properties`):

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| user | user123 | USER |

### Using with curl

```bash
# Public endpoints (no auth required)
curl http://localhost:8080/actuator/health
curl http://localhost:8080/actuator/info

# Protected endpoints (requires ADMIN role)
curl -u admin:admin123 http://localhost:8080/actuator/metrics
curl -u admin:admin123 http://localhost:8080/actuator/env
curl -u admin:admin123 http://localhost:8080/actuator/beans
```

## Project Structure

```
Project_SpringBootActuatorMonitoring/
├── pom.xml
├── README.md
├── USAGE.md
├── CHANGELOG.md
├── src/
│   ├── main/
│   │   ├── java/com/example/actuatordemo/
│   │   │   ├── ActuatorDemoApplication.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── ActuatorInfoContributor.java
│   │   │   ├── controller/
│   │   │   │   └── SampleController.java
│   │   │   └── health/
│   │   │       ├── MyCustomHealthIndicator.java
│   │   │       ├── DatabaseHealthIndicator.java
│   │   │       └── ExternalServiceHealthIndicator.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-nosecurity.properties
│   └── test/
│       └── java/com/example/actuatordemo/
│           └── ActuatorDemoApplicationTests.java
```

## Configuration

### Key Properties

```properties
# Expose all actuator endpoints
management.endpoints.web.exposure.include=*

# Show full health details
management.endpoint.health.show-details=always

# Application info
info.app.name=Spring Boot Actuator Demo
info.app.version=0.0.1-SNAPSHOT
```

### Customizing Endpoints

As shown in the course, you can customize endpoints using:

```properties
# Change endpoint ID (e.g., /actuator/healthcheck instead of /actuator/health)
management.endpoint.health.id=healthcheck

# Enable/disable endpoints
management.endpoint.health.enabled=true
management.endpoint.shutdown.enabled=false

# Change context path for all actuator endpoints
management.endpoints.web.base-path=/manage

# Run actuator on different port
management.server.port=9090
```

## API Endpoints

The application includes sample REST endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/hello` | Returns greeting message |
| GET | `/api/hello/{name}` | Returns personalized greeting |
| GET | `/api/status` | Returns application status |
| POST | `/api/echo` | Echoes request body |

## Custom Metrics

The `SampleController` demonstrates custom metrics:

```java
// Custom counter for API calls
Counter.builder("api.calls.total")
    .description("Total number of API calls")
    .tags("controller", "sample")
    .register(meterRegistry);
```

View at: http://localhost:8080/actuator/metrics/api.calls.total

## Course Concepts Demonstrated

This project implements concepts from the Spring Boot Actuator course:

1. **Starter Dependencies**: Using `spring-boot-starter-actuator`
2. **Default Endpoints**: Accessing built-in endpoints without code
3. **Endpoint Security**: Sensitive vs. non-sensitive endpoints
4. **Custom Health Indicators**: Implementing `HealthIndicator` interface
5. **Application Info**: Configuring `/info` endpoint
6. **Metrics Collection**: JVM, system, and custom metrics
7. **Configuration Properties**: Customizing endpoint behavior

## Testing

Run tests with:

```bash
mvn test
```

## License

This project is for educational purposes, based on the Java Spring Boot course.
