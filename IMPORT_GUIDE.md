# Updated Import Statements

## Core Classes

### If you were using:
```java
import org.example.BaseTest;
```

### Now use:
```java
import com.mobile.automation.core.BaseTest;
```

---

## Page Objects

### For Settings Page:
```java
import com.mobile.automation.pages.SettingsPage;
import com.mobile.automation.model.SettingsMenuOption;
```

### For Timer Page:
```java
import com.mobile.automation.pages.TimerPage;
```

---

## Test Classes

### For Settings Tests:
```java
import com.mobile.automation.core.BaseTest;
import com.mobile.automation.pages.SettingsPage;
import com.mobile.automation.model.SettingsMenuOption;
import com.mobile.automation.tests.SettingsTest;
```

### For Clock Tests:
```java
import com.mobile.automation.core.BaseTest;
import com.mobile.automation.pages.TimerPage;
import com.mobile.automation.tests.ClockTest;
```

---

## External Dependencies (No Change)

These imports remain the same:
```java
// Appium
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

// Selenium
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// JUnit
import org.junit.Test;
import org.junit.Assert;
```

---

## Example: Complete Test Class with All Imports

```java
package com.mobile.automation.tests;

import org.junit.Test;
import org.junit.Assert;
import org.junit.Before;
import org.junit.After;

import com.mobile.automation.core.BaseTest;
import com.mobile.automation.pages.SettingsPage;
import com.mobile.automation.model.SettingsMenuOption;

/**
 * Example test class demonstrating proper imports.
 */
public class MySettingsTest extends BaseTest {
    
    private SettingsPage settingsPage;
    
    @Before
    public void setup() throws Exception {
        setUp();
        settingsPage = new SettingsPage(driver);
    }
    
    @After
    public void cleanup() {
        tearDown();
    }
    
    @Test
    public void testNavigationToSystemSettings() {
        // Use new enum with better naming
        settingsPage.navigateToMenuOption(SettingsMenuOption.SYSTEM_SETTINGS);
        
        Assert.assertTrue("Should display Settings page", 
            settingsPage.isPageTitleVisible("Settings"));
    }
}
```

---

## IDE Auto-Fix

Most IDEs (IntelliJ IDEA, Eclipse) can automatically update imports:

### IntelliJ IDEA:
1. Open a file with old imports
2. Press `Alt + Enter` on each import error
3. Select "Import from module..."
4. IDE auto-suggests correct import

### Eclipse:
1. Right-click the project
2. **Source** → **Clean Up** → **Configure...**
3. Enable **Organize imports**

### Visual Studio Code (with extensions):
1. Save the file
2. Auto-fix suggestions appear
3. Click "Quick Fix"

---

## Finding All Usages

If you want to find all files using old imports:

### Using grep (Command Line):
```bash
# Find all files with old package names
grep -r "org\.example\." --include="*.java"

# Find all references to SettingsMenu
grep -r "SettingsMenu" --include="*.java"
```

### Using IDE Search:
1. **Ctrl+H** (Find and Replace)
2. Find: `org.example.`
3. Replace with: `com.mobile.automation.`
4. Check **Match case** and **Regular expressions**
5. Replace all

---

## Summary Table

| Old | New |
|-----|-----|
| `org.example.BaseTest` | `com.mobile.automation.core.BaseTest` |
| `org.example.SettingsPage` | `com.mobile.automation.pages.SettingsPage` |
| `org.example.TimerPage` | `com.mobile.automation.pages.TimerPage` |
| `org.example.SettingsMenu` | `com.mobile.automation.model.SettingsMenuOption` |
| `org.example.SettingsTest` | `com.mobile.automation.tests.SettingsTest` |
| `org.example.ClockTest` | `com.mobile.automation.tests.ClockTest` |
| `org.example.Main` | `com.mobile.automation.Main` |

---

## Troubleshooting Import Errors

### "Cannot find symbol" errors?
1. Make sure project is built: **Build** → **Build Project**
2. Maven refresh: Right-click project → **Maven** → **Reload Projects**
3. Check that package declaration matches file location

### Still seeing old imports?
1. Check for cached bytecode: **Build** → **Clean Project**
2. Delete `.idea/` folder (IntelliJ) or `.classpath` (Eclipse)
3. Restart IDE

---

## Next: Using Your Refactored Project

Once imports are updated, you can:
1. Run existing tests: `mvn test`
2. Create new tests following the new structure
3. Add new page objects for new applications
4. Maintain clean, organized codebase

**Everything is ready to go!**
