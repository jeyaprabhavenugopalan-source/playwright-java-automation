package com.youtube.listeners;

import com.microsoft.playwright.Page;
import com.youtube.utils.ScreenshotManager;
import lombok.extern.slf4j.Slf4j;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Test Execution Listener
 * Handles test lifecycle events (start, success, failure, skip)
 */
@Slf4j
public class TestExecutionListener implements ITestListener {

    private static final String PAGE_ATTRIBUTE = "page";

    @Override
    public void onStart(ITestContext context) {
        log.info("========== Test Suite Started ==========");
        log.info("Suite: {}", context.getName());
        log.info("Total Tests: {}", context.getAllTestMethods().length);
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("========== Test Suite Finished ==========");
        log.info("Passed: {}", context.getPassedTests().size());
        log.info("Failed: {}", context.getFailedTests().size());
        log.info("Skipped: {}", context.getSkippedTests().size());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info(">>> Test Started: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✓ Test Passed: {}", result.getMethod().getMethodName());
        logTestDuration(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("✗ Test Failed: {}", result.getMethod().getMethodName());
        log.error("Failure Reason: {}", result.getThrowable().getMessage());
        logTestDuration(result);

        // Take screenshot on failure if page is available
        Page page = (Page) result.getTestContext().getAttribute(PAGE_ATTRIBUTE);
        if (page != null && !page.isClosed()) {
            ScreenshotManager.takeScreenshotOnFailure(page, result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("⊘ Test Skipped: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.warn("⚠ Test Failed Within Success Percentage: {}", result.getMethod().getMethodName());
    }

    /**
     * Log test execution duration
     */
    private void logTestDuration(ITestResult result) {
        long duration = result.getEndMillis() - result.getStartMillis();
        log.info("Test Duration: {}ms", duration);
    }
}
