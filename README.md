# Playwright Java Automation

A comprehensive YouTube test automation project using Playwright Java with standalone page objects and TestNG.

## Project Structure

```
playwright-java-automation/
├── src/
│   ├── main/
│   │   ├── java/com/youtube/
│   │   │   ├── constants/
│   │   │   │   └── YoutubeConstants.java      # URLs and selectors
│   │   │   └── pages/
│   │   │       └── YoutubePage.java           # Standalone YouTube page object
│   │   └── resources/
│   │       └── logback.xml                    # Logging configuration
│   └── test/
│       └── java/com/youtube/tests/
│           └── YoutubeTest.java               # TestNG test class
├── pom.xml                                    # Maven configuration
├── testng.xml                                 # TestNG suite configuration
├── .gitignore
└── README.md
```

## Dependencies

- **Playwright Java**: v1.48.0 - Browser automation
- **TestNG**: v7.9.0 - Testing framework
- **SLF4J & Logback**: Logging framework
- **Java**: 11 or higher

## Key Components

### YoutubePage.java
Standalone YouTube page object (no inheritance):
- **Helper Methods** (Page interactions):
  - `navigateTo(String url)` - Navigate to a URL
  - `click(String selector)` - Click elements
  - `fill(String selector, String text)` - Fill input fields
  - `waitForSelector(String selector)` - Wait for elements
  - `isVisible(String selector)` - Check element visibility
  - `waitForTimeout(int ms)` - Wait for specified milliseconds
  
- **YouTube Methods** (Domain-specific):
  - `navigateToYoutube()` - Navigate to YouTube.com
  - `clickHomeButton()` - Click home with multiple selector fallbacks
  - `isHomeLoaded()` - Verify YouTube app is loaded
  - `waitForPageLoad()` - Wait for page to fully load

### YoutubeConstants.java
Centralized configuration:
- **URLs**: Base URL for YouTube
- **Selectors**: CSS selectors for page elements

### YoutubeTest.java
TestNG test class:
- `@BeforeMethod setUp()` - Initialize browser and page before each test
- `@AfterMethod tearDown()` - Close browser and cleanup after each test
- `@Test testNavigateToYoutubeAndClickHome()` - Navigate and click home
- `@Test testYoutubeAccessibility()` - Verify YouTube accessibility

## Setup

### Prerequisites
- Java 11+
- Maven 3.6+
- Playwright browsers (installed automatically on first run)

### Installation

1. Clone or navigate to the project directory
2. Install Playwright browsers:
```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test
```bash
mvn test -Dtest=YoutubeTest#testNavigateToYoutubeAndClickHome
```

### Run tests with detailed logging
```bash
mvn test -X
```

### Run tests in headless mode (default)
Tests run headless by default. To run with visible browser, modify `YoutubeTest.java`:
```java
browser = playwright.chromium().launch();
// Change to:
browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
```

## Test Results

Expected output:
```
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Project Features

✅ **Standalone Page Objects** - No inheritance, self-contained classes
✅ **Composition Pattern** - Page helpers embedded in page objects
✅ **Constants Management** - Centralized selectors and URLs
✅ **Logging** - Comprehensive logging with SLF4J and Logback
✅ **TestNG** - Modern testing framework with powerful features
✅ **Browser Lifecycle** - Proper setup and teardown of browser resources
✅ **Error Handling** - Graceful error handling with meaningful messages
✅ **TestNG Suite** - XML-based test suite configuration

## Adding New Tests

### Method 1: Add to existing YoutubeTest.java
```java
@Test(description = "Your test description")
public void testNewFeature() {
    // Test implementation
    Assert.assertTrue(true, "Your assertion message");
}
```

### Method 2: Create new test class
1. Create `src/test/java/com/youtube/tests/NewTest.java`
2. Extend with similar structure to YoutubeTest.java
3. Update `testng.xml` to include the new test class:
```xml
<class name="com.youtube.tests.NewTest" />
```

## Adding New Page Objects

1. Create new class in `src/main/java/com/youtube/pages/`
2. Add page-specific helper methods
3. Add constants in `YoutubeConstants.java`
4. Use composition pattern - no inheritance needed

Example:
```java
public class SearchPage {
    private final Page page;
    private static final Logger logger = LoggerFactory.getLogger(SearchPage.class);

    public SearchPage(Page page) {
        this.page = page;
    }

    public void search(String query) {
        page.fill("[name='search_query']", query);
        page.press("[name='search_query']", "Enter");
    }
}
```

## TestNG Features Used

- **@BeforeMethod** - Runs before each test
- **@AfterMethod** - Runs after each test
- **@Test** - Marks test methods with description
- **testng.xml** - Suite-based configuration
- **Assertions** - TestNG Assert class for validations

## Advantages of this Structure

| Aspect | Benefit |
|--------|---------|
| **No Inheritance** | More flexibility, easier to refactor |
| **Composition** | Reusable helpers without tight coupling |
| **Standalone Classes** | Can be used independently |
| **TestNG** | More powerful assertions and grouping |
| **XML Config** | Declarative test suite management |

## Troubleshooting

### Browser not launching
- Ensure Playwright browsers are installed: `mvn clean install`
- Check system has required dependencies for Chromium

### Selector not found
- Update selectors in `YoutubeConstants.java`
- Use browser DevTools to inspect elements

### Timeout errors
- Increase timeout values in YoutubePage.java
- Check network connectivity

### Tests not running
- Verify testng.xml points to correct test classes
- Run `mvn clean compile test` to rebuild

## License

ISC
