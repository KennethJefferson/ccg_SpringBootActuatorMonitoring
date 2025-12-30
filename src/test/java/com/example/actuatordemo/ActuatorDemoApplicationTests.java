package com.example.actuatordemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration Tests for Spring Boot Actuator Demo
 *
 * These tests verify that actuator endpoints are working correctly
 * and security is properly configured.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ActuatorDemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
        // Verify application context loads successfully
    }

    /**
     * Test health endpoint is accessible without authentication
     * As configured, basic health status should be public
     */
    @Test
    void healthEndpointIsAccessibleWithoutAuth() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").exists());
    }

    /**
     * Test info endpoint is accessible without authentication
     */
    @Test
    void infoEndpointIsAccessibleWithoutAuth() throws Exception {
        mockMvc.perform(get("/actuator/info"))
                .andExpect(status().isOk());
    }

    /**
     * Test metrics endpoint requires authentication
     */
    @Test
    void metricsEndpointRequiresAuth() throws Exception {
        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isUnauthorized());
    }

    /**
     * Test metrics endpoint accessible with ADMIN role
     */
    @Test
    @WithMockUser(roles = "ADMIN")
    void metricsEndpointAccessibleWithAdminRole() throws Exception {
        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isOk());
    }

    /**
     * Test beans endpoint requires authentication
     */
    @Test
    void beansEndpointRequiresAuth() throws Exception {
        mockMvc.perform(get("/actuator/beans"))
                .andExpect(status().isUnauthorized());
    }

    /**
     * Test beans endpoint accessible with ADMIN role
     */
    @Test
    @WithMockUser(roles = "ADMIN")
    void beansEndpointAccessibleWithAdminRole() throws Exception {
        mockMvc.perform(get("/actuator/beans"))
                .andExpect(status().isOk());
    }

    /**
     * Test environment endpoint requires authentication
     */
    @Test
    void envEndpointRequiresAuth() throws Exception {
        mockMvc.perform(get("/actuator/env"))
                .andExpect(status().isUnauthorized());
    }

    /**
     * Test environment endpoint accessible with ADMIN role
     */
    @Test
    @WithMockUser(roles = "ADMIN")
    void envEndpointAccessibleWithAdminRole() throws Exception {
        mockMvc.perform(get("/actuator/env"))
                .andExpect(status().isOk());
    }

    /**
     * Test application API endpoint is accessible
     */
    @Test
    void apiHelloEndpointIsAccessible() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").exists());
    }

    /**
     * Test custom health indicators are included in health response
     */
    @Test
    void healthShowsCustomIndicators() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.components.myCustomHealthIndicator").exists())
                .andExpect(jsonPath("$.components.databaseHealthIndicator").exists())
                .andExpect(jsonPath("$.components.externalServiceHealthIndicator").exists());
    }
}
