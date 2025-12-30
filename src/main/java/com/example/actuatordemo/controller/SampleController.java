package com.example.actuatordemo.controller;

import io.micrometer.core.annotation.Timed;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Sample REST Controller
 *
 * This controller demonstrates how actuator integrates with your
 * application endpoints. The /actuator/mappings endpoint will show
 * all these request mappings automatically.
 *
 * Additionally, this controller shows how to create custom metrics
 * that will appear in the /actuator/metrics endpoint.
 */
@RestController
@RequestMapping("/api")
public class SampleController {

    private final Counter apiCallCounter;
    private final AtomicLong requestCount = new AtomicLong(0);

    /**
     * Constructor injection of MeterRegistry for custom metrics
     *
     * The MeterRegistry is provided by Micrometer (part of Actuator)
     * and allows you to create custom counters, gauges, timers, etc.
     */
    public SampleController(MeterRegistry meterRegistry) {
        // Create a custom counter for API calls
        this.apiCallCounter = Counter.builder("api.calls.total")
                .description("Total number of API calls")
                .tags("controller", "sample")
                .register(meterRegistry);
    }

    /**
     * Simple greeting endpoint
     *
     * This endpoint will be visible in /actuator/mappings
     */
    @GetMapping("/hello")
    @Timed(value = "api.hello.time", description = "Time taken to return hello")
    public ResponseEntity<Map<String, Object>> hello() {
        apiCallCounter.increment();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello from Spring Boot Actuator Demo!");
        response.put("requestNumber", requestCount.incrementAndGet());
        response.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.ok(response);
    }

    /**
     * Greeting with name parameter
     */
    @GetMapping("/hello/{name}")
    @Timed(value = "api.hello.name.time", description = "Time taken for personalized hello")
    public ResponseEntity<Map<String, Object>> helloName(@PathVariable String name) {
        apiCallCounter.increment();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello, " + name + "!");
        response.put("requestNumber", requestCount.incrementAndGet());
        response.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.ok(response);
    }

    /**
     * Status endpoint to check application is running
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> status() {
        apiCallCounter.increment();

        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Spring Boot Actuator Demo");
        response.put("version", "0.0.1-SNAPSHOT");
        response.put("totalRequests", requestCount.get());

        return ResponseEntity.ok(response);
    }

    /**
     * Echo endpoint for testing
     */
    @PostMapping("/echo")
    public ResponseEntity<Map<String, Object>> echo(@RequestBody Map<String, Object> body) {
        apiCallCounter.increment();

        Map<String, Object> response = new HashMap<>();
        response.put("echo", body);
        response.put("requestNumber", requestCount.incrementAndGet());

        return ResponseEntity.ok(response);
    }
}
