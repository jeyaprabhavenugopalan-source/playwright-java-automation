package com.youtube.config;

import lombok.extern.slf4j.Slf4j;

/**
 * Wait Configuration Management
 * Centralizes all wait strategies and timeout configurations
 */
@Slf4j
public class WaitConfig {

    // Default wait times (in milliseconds)
    private static final int DEFAULT_EXPLICIT_WAIT = 10000;      // 10 seconds
    private static final int DEFAULT_IMPLICIT_WAIT = 5000;       // 5 seconds
    private static final int DEFAULT_PAGE_LOAD_WAIT = 30000;     // 30 seconds
    private static final int DEFAULT_SMALL_WAIT = 1000;          // 1 second
    private static final int DEFAULT_NAVIGATION_WAIT = 15000;    // 15 seconds
    private static final int DEFAULT_POLLING_INTERVAL = 500;     // 500ms

    // System property keys
    private static final String EXPLICIT_WAIT_PROPERTY = "explicitWait";
    private static final String IMPLICIT_WAIT_PROPERTY = "implicitWait";
    private static final String PAGE_LOAD_PROPERTY = "pageLoadWait";
    private static final String POLLING_PROPERTY = "pollingInterval";

    /**
     * Get explicit wait timeout (for waiting for elements)
     */
    public static int getExplicitWait() {
        int wait = Integer.parseInt(System.getProperty(EXPLICIT_WAIT_PROPERTY, String.valueOf(DEFAULT_EXPLICIT_WAIT)));
        log.debug("Explicit Wait: {}ms", wait);
        return wait;
    }

    /**
     * Get implicit wait timeout
     */
    public static int getImplicitWait() {
        int wait = Integer.parseInt(System.getProperty(IMPLICIT_WAIT_PROPERTY, String.valueOf(DEFAULT_IMPLICIT_WAIT)));
        log.debug("Implicit Wait: {}ms", wait);
        return wait;
    }

    /**
     * Get page load wait timeout
     */
    public static int getPageLoadWait() {
        int wait = Integer.parseInt(System.getProperty(PAGE_LOAD_PROPERTY, String.valueOf(DEFAULT_PAGE_LOAD_WAIT)));
        log.debug("Page Load Wait: {}ms", wait);
        return wait;
    }

    /**
     * Get small wait for minor delays (progress indicators, etc.)
     */
    public static int getSmallWait() {
        log.debug("Small Wait: {}ms", DEFAULT_SMALL_WAIT);
        return DEFAULT_SMALL_WAIT;
    }

    /**
     * Get navigation wait for page navigations
     */
    public static int getNavigationWait() {
        log.debug("Navigation Wait: {}ms", DEFAULT_NAVIGATION_WAIT);
        return DEFAULT_NAVIGATION_WAIT;
    }

    /**
     * Get polling interval for wait loops
     */
    public static int getPollingInterval() {
        int interval = Integer.parseInt(System.getProperty(POLLING_PROPERTY, String.valueOf(DEFAULT_POLLING_INTERVAL)));
        log.debug("Polling Interval: {}ms", interval);
        return interval;
    }

    /**
     * Print all wait configurations
     */
    public static void printWaitConfigurations() {
        log.info("=== Wait Configurations ===");
        log.info("  Explicit Wait: {}ms", getExplicitWait());
        log.info("  Implicit Wait: {}ms", getImplicitWait());
        log.info("  Page Load Wait: {}ms", getPageLoadWait());
        log.info("  Navigation Wait: {}ms", getNavigationWait());
        log.info("  Small Wait: {}ms", getSmallWait());
        log.info("  Polling Interval: {}ms", getPollingInterval());
        log.info("==========================");
    }
}
