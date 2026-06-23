package com.youtube.config;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Browser;
import lombok.extern.slf4j.Slf4j;
import java.nio.file.Paths;

/**
 * Centralized configuration for Playwright browser and context launch options.
 * Provides default settings that can be customized via system properties.
 */
@Slf4j
public class BrowserConfig {

    // System property keys
    private static final String HEADLESS_PROPERTY = "headless";
    private static final String SLOW_MO_PROPERTY = "slowMo";
    private static final String TIMEOUT_PROPERTY = "timeout";
    private static final String VIEWPORT_WIDTH_PROPERTY = "viewportWidth";
    private static final String VIEWPORT_HEIGHT_PROPERTY = "viewportHeight";
    private static final String TRACE_PROPERTY = "trace";

    // Default values
    private static final boolean DEFAULT_HEADLESS = false;
    private static final int DEFAULT_SLOW_MO = 0;  // No slowdown
    private static final int DEFAULT_TIMEOUT = 30000;  // 30 seconds
    private static final int DEFAULT_VIEWPORT_WIDTH = 1280;
    private static final int DEFAULT_VIEWPORT_HEIGHT = 720;
    private static final boolean DEFAULT_TRACE = false;

    /**
     * Get browser launch options with configured settings
     * @return BrowserType.LaunchOptions configured with system properties or defaults
     */
    public static BrowserType.LaunchOptions getBrowserLaunchOptions() {
        boolean headless = Boolean.parseBoolean(System.getProperty(HEADLESS_PROPERTY, String.valueOf(DEFAULT_HEADLESS)));
        int slowMo = Integer.parseInt(System.getProperty(SLOW_MO_PROPERTY, String.valueOf(DEFAULT_SLOW_MO)));
        int timeout = Integer.parseInt(System.getProperty(TIMEOUT_PROPERTY, String.valueOf(DEFAULT_TIMEOUT)));

        log.info("Browser Configuration:");
        log.info("  - Headless: {}", headless);
        log.info("  - Slow Motion: {}ms", slowMo);
        log.info("  - Timeout: {}ms", timeout);

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(headless)
                .setTimeout(timeout);

        if (slowMo > 0) {
            launchOptions.setSlowMo(slowMo);
        }

        return launchOptions;
    }

    /**
     * Get browser context launch options with configured settings
     * @return Browser.NewContextOptions configured with system properties or defaults
     */
    public static Browser.NewContextOptions getContextOptions() {
        int viewportWidth = Integer.parseInt(System.getProperty(VIEWPORT_WIDTH_PROPERTY, String.valueOf(DEFAULT_VIEWPORT_WIDTH)));
        int viewportHeight = Integer.parseInt(System.getProperty(VIEWPORT_HEIGHT_PROPERTY, String.valueOf(DEFAULT_VIEWPORT_HEIGHT)));
        boolean trace = Boolean.parseBoolean(System.getProperty(TRACE_PROPERTY, String.valueOf(DEFAULT_TRACE)));

        log.info("Context Configuration:");
        log.info("  - Viewport: {}x{}", viewportWidth, viewportHeight);
        log.info("  - Trace: {}", trace);
        log.info("  - Locale: en-US");
        log.info("  - Timezone: UTC");

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(viewportWidth, viewportHeight)
                .setLocale("en-US")
                .setTimezoneId("UTC")
                .setIgnoreHTTPSErrors(true);

        if (trace) {
            contextOptions.setRecordVideoDir(Paths.get("target/videos"));
        }

        return contextOptions;
    }

    /**
     * Print all available configuration properties
     */
    public static void printAvailableProperties() {
        log.info("=== Available Configuration Properties ===");
        log.info("  -Dheadless=<true|false> (default: {})", DEFAULT_HEADLESS);
        log.info("  -DslowMo=<milliseconds> (default: {})", DEFAULT_SLOW_MO);
        log.info("  -Dtimeout=<milliseconds> (default: {})", DEFAULT_TIMEOUT);
        log.info("  -DviewportWidth=<pixels> (default: {})", DEFAULT_VIEWPORT_WIDTH);
        log.info("  -DviewportHeight=<pixels> (default: {})", DEFAULT_VIEWPORT_HEIGHT);
        log.info("  -Dtrace=<true|false> (default: {})", DEFAULT_TRACE);
        log.info("==========================================");
    }
}
