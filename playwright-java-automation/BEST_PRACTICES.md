# Playwright Automation - Best Practices Guide

## Overview
This document outlines all the best practices implemented in the `playwright-java-automation` project.

---

## 1. Configuration Management

### 1.1 Centralized Browser Configuration (BrowserConfig)
**Location:** `src/main/java/com/youtube/config/BrowserConfig.java`

Centralizes all Playwright browser launch options:
- Headless mode
- Slow motion
- Timeout settings
- Viewport dimensions
- Video recording

**Usage:**
```java
browser = playwright.chromium().launch(BrowserConfig.getBrowserLaunchOptions());
context = browser.newContext(BrowserConfig.getContextOptions());
```

**Command Line:**
```bash
mvn test -Dheadless=false -DslowMo=500 -DviewportWidth=375 -DviewportHeight=667
```

### 1.2 Environment Configuration (EnvironmentConfig)
**Location:** `src/main/java/com/youtube/config/EnvironmentConfig.java`

Manages environment-specific settings:
- Development, Staging, Production environments
- Base URLs for each environment
- Debug mode toggle

**Usage:**
```java
String baseUrl = EnvironmentConfig.getBaseUrl();
Environment env = EnvironmentConfig.getEnvironment();
```

**Command Line:**
```bash
mvn test -Denvironment=STAGING
```

### 1.3 Wait Configuration (WaitConfig)
**Location:** `src/main/java/com/youtube/config/WaitConfig.java`

Centralizes all wait strategies and timeouts:
- Explicit wait (default: 10 seconds)
- Implicit wait (default: 5 seconds)
- Page load wait (default: 30 seconds)
- Navigation wait (default: 15 seconds)
- Small wait (default: 1 second)
- Polling interval (default: 500ms)

**Usage:**
```java
int explicitWait = WaitConfig.getExplicitWait();
int pageLoadWait = WaitConfig.getPageLoadWait();
```

**Command Line:**
```bash
mvn test -DexplicitWait=15000 -DpageLoadWait=45000
```

### 1.4 Master Configuration Manager (ConfigManager)
**Location:** `src/main/java/com/youtube/config/ConfigManager.java`

Central initialization point for all configurations:
- Initializes all config classes
- Prints comprehensive configuration summary
- Standardized logging output

**Usage:**
```java
@BeforeClass
public void beforeClass() {
    ConfigManager.initializeAllConfigs();
}
```

---

## 2. Test Utilities

### 2.1 Screenshot Management (ScreenshotManager)
**Location:** `src/main/java/com/youtube/utils/ScreenshotManager.java`

Handles screenshot capture:
- Auto-generated filenames with timestamps
- Full-page screenshots
- On-failure screenshots
- Organized directory structure

**Usage:**
```java
// Take screenshot with auto-generated name
ScreenshotManager.takeScreenshot(page, "YouTube_HomePage");

// Take full-page screenshot
ScreenshotManager.takeFullPageScreenshot(page, "full_page");

// Take screenshot on test failure
ScreenshotManager.takeScreenshotOnFailure(page, testName);
```

**Output Directory:** `target/screenshots/`

### 2.2 Custom Assertions (CustomAssertions)
**Location:** `src/main/java/com/youtube/assertions/CustomAssertions.java`

Domain-specific assertion methods with detailed logging:
- `assertPageLoaded()` - Verify page is loaded with URL check
- `assertElementVisible()` - Check element visibility
- `assertElementNotVisible()` - Check element is not visible
- `assertElementExists()` - Verify element exists in DOM
- `assertPageTitle()` - Match exact page title
- `assertPageTitleContains()` - Title contains text
- `assertElementText()` - Match element text exactly
- `assertElementTextContains()` - Text contains substring
- `assertElementAttribute()` - Verify attribute value
- `assertMultipleElementsExist()` - Verify element count

**Usage:**
```java
CustomAssertions.assertPageLoaded(page, "youtube.com");
CustomAssertions.assertElementVisible(page, selector, "Search Button");
CustomAssertions.assertPageTitle(page, "Expected Title");
CustomAssertions.assertElementTextContains(page, selector, "text part", "element");
```

---

## 3. Test Listeners & Lifecycle Management

### 3.1 Test Execution Listener (TestExecutionListener)
**Location:** `src/test/java/com/youtube/listeners/TestExecutionListener.java`

Implements TestNG ITestListener for test lifecycle events:
- **onStart()** - Test suite initialization
- **onFinish()** - Test suite completion with summary
- **onTestStart()** - Test method started logging
- **onTestSuccess()** - Success logging with duration
- **onTestFailure()** - Failure logging and screenshot capture
- **onTestSkipped()** - Skip logging

**Configuration in testng.xml:**
```xml
<listeners>
    <listener class-name="com.youtube.listeners.TestExecutionListener" />
</listeners>
```

**Output:**
```
========== Test Suite Started ==========
>>> Test Started: testNavigateToYoutubeAndClickHome
✓ Test Passed: testNavigateToYoutubeAndClickHome
Test Duration: 2569ms
========== Test Suite Finished ==========
```

### 3.2 Retry Analyzer (RetryAnalyzer)
**Location:** `src/test/java/com/youtube/listeners/RetryAnalyzer.class`

Automatically retries flaky tests:
- Default retry count: 1
- Maximum retry count: 3
- Configurable via system property

**Usage in Test:**
```java
@Test(description = "Test Description", retryAnalyzer = RetryAnalyzer.class)
public void testMethod() {
    // Test code
}
```

**Command Line:**
```bash
mvn test -DretryCount=2
```

---

## 4. Test Architecture Patterns

### 4.1 Page Object Model (POM)
**Location:** `src/main/java/com/youtube/pages/`

- **BasePage.java** (removed) - Inheritance removed to favor composition
- **YoutubePage.java** - Standalone page object with embedded helper methods

Benefits:
- ✅ No tight coupling via inheritance
- ✅ Easy to understand and maintain
- ✅ Flexible for different page interactions

### 4.2 Constants Management
**Location:** `src/main/java/com/youtube/constants/YoutubeConstants.java`

Centralizes all test constants:
- URLs
- Selectors
- Test data

### 4.3 Standalone Configuration Classes
All configuration classes are:
- ✅ Independent (no inheritance)
- ✅ Stateless
- ✅ Easily testable
- ✅ Reusable across multiple test classes

---

## 5. Test Execution & Reporting

### 5.1 TestNG Configuration
**File:** `testng.xml`

Key features:
- Listener configuration
- Parallel execution settings (none by default)
- Test method grouping

### 5.2 Maven Surefire Configuration
**File:** `pom.xml`

- Uses TestNG provider
- Configures test suite file
- Supports parallel execution

---

## 6. Logging Strategy

### 6.1 Lombok @Slf4j Annotation
All classes use:
```java
@Slf4j
public class ClassName {
    // Automatically generates 'log' field
    // No need for manual logger creation
}
```

### 6.2 Log Levels
- **INFO** - Important test steps and configuration
- **DEBUG** - Detailed diagnostic information
- **WARN** - Non-critical issues
- **ERROR** - Test failures

---

## 7. Running Tests with Different Configurations

### Quick Start Examples

**Default (Fast, Headless)**
```bash
mvn test
```

**Debug Mode (Visible, Slow)**
```bash
mvn test -Dheadless=false -DslowMo=500
```

**Mobile Testing**
```bash
mvn test -DviewportWidth=375 -DviewportHeight=667 -Dheadless=false
```

**With Screenshots**
```bash
mvn test -Dtrace=true
```

**Different Environment**
```bash
mvn test -Denvironment=STAGING
```

**With Retries**
```bash
mvn test -DretryCount=2
```

**Combined Configuration**
```bash
mvn test \
  -Denvironment=STAGING \
  -Dheadless=false \
  -DslowMo=500 \
  -DretryCount=2 \
  -DviewportWidth=375 \
  -DviewportHeight=667
```

---

## 8. Project Structure

```
playwright-java-automation/
├── src/
│   ├── main/java/com/youtube/
│   │   ├── assertions/
│   │   │   └── CustomAssertions.java
│   │   ├── config/
│   │   │   ├── BrowserConfig.java
│   │   │   ├── ConfigManager.java
│   │   │   ├── EnvironmentConfig.java
│   │   │   └── WaitConfig.java
│   │   ├── constants/
│   │   │   └── YoutubeConstants.java
│   │   ├── pages/
│   │   │   └── YoutubePage.java
│   │   └── utils/
│   │       └── ScreenshotManager.java
│   ├── resources/
│   │   └── logback.xml
│   └── test/java/com/youtube/
│       ├── listeners/
│       │   ├── RetryAnalyzer.java
│       │   └── TestExecutionListener.java
│       └── tests/
│           └── YoutubeTest.java
├── pom.xml
├── testng.xml
└── BEST_PRACTICES.md
```

---

## 9. Key Benefits of This Architecture

| Aspect | Benefit |
|--------|---------|
| **Centralized Configuration** | Easy to change settings globally |
| **Composition over Inheritance** | Flexible and maintainable code |
| **Custom Assertions** | Domain-specific, readable tests |
| **Screenshot Management** | Automatic failure documentation |
| **Retry Mechanism** | Handles flaky tests gracefully |
| **Test Listeners** | Automatic logging and reporting |
| **Lombok Integration** | Less boilerplate code |
| **Environment Management** | Multi-environment support |
| **Wait Strategies** | Consistent timeout management |
| **Logging** | Clear, detailed test execution logs |

---

## 10. Future Enhancements

Potential additions to further improve the framework:

- [ ] Database test data management
- [ ] API test integration
- [ ] Performance testing configuration
- [ ] Parallel test execution configuration
- [ ] Cloud test execution (BrowserStack, Sauce Labs)
- [ ] HTML test report generation
- [ ] Slack/Email notifications
- [ ] Test result dashboard
- [ ] Cross-browser testing configuration
- [ ] Docker containerization

---

## 11. Common Commands Reference

```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=YoutubeTest

# Run specific test method
mvn test -Dtest=YoutubeTest#testNavigateToYoutubeAndClickHome

# Clean build
mvn clean install

# Skip tests during build
mvn clean install -DskipTests

# Print help for configuration
mvn test -h

# Check for updates
mvn versions:display-dependency-updates
```

---

## 12. Troubleshooting

### Screenshots not being saved
- Check `target/screenshots/` directory permissions
- Verify ScreenshotManager.takeScreenshot() is called

### Tests timing out
- Increase timeout: `-Dtimeout=60000`
- Check network connectivity
- Review page load times

### Flaky tests
- Enable retry: `-DretryCount=2`
- Increase wait times: `-DexplicitWait=15000`
- Review selectors for stability

### Slow test execution
- Enable headless: `-Dheadless=true` (default)
- Reduce slow motion: `-DslowMo=0`
- Check viewport size

---

## Summary

This framework follows industry best practices for Playwright test automation:

✅ **Centralized Configuration** - Single source of truth for all settings
✅ **Scalable Architecture** - Easy to add new tests and page objects
✅ **Maintainable Code** - Clear separation of concerns
✅ **Flexible Execution** - Multiple configuration options
✅ **Comprehensive Logging** - Full visibility into test execution
✅ **Error Recovery** - Automatic retries for flaky tests
✅ **Professional Reporting** - Screenshots and detailed logs

This ensures your test automation is:
- **Reliable** - Consistent test results
- **Maintainable** - Easy to update and extend
- **Scalable** - Ready for enterprise use
- **Professional** - Industry-standard practices
