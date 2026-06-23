package com.youtube.assertions;

import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;

import static java.util.Objects.requireNonNull;

/**
 * Custom Assertions for YouTube Tests
 * Provides domain-specific assertion methods with detailed logging
 */
@Slf4j
public class CustomAssertions {

    /**
     * Assert that page loaded successfully
     */
    public static void assertPageLoaded(Page page, String expectedUrl) {
        requireNonNull(page, "Page should not be null");
        if (page.isClosed()) {
            throw new AssertionError("Page should not be closed");
        }
        String currentUrl = page.url();
        if (!currentUrl.contains(expectedUrl)) {
            throw new AssertionError(String.format("Expected URL to contain '%s', but got '%s'", expectedUrl, currentUrl));
        }
        log.info("✓ Page loaded successfully: {}", currentUrl);
    }

    /**
     * Assert that element is visible
     */
    public static void assertElementVisible(Page page, String selector, String elementName) {
        try {
            boolean visible = page.isVisible(selector);
            if (!visible) {
                throw new AssertionError(String.format("Element '%s' should be visible", elementName));
            }
            log.info("✓ Element '{}' is visible", elementName);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to check visibility of '%s': %s", elementName, e.getMessage()), e);
        }
    }

    /**
     * Assert that element is not visible
     */
    public static void assertElementNotVisible(Page page, String selector, String elementName) {
        try {
            boolean visible = page.isVisible(selector);
            if (visible) {
                throw new AssertionError(String.format("Element '%s' should not be visible", elementName));
            }
            log.info("✓ Element '{}' is not visible", elementName);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to check visibility of '%s': %s", elementName, e.getMessage()), e);
        }
    }

    /**
     * Assert that element exists in DOM
     */
    public static void assertElementExists(Page page, String selector, String elementName) {
        try {
            int count = page.locator(selector).count();
            if (count <= 0) {
                throw new AssertionError(String.format("Element '%s' should exist in DOM", elementName));
            }
            log.info("✓ Element '{}' exists in DOM", elementName);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to check existence of '%s': %s", elementName, e.getMessage()), e);
        }
    }

    /**
     * Assert that page title matches expected value
     */
    public static void assertPageTitle(Page page, String expectedTitle) {
        String actualTitle = page.title();
        if (!actualTitle.equals(expectedTitle)) {
            throw new AssertionError(String.format("Expected page title '%s', but got '%s'", expectedTitle, actualTitle));
        }
        log.info("✓ Page title matches: {}", expectedTitle);
    }

    /**
     * Assert that page title contains expected value
     */
    public static void assertPageTitleContains(Page page, String expectedTitlePart) {
        String actualTitle = page.title();
        if (!actualTitle.contains(expectedTitlePart)) {
            throw new AssertionError(String.format("Expected page title to contain '%s', but got '%s'", expectedTitlePart, actualTitle));
        }
        log.info("✓ Page title contains: {}", expectedTitlePart);
    }

    /**
     * Assert that element text matches expected value
     */
    public static void assertElementText(Page page, String selector, String expectedText, String elementName) {
        try {
            String actualText = page.locator(selector).textContent();
            if (!actualText.equals(expectedText)) {
                throw new AssertionError(String.format("Expected text '%s' in '%s', but got '%s'", expectedText, elementName, actualText));
            }
            log.info("✓ Element '{}' text matches: {}", elementName, expectedText);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to verify text of '%s': %s", elementName, e.getMessage()), e);
        }
    }

    /**
     * Assert that element text contains expected value
     */
    public static void assertElementTextContains(Page page, String selector, String expectedTextPart, String elementName) {
        try {
            String actualText = page.locator(selector).textContent();
            if (!actualText.contains(expectedTextPart)) {
                throw new AssertionError(String.format("Expected text to contain '%s' in '%s', but got '%s'", expectedTextPart, elementName, actualText));
            }
            log.info("✓ Element '{}' text contains: {}", elementName, expectedTextPart);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to verify text of '%s': %s", elementName, e.getMessage()), e);
        }
    }

    /**
     * Assert that element attribute has expected value
     */
    public static void assertElementAttribute(Page page, String selector, String attributeName, String expectedValue, String elementName) {
        try {
            String actualValue = page.locator(selector).getAttribute(attributeName);
            if (!actualValue.equals(expectedValue)) {
                throw new AssertionError(String.format("Expected attribute '%s' of '%s' to be '%s', but got '%s'", attributeName, elementName, expectedValue, actualValue));
            }
            log.info("✓ Element '{}' attribute '{}' matches: {}", elementName, attributeName, expectedValue);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to verify attribute of '%s': %s", elementName, e.getMessage()), e);
        }
    }

    /**
     * Assert multiple elements with same selector exist
     */
    public static void assertMultipleElementsExist(Page page, String selector, int expectedCount, String elementName) {
        try {
            int actualCount = page.locator(selector).count();
            if (actualCount != expectedCount) {
                throw new AssertionError(String.format("Expected %d '%s' elements, but found %d", expectedCount, elementName, actualCount));
            }
            log.info("✓ Found {} '{}' elements as expected", expectedCount, elementName);
        } catch (Exception e) {
            throw new AssertionError(String.format("Failed to count '%s' elements: %s", elementName, e.getMessage()), e);
        }
    }
}
