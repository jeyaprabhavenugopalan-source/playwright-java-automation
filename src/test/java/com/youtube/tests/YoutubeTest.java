package com.youtube.tests;

import com.microsoft.playwright.*;
import com.youtube.assertions.CustomAssertions;
import com.youtube.config.BrowserConfig;
import com.youtube.config.ConfigManager;
import com.youtube.config.EnvironmentConfig;
import com.youtube.listeners.RetryAnalyzer;
import com.youtube.pages.YoutubePage;
import com.youtube.utils.ScreenshotManager;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Slf4j
public class YoutubeTest {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private YoutubePage youtubePage;
    private static boolean configInitialized = false;

    @BeforeClass
    public void beforeClass(ITestContext context) {
        // Initialize all configurations once per test class
        if (!configInitialized) {
            ConfigManager.initializeAllConfigs();
            configInitialized = true;
        }
    }

    @BeforeMethod
    public void setUp(ITestContext testContext) {
        log.info("========== Test Setup Started ==========");

        playwright = Playwright.create();

        // Launch browser with centralized configuration
        browser = playwright.chromium().launch(BrowserConfig.getBrowserLaunchOptions());

        // Create context with centralized configuration
        context = browser.newContext(BrowserConfig.getContextOptions());

        page = context.newPage();
        youtubePage = new YoutubePage(page);

        // Store page reference in test context for listeners
        testContext.setAttribute("page", page);

        log.info("========== Test Setup Complete ==========");
    }

    @AfterMethod
    public void tearDown() {
        log.info("Tearing down test environment");
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
        log.info("Test environment teardown complete");
    }

    @Test(description = "Navigate to YouTube and click Home button",
            retryAnalyzer = RetryAnalyzer.class)
    public void testNavigateToYoutubeAndClickHome() {
        log.info("Starting test: Navigate to YouTube and click Home button");

        try {
            // Navigate to YouTube
            youtubePage.navigateToYoutube();
            log.info("Navigated to YouTube");

            // Wait for page to load
            youtubePage.waitForPageLoad();
            log.info("YouTube page loaded");

            // Verify home is loaded using custom assertion
            CustomAssertions.assertPageLoaded(page, "youtube.com");

            // Click the Home button
            youtubePage.clickHomeButton();
            log.info("Clicked Home button");

            // Wait a moment
            youtubePage.waitForTimeout(2000);

            // Verify we're still on YouTube using custom assertion
            Assert.assertTrue(youtubePage.isHomeLoaded(), "YouTube home page should still be loaded");
            log.info("Test passed: YouTube home is still loaded after clicking home button");
        } catch (AssertionError | Exception e) {
            log.error("Test failed with error: {}", e.getMessage(), e);
            ScreenshotManager.takeScreenshotOnFailure(page, "testNavigateToYoutubeAndClickHome");
            throw e;
        }
    }

    @Test(description = "Click Sign in button and verify landing URL",
            retryAnalyzer = RetryAnalyzer.class)
    public void testClickSignInAndVerifyLandingUrl() {
        log.info("Starting test: Click Sign in button and verify landing URL");

        try {
            // Navigate to YouTube
            youtubePage.navigateToYoutube();
            log.info("Navigated to YouTube");

            // Wait for page to load
            youtubePage.waitForPageLoad();
            log.info("YouTube page loaded");

            // Verify home is loaded before interacting
            CustomAssertions.assertPageLoaded(page, "youtube.com");

            // Click the Sign in button
            youtubePage.clickSignInButton();
            log.info("Clicked Sign in button");

            // Wait for navigation to the Google sign-in landing page
            youtubePage.waitForSignInPage();

            // Verify the landing URL is the Google accounts sign-in page
            String landingUrl = youtubePage.getCurrentUrl();
            CustomAssertions.assertPageLoaded(page, "accounts.google.com");
            Assert.assertTrue(landingUrl.contains("accounts.google.com"),
                    "Landing URL should be the Google sign-in page, but was: " + landingUrl);
            log.info("Test passed: Landing URL is the Google sign-in page: {}", landingUrl);
        } catch (AssertionError | Exception e) {
            log.error("Test failed with error: {}", e.getMessage(), e);
            ScreenshotManager.takeScreenshotOnFailure(page, "testClickSignInAndVerifyLandingUrl");
            throw e;
        }
    }

    @Test(description = "Verify YouTube is accessible",
            retryAnalyzer = RetryAnalyzer.class)
    public void testYoutubeAccessibility() {
        log.info("Starting test: Verify YouTube is accessible");

        try {
            // Navigate to YouTube
            youtubePage.navigateToYoutube();
            log.info("Navigated to YouTube");

            // Wait for page to load
            youtubePage.waitForPageLoad();
            log.info("YouTube page loaded");

            // Verify home is loaded using custom assertion
            CustomAssertions.assertPageLoaded(page, "youtube.com");

            log.info("Test passed: YouTube is accessible");
        } catch (AssertionError | Exception e) {
            log.error("Test failed with error: {}", e.getMessage(), e);
            ScreenshotManager.takeScreenshotOnFailure(page, "testYoutubeAccessibility");
            throw e;
        }
    }
}
