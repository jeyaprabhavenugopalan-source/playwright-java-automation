package com.youtube.utils;

import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot Management Utility
 * Handles screenshot capture on failures and on-demand
 */
@Slf4j
public class ScreenshotManager {

    private static final String SCREENSHOT_DIR = "target/screenshots";
    private static final String TIMESTAMP_FORMAT = "yyyy-MM-dd_HH-mm-ss-SSS";

    static {
        // Create screenshots directory if it doesn't exist
        try {
            Path screenshotPath = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(screenshotPath);
            log.info("Screenshots directory ready: {}", screenshotPath.toAbsolutePath());
        } catch (IOException e) {
            log.error("Failed to create screenshots directory", e);
        }
    }

    /**
     * Take a screenshot with auto-generated filename
     */
    public static String takeScreenshot(Page page, String screenshotName) {
        try {
            String timestamp = new SimpleDateFormat(TIMESTAMP_FORMAT).format(new Date());
            String filename = String.format("%s_%s.png", screenshotName, timestamp);
            Path filePath = Paths.get(SCREENSHOT_DIR, filename);

            page.screenshot(new Page.ScreenshotOptions().setPath(filePath));
            log.info("Screenshot saved: {}", filePath.toAbsolutePath());
            return filePath.toString();
        } catch (Exception e) {
            log.error("Failed to take screenshot", e);
            return null;
        }
    }

    /**
     * Take a screenshot with custom path
     */
    public static String takeScreenshot(Page page, String screenshotName, String customPath) {
        try {
            Path filePath = Paths.get(customPath);
            Files.createDirectories(filePath.getParent());

            page.screenshot(new Page.ScreenshotOptions().setPath(filePath));
            log.info("Screenshot saved: {}", filePath.toAbsolutePath());
            return filePath.toString();
        } catch (Exception e) {
            log.error("Failed to take screenshot at custom path", e);
            return null;
        }
    }

    /**
     * Take a full-page screenshot
     */
    public static String takeFullPageScreenshot(Page page, String screenshotName) {
        try {
            String timestamp = new SimpleDateFormat(TIMESTAMP_FORMAT).format(new Date());
            String filename = String.format("%s_fullpage_%s.png", screenshotName, timestamp);
            Path filePath = Paths.get(SCREENSHOT_DIR, filename);

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(filePath)
                    .setFullPage(true));
            log.info("Full-page screenshot saved: {}", filePath.toAbsolutePath());
            return filePath.toString();
        } catch (Exception e) {
            log.error("Failed to take full-page screenshot", e);
            return null;
        }
    }

    /**
     * Get screenshot directory path
     */
    public static String getScreenshotDirectory() {
        return Paths.get(SCREENSHOT_DIR).toAbsolutePath().toString();
    }

    /**
     * Take screenshot on failure
     */
    public static void takeScreenshotOnFailure(Page page, String testName) {
        log.warn("Test failed: {}. Taking screenshot for debugging.", testName);
        takeScreenshot(page, testName + "_FAILURE");
    }
}
