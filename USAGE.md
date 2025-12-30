# Usage Guide - Spring Boot Actuator Monitoring Demo

This guide provides detailed examples for using all actuator endpoints and features.

## Starting the Application

### Option 1: With Security (Recommended)

```bash
mvn spring-boot:run
```

Access protected endpoints with credentials:
- Username: `admin`
- Password: `admin123`

### Option 2: Without Security (Development Only)

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=nosecurity
```

All endpoints accessible without authentication.

## Actuator Endpoints

### 1. Health Endpoint

**Basic Health Check:**
```bash
curl http://localhost:8080/actuator/health
```

**Response:**
```json
{
  "status": "UP",
  "components": {
    "diskSpace": {
      "status": "UP",
      "details": {
        "total": 499963174912,
        "free": 234567890123,
        "threshold": 10485760
      }
    },
    "myCustomHealthIndicator": {
      "status": "UP",
      "details": {
        "message": "Custom health check passed",
        "timestamp": 1701234567890
      }
    },
    "databaseHealthIndicator": {
      "status": "UP",
      "details": {
        "database": "Healthy",
        "activeConnections": 25,
        "maxConnections": 100
      }
    },
    "externalServiceHealthIndicator": {
      "status": "UP",
      "details": {
        "externalService": "Payment Gateway",
        "status": "Available",
        "responseTimeMs": 150
      }
    }
  }
}
```

**Health for specific component:**
```bash
curl http://localhost:8080/actuator/health/databaseHealthIndicator
```

### 2. Info Endpoint

**Get Application Info:**
```bash
curl http://localhost:8080/actuator/info
```

**Response:**
```json
{
  "app": {
    "name": "Spring Boot Actuator Demo",
    "description": "This is an actuator example",
    "version": "0.0.1-SNAPSHOT",
    "author": "Spring Boot Actuator Course"
  },
  "runtime": {
    "javaVersion": "17.0.1",
    "javaVendor": "Oracle Corporation",
    "osName": "Windows 10",
    "osVersion": "10.0"
  },
  "memory": {
    "freeMemory": "120.45 MB",
    "totalMemory": "256.00 MB",
    "maxMemory": "4.00 GB"
  }
}
```

### 3. Metrics Endpoint

**List All Metrics:**
```bash
curl -u admin:admin123 http://localhost:8080/actuator/metrics
```

**Response:**
```json
{
  "names": [
    "jvm.memory.used",
    "jvm.memory.max",
    "jvm.gc.pause",
    "system.cpu.usage",
    "process.uptime",
    "http.server.requests",
    "api.calls.total"
  ]
}
```

**Get Specific Metric:**
```bash
# JVM Memory Used
curl -u admin:admin123 http://localhost:8080/actuator/metrics/jvm.memory.used

# HTTP Request Statistics
curl -u admin:admin123 http://localhost:8080/actuator/metrics/http.server.requests

# Custom API Calls Counter
curl -u admin:admin123 http://localhost:8080/actuator/metrics/api.calls.total

# CPU Usage
curl -u admin:admin123 http://localhost:8080/actuator/metrics/system.cpu.usage
```

**Example Response (jvm.memory.used):**
```json
{
  "name": "jvm.memory.used",
  "description": "The amount of used memory",
  "baseUnit": "bytes",
  "measurements": [
    {
      "statistic": "VALUE",
      "value": 134217728
    }
  ],
  "availableTags": [
    {
      "tag": "area",
      "values": ["heap", "nonheap"]
    }
  ]
}
```

### 4. Environment Endpoint

**Get All Environment Properties:**
```bash
curl -u admin:admin123 http://localhost:8080/actuator/env
```

**Get Specific Property:**
```bash
curl -u admin:admin123 http://localhost:8080/actuator/env/server.port
```

**Response:**
```json
{
  "property": {
    "source": "Config resource 'application.properties'",
    "value": "8080"
  }
}
```

### 5. Beans Endpoint

**List All Spring Beans:**
```bash
curl -u admin:admin123 http://localhost:8080/actuator/beans
```

**Response (partial):**
```json
{
  "contexts": {
    "application": {
      "beans": {
        "myCustomHealthIndicator": {
          "aliases": [],
          "scope": "singleton",
          "type": "com.example.actuatordemo.health.MyCustomHealthIndicator",
          "resource": "file [.../MyCustomHealthIndicator.class]"
        }
      }
    }
  }
}
```

### 6. Mappings Endpoint

**List All Request Mappings:**
```bash
curl -u admin:admin123 http://localhost:8080/actuator/mappings
```

This shows all REST endpoints including your custom API and actuator endpoints.

### 7. Config Props Endpoint

**View Configuration Properties:**
```bash
curl -u admin:admin123 http://localhost:8080/actuator/configprops
```

### 8. Prometheus Metrics

**Get Prometheus-format Metrics:**
```bash
curl http://localhost:8080/actuator/prometheus
```

Response format suitable for Prometheus scraping:
```
# HELP jvm_memory_used_bytes The amount of used memory
# TYPE jvm_memory_used_bytes gauge
jvm_memory_used_bytes{area="heap",id="G1 Eden Space",} 2.5165824E7
jvm_memory_used_bytes{area="heap",id="G1 Old Gen",} 1.048576E7
```

## Application API Endpoints

### Hello Endpoint
```bash
curl http://localhost:8080/api/hello
```

**Response:**
```json
{
  "message": "Hello from Spring Boot Actuator Demo!",
  "requestNumber": 1,
  "timestamp": 1701234567890
}
```

### Personalized Hello
```bash
curl http://localhost:8080/api/hello/John
```

### Application Status
```bash
curl http://localhost:8080/api/status
```

### Echo Endpoint
```bash
curl -X POST http://localhost:8080/api/echo \
  -H "Content-Type: application/json" \
  -d '{"name": "test", "value": 123}'
```

## Common Configuration Scenarios

### Scenario 1: Change Context Path

Add to `application.properties`:
```properties
management.endpoints.web.base-path=/manage
```

Now access: `http://localhost:8080/manage/health`

### Scenario 2: Separate Management Port

Add to `application.properties`:
```properties
management.server.port=9090
```

Access actuator at: `http://localhost:9090/actuator/health`
Access application at: `http://localhost:8080/api/hello`

### Scenario 3: Customize Health Endpoint ID

Add to `application.properties`:
```properties
management.endpoint.health.id=healthcheck
```

Access at: `http://localhost:8080/actuator/healthcheck`

### Scenario 4: Disable Specific Endpoints

```properties
management.endpoint.beans.enabled=false
management.endpoint.env.enabled=false
```

### Scenario 5: Limit Exposed Endpoints

```properties
# Only expose health, info, and metrics
management.endpoints.web.exposure.include=health,info,metrics
```

## Troubleshooting

### Issue: 401 Unauthorized
**Cause:** Endpoint requires authentication
**Solution:** Add credentials: `curl -u admin:admin123 ...`

### Issue: 404 Not Found
**Cause:** Endpoint not exposed or disabled
**Solution:** Check `management.endpoints.web.exposure.include` property

### Issue: Empty Health Details
**Cause:** Not authenticated, showing limited info
**Solution:** Either authenticate or set `management.endpoint.health.show-details=always`

### Issue: Application Won't Start
**Cause:** Missing web dependency
**Solution:** Ensure `spring-boot-starter-web` is in pom.xml

## Best Practices

1. **Production Security**: Always secure actuator endpoints in production
2. **Selective Exposure**: Only expose endpoints you need
3. **Separate Port**: Consider running actuator on a different port
4. **Custom Health Checks**: Implement health indicators for critical dependencies
5. **Metrics Monitoring**: Export metrics to monitoring systems (Prometheus, Grafana)
