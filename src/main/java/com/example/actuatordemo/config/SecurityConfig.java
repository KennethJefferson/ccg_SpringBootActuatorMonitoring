package com.example.actuatordemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

/**
 * Security Configuration for Spring Boot Actuator
 *
 * This configuration class demonstrates how to secure actuator endpoints.
 * As mentioned in the course:
 * - Some endpoints are sensitive by default
 * - Sensitive endpoints require authentication to show full details
 * - Non-authenticated users see limited information (e.g., just "status" for health)
 *
 * Key concepts:
 * - Health endpoint: shows simple status when unauthenticated, full details when authenticated
 * - Metrics endpoint: sensitive by default, requires authentication
 * - Info endpoint: not sensitive, can be viewed without authentication
 *
 * You can customize security by:
 * - Setting management.security.enabled=false (disable all security)
 * - Using endpoints.{name}.sensitive=true/false
 * - Implementing custom security rules (as shown here)
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configure HTTP security for actuator endpoints
     *
     * This setup allows:
     * - Public access to health and info endpoints
     * - Authenticated access to all other actuator endpoints
     * - Basic authentication for simplicity
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authz -> authz
                        // Allow public access to health endpoint (shows limited info)
                        .requestMatchers("/actuator/health/**").permitAll()
                        // Allow public access to info endpoint
                        .requestMatchers("/actuator/info").permitAll()
                        // Allow public access to prometheus metrics (for scraping)
                        .requestMatchers("/actuator/prometheus").permitAll()
                        // Require authentication for all other actuator endpoints
                        .requestMatchers("/actuator/**").hasRole("ADMIN")
                        // Allow all other requests (application endpoints)
                        .anyRequest().permitAll()
                )
                .httpBasic(withDefaults())
                .csrf(csrf -> csrf.disable()); // Disable CSRF for actuator endpoints

        return http.build();
    }

    /**
     * Configure in-memory users for demonstration
     *
     * In production, you would use a database-backed UserDetailsService
     * or integrate with LDAP, OAuth2, etc.
     */
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN", "USER")
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode("user123"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

    /**
     * Password encoder for secure password storage
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
