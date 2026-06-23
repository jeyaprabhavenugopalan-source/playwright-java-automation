package com.youtube.config;

import lombok.extern.slf4j.Slf4j;

/**
 * Master Configuration Manager
 * Centralizes and initializes all configuration aspects
 */
@Slf4j
public class ConfigManager {

    /**
     * Initialize all configurations
     * Call this at the beginning of test execution
     */
    public static void initializeAllConfigs() {
        log.info("╔════════════════════════════════════════════════════════════════╗");
        log.info("║           PLAYWRIGHT AUTOMATION TEST SUITE STARTING             ║");
        log.info("╚════════════════════════════════════════════════════════════════╝");

        log.info("");
        log.info("Initializing configurations...");

        // Initialize Environment Config
        log.info("1. Environment Configuration");
        log.info("   Environment: {}", EnvironmentConfig.getEnvironment());
        log.info("   Base URL: {}", EnvironmentConfig.getBaseUrl());
        log.info("   Debug Mode: {}", EnvironmentConfig.isDebugMode());

        // Initialize Browser Config
        log.info("");
        log.info("2. Browser Configuration");
        BrowserConfig.printAvailableProperties();

        // Initialize Wait Config
        log.info("");
        log.info("3. Wait Configuration");
        WaitConfig.printWaitConfigurations();

        log.info("");
        log.info("╔════════════════════════════════════════════════════════════════╗");
        log.info("║                    CONFIGURATION COMPLETE                      ║");
        log.info("╚════════════════════════════════════════════════════════════════╝");
        log.info("");
    }

    /**
     * Print all system properties for debugging
     */
    public static void printSystemProperties() {
        log.debug("=== System Properties ===");
        System.getProperties().forEach((key, value) ->
            log.debug("{}: {}", key, value)
        );
    }

    /**
     * Print summary of all configurations
     */
    public static void printConfigurationSummary() {
        log.info("╔════════════════════════════════════════════════════════════════╗");
        log.info("║              CONFIGURATION SUMMARY                             ║");
        log.info("╠════════════════════════════════════════════════════════════════╣");
        log.info("║ ENVIRONMENT                                                    ║");
        log.info("║   - Environment: {}", String.format("%-45s║", EnvironmentConfig.getEnvironment()));
        log.info("║   - Base URL: {}", String.format("%-45s║", EnvironmentConfig.getBaseUrl()));
        log.info("║                                                                ║");
        log.info("║ BROWSER                                                        ║");
        log.info("║   - Headless: {}", String.format("%-45s║", BrowserConfig.getBrowserLaunchOptions()));
        log.info("║                                                                ║");
        log.info("║ WAITS                                                          ║");
        log.info("║   - Explicit Wait: {}", String.format("%-40s║", WaitConfig.getExplicitWait() + "ms"));
        log.info("║   - Page Load Wait: {}", String.format("%-40s║", WaitConfig.getPageLoadWait() + "ms"));
        log.info("║                                                                ║");
        log.info("║ UTILITIES                                                      ║");
        log.info("║   - Screenshot Directory: {}", String.format("%-33s║", "target/screenshots"));
        log.info("╚════════════════════════════════════════════════════════════════╝");
    }
}
