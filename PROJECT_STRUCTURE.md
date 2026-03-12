# Project Structure Guide

## Directory Layout

```
appium-project-main/
├── pom.xml                           # Maven configuration
├── REFACTORING_SUMMARY.md            # Changes documentation
├── PROJECT_STRUCTURE.md              # This file
└── src/
    └── main/
        └── java/
            └── com/mobile/automation/
                ├── Main.java                    # Entry point
                ├── core/
                │   └── BaseTest.java            # Base test class with driver setup
                ├── model/
                │   └── SettingsMenuOption.java  # Enum for menu navigation
                ├── pages/
                │   ├── SettingsPage.java        # Settings app Page Object Model
                │   └── TimerPage.java           # Timer app Page Object Model
                └── tests/
                    ├── SettingsTest.java        # Settings test cases
                    └── ClockTest.java           # Clock/Timer test cases
```

## Package Responsibilities

### `com.mobile.automation.core`
- **Purpose:** Contains base test infrastructure
- **Contains:**
  - `BaseTest.java` - Driver initialization, setup/teardown, configuration constants
- **Usage:** Extend this class for all test classes

### `com.mobile.automation.model`
- **Purpose:** Data models and enumerations
- **Contains:**
  - `SettingsMenuOption.java` - Navigation menu options
- **Usage:** Use enums for type-safe navigation and selection

### `com.mobile.automation.pages`
- **Purpose:** Page Object Models (POM) for UI interactions
- **Contains:**
  - `SettingsPage.java` - Interactions with Settings app
  - `TimerPage.java` - Interactions with Clock/Timer app
- **Usage:** Create a page class for each application screen or feature
- **Pattern:** One page class per application/screen

### `com.mobile.automation.tests`
- **Purpose:** Test classes and test scenarios
- **Contains:**
  - `SettingsTest.java` - Settings app tests
  - `ClockTest.java` - Clock/Timer app tests
- **Usage:** Create test classes for different features
- **Naming:** Use descriptive test method names like `testCompleteSettingsWorkflow()`

## How to Add New Tests

### 1. Create a New Page Object (if testing a new app)

Create file: `src/main/java/com/mobile/automation/pages/YourAppPage.java`

```java
package com.mobile.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * Page Object Model for YourApp application.
 */
public class YourAppPage {
    private AndroidDriver driver;
    private By element1 = AppiumBy.id("com.example.app:id/element1");
    
    public YourAppPage(AndroidDriver driver) {
        this.driver = driver;
    }
    
    /**
     * Description of what this method does.
     */
    public void performAction() {
        driver.findElement(element1).click();
    }
}
```

### 2. Create a New Test Class

Create file: `src/main/java/com/mobile/automation/tests/YourAppTest.java`

```java
package com.mobile.automation.tests;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import com.mobile.automation.core.BaseTest;
import com.mobile.automation.pages.YourAppPage;

/**
 * Test class for YourApp functionality.
 */
public class YourAppTest extends BaseTest {
    
    @Before
    public void testSetup() throws Exception {
        setUp();
    }
    
    @After
    public void testTeardown() {
        tearDown();
    }
    
    /**
     * Test scenario description.
     */
    @Test
    public void testScenarioName() throws Exception {
        YourAppPage page = new YourAppPage(driver);
        
        // Test implementation
        page.performAction();
        
        // Assertions
        // Assert.assertTrue(...);
    }
}
```

### 3. Add Menu Options (if needed)

Update `SettingsMenuOption.java`:

```java
public enum SettingsMenuOption {
    SYSTEM_SETTINGS("System"),
    USER_MANAGEMENT("Users"),
    NEW_OPTION("New Option");  // Add here
    
    // ... rest of enum
}
```

## Best Practices

### 1. Page Object Model Pattern
- One page class per application/screen
- All locators as class variables
- All interactions as public methods
- Private helper methods for common operations

### 2. Test Design
- One test class per application
- Descriptive test method names
- Clear arrange-act-assert structure
- Meaningful assertions

### 3. Code Quality
- Always add Javadoc comments
- Use constants for magic strings
- Proper exception handling
- Meaningful variable names

### 4. Driver Management
- Always call `setUp()` before tests
- Always call `tearDown()` in finally block or @After
- Use BaseTest as parent class

### 5. Locator Strategy
Priority order:
1. Resource ID (`AppiumBy.id()`)
2. Accessibility ID (`AppiumBy.accessibilityId()`)
3. XPath with text matching
4. Content description
5. Generic XPath as last resort

## Configuration

### Device Settings (BaseTest.java)
```java
private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723/";
private static final String DEVICE_ID = "emulator-5554";
private static final String ANDROID_PLATFORM = "android";
private static final int WAIT_TIMEOUT_SECONDS = 15;
```

Modify these constants to match your Appium setup.

## Running Tests

### Using Maven
```bash
mvn test
```

### Running Specific Test
```bash
mvn test -Dtest=SettingsTest
```

### Running Specific Test Method
```bash
mvn test -Dtest=SettingsTest#testCompleteSettingsWorkflow
```

## Naming Conventions

- **Classes:** PascalCase (e.g., `SettingsPage`, `ClockTest`)
- **Methods:** camelCase (e.g., `navigateToMenuOption()`)
- **Variables:** camelCase (e.g., `testUserName`)
- **Constants:** UPPER_SNAKE_CASE (e.g., `APPIUM_SERVER_URL`)
- **Enums:** UPPER_SNAKE_CASE values (e.g., `SYSTEM_SETTINGS`)

## Tips for Maintenance

1. **Keep page objects focused** - One responsibility per class
2. **Use constants** - Avoid magic strings and numbers
3. **Document complex operations** - Use Javadoc
4. **Handle exceptions gracefully** - Provide meaningful error messages
5. **Use implicit/explicit waits** - Avoid Thread.sleep() when possible
6. **Keep tests independent** - No dependencies between test methods

---

For more information, see REFACTORING_SUMMARY.md
