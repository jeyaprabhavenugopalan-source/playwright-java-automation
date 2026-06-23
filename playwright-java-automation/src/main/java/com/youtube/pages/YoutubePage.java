package com.youtube.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.youtube.constants.YoutubeConstants;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Getter
@RequiredArgsConstructor
public class YoutubePage {
    private final Page page;

    // Page Helper Methods
    public void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        page.navigate(url);
    }

    public void click(String selector) {
        log.info("Clicking element: {}", selector);
        page.click(selector);
    }

    public void fill(String selector, String text) {
        log.info("Filling text in: {} with value: {}", selector, text);
        page.fill(selector, text);
    }

    public void waitForSelector(String selector) {
        log.info("Waiting for selector: {}", selector);
        page.waitForSelector(selector);
    }

    public boolean isVisible(String selector) {
        try {
            boolean visible = page.isVisible(selector);
            log.info("Element visible check for '{}': {}", selector, visible);
            return visible;
        } catch (Exception e) {
            log.warn("Error checking visibility for selector: {}", selector, e);
            return false;
        }
    }

    public void waitForLoadState() {
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE);
        } catch (Exception e) {
            log.warn("Network idle wait timed out, continuing anyway", e);
        }
    }

    public void waitForTimeout(int milliseconds) {
        page.waitForTimeout(milliseconds);
    }

    // YouTube Specific Methods
    public void navigateToYoutube() {
        log.info("Navigating to YouTube");
        navigateTo(YoutubeConstants.URLs.BASE_URL);
    }

    public void clickHomeButton() {
        log.info("Clicking Home button");
        String[] selectors = {
                YoutubeConstants.Selectors.HOME_BUTTON,
                YoutubeConstants.Selectors.HOME_LINK,
                "a[title=\"Home\"]",
                "ytd-guide-entry-renderer[href=\"/\"]"
        };

        for (String selector : selectors) {
            try {
                if (isVisible(selector)) {
                    click(selector);
                    log.info("Successfully clicked Home button with selector: {}", selector);
                    return;
                }
            } catch (Exception e) {
                log.debug("Selector '{}' not found, trying next...", selector);
            }
        }

        throw new RuntimeException("Could not find Home button with any selector");
    }

    public void clickSignInButton() {
        log.info("Clicking Sign in button");
        String[] selectors = {
                YoutubeConstants.Selectors.SIGN_IN_BUTTON,
                YoutubeConstants.Selectors.SIGN_IN_LINK,
                "yt-button-shape a:has-text(\"Sign in\")",
                "a:has-text(\"Sign in\")"
        };

        for (String selector : selectors) {
            try {
                if (isVisible(selector)) {
                    click(selector);
                    log.info("Successfully clicked Sign in button with selector: {}", selector);
                    return;
                }
            } catch (Exception e) {
                log.debug("Selector '{}' not found, trying next...", selector);
            }
        }

        throw new RuntimeException("Could not find Sign in button with any selector");
    }

    public void waitForSignInPage() {
        log.info("Waiting for navigation to the sign-in landing page");
        page.waitForURL(url -> url.contains(YoutubeConstants.URLs.SIGN_IN_URL),
                new Page.WaitForURLOptions().setTimeout(15000));
    }

    public String getCurrentUrl() {
        String url = page.url();
        log.info("Current URL: {}", url);
        return url;
    }

    public boolean isHomeLoaded() {
        log.info("Verifying if YouTube home is loaded");
        try {
            page.waitForSelector(YoutubeConstants.Selectors.YT_APP,
                    new Page.WaitForSelectorOptions().setTimeout(5000));
            return true;
        } catch (Exception e) {
            log.warn("YouTube app container not found", e);
            return false;
        }
    }

    public void waitForPageLoad() {
        log.info("Waiting for YouTube page to load");
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE,
                    new Page.WaitForLoadStateOptions().setTimeout(15000));
        } catch (Exception e) {
            log.warn("Network idle timeout, continuing anyway", e);
        }

        try {
            page.waitForSelector(YoutubeConstants.Selectors.YT_APP,
                    new Page.WaitForSelectorOptions().setTimeout(10000));
        } catch (Exception e) {
            log.warn("YouTube app container not found, continuing anyway", e);
        }
    }
}
