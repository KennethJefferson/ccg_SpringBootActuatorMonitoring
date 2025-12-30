package com.example.actuatordemo.config;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Custom Info Contributor for Actuator /info endpoint
 *
 * As explained in the course, the /info endpoint shows arbitrary
 * application information. You can contribute dynamic information
 * through InfoContributor beans in addition to static properties.
 *
 * Static info can be configured in application.properties:
 * - info.app.name=Application Name
 * - info.app.version=1.0.0
 * - info.app.description=App description
 *
 * This class demonstrates contributing dynamic information
 * that can be computed at runtime.
 */
@Component
public class ActuatorInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        // Add runtime information
        Map<String, Object> runtimeInfo = new HashMap<>();
        runtimeInfo.put("javaVersion", System.getProperty("java.version"));
        runtimeInfo.put("javaVendor", System.getProperty("java.vendor"));
        runtimeInfo.put("osName", System.getProperty("os.name"));
        runtimeInfo.put("osVersion", System.getProperty("os.version"));
        runtimeInfo.put("osArch", System.getProperty("os.arch"));

        builder.withDetail("runtime", runtimeInfo);

        // Add memory information
        Runtime runtime = Runtime.getRuntime();
        Map<String, Object> memoryInfo = new HashMap<>();
        memoryInfo.put("freeMemory", formatBytes(runtime.freeMemory()));
        memoryInfo.put("totalMemory", formatBytes(runtime.totalMemory()));
        memoryInfo.put("maxMemory", formatBytes(runtime.maxMemory()));
        memoryInfo.put("availableProcessors", runtime.availableProcessors());

        builder.withDetail("memory", memoryInfo);

        // Add build timestamp
        builder.withDetail("buildTimestamp", System.currentTimeMillis());
    }

    /**
     * Helper method to format bytes into human-readable format
     */
    private String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }
}
