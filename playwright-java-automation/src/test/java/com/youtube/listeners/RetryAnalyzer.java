package com.youtube.listeners;

import lombok.extern.slf4j.Slf4j;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retry Analyzer for Flaky Tests
 * Automatically retries failed tests based on configuration
 */
@Slf4j
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final String RETRY_COUNT_PROPERTY = "retryCount";
    private static final int DEFAULT_RETRY_COUNT = 1;  // Retry once by default
    private static final int MAX_RETRY_COUNT = 3;      // Max 3 retries

    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        int maxRetries = getMaxRetries();

        if (retryCount < maxRetries) {
            retryCount++;
            log.warn("Retrying test: {} (Attempt {}/{})",
                    result.getMethod().getMethodName(),
                    retryCount,
                    maxRetries);
            return true;
        }

        return false;
    }

    /**
     * Get max retry count from system property
     */
    private int getMaxRetries() {
        try {
            int retries = Integer.parseInt(System.getProperty(RETRY_COUNT_PROPERTY, String.valueOf(DEFAULT_RETRY_COUNT)));
            return Math.min(retries, MAX_RETRY_COUNT);  // Cap at MAX_RETRY_COUNT
        } catch (NumberFormatException e) {
            log.warn("Invalid retry count property, using default: {}", DEFAULT_RETRY_COUNT);
            return DEFAULT_RETRY_COUNT;
        }
    }
}
