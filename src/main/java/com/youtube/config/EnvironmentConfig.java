package com.youtube.config;

import lombok.extern.slf4j.Slf4j;

/**
 * Environment Configuration Management
 * Centralizes URL and environment-specific settings
 */
@Slf4j
public class EnvironmentConfig {

    public enum Environment {
        DEV("https://www.youtube.com"),
        STAGING("https://www.youtube.com"),
        PROD("https://www.youtube.com");

        private final String baseUrl;

        Environment(String baseUrl) {
            this.baseUrl = baseUrl;
        }

        public String getBaseUrl() {
            return baseUrl;
        }
    }

    private static final String ENV_PROPERTY = "environment";
    private static final Environment DEFAULT_ENV = Environment.PROD;

    /**
     * Get the current environment
     */
    public static Environment getEnvironment() {
        String env = System.getProperty(ENV_PROPERTY, DEFAULT_ENV.name());
        try {
            Environment environment = Environment.valueOf(env.toUpperCase());
            log.info("Environment: {}", environment);
            return environment;
        } catch (IllegalArgumentException e) {
            log.warn("Invalid environment: {}, using default: {}", env, DEFAULT_ENV);
            return DEFAULT_ENV;
        }
    }

    /**
     * Get the base URL for current environment
     */
    public static String getBaseUrl() {
        return getEnvironment().getBaseUrl();
    }

    /**
     * Check if running in debug mode
     */
    public static boolean isDebugMode() {
        return Boolean.parseBoolean(System.getProperty("debug", "false"));
    }
}
