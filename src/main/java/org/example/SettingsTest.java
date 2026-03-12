package com.mobile.automation.tests;

import io.appium.java_client.AppiumBy;
import org.junit.Assert;
import org.junit.Test;
import com.mobile.automation.core.BaseTest;
import com.mobile.automation.model.SettingsMenuOption;
import com.mobile.automation.pages.SettingsPage;

public class SettingsTest extends BaseTest {

    @Test
    public void testCompleteSettingsWorkflow() throws Exception {
        setUp();
        SettingsPage settingsPage = new SettingsPage(driver);
        String testUserName = "TestUser";

        Assert.assertTrue("Settings application failed to load", 
                settingsPage.isPageTitleVisible("Settings"));

        settingsPage.navigateToMenuOption(SettingsMenuOption.SYSTEM_SETTINGS);
        Thread.sleep(1000);

        settingsPage.navigateToMenuOption(SettingsMenuOption.USER_MANAGEMENT);

        settingsPage.addNewUser(testUserName);

        settingsPage.switchToUser(testUserName);
        Thread.sleep(8000);

        try {
            setUp();
            settingsPage = new SettingsPage(driver);
        } catch (Exception e) { 
        }

        driver.activateApp("com.android.settings");

        settingsPage.switchToUser("Owner");
        Thread.sleep(8000);
        setUp();
        settingsPage = new SettingsPage(driver);

        driver.navigate().back();

        settingsPage.navigateToMenuOption(SettingsMenuOption.SYSTEM_SETTINGS);
        settingsPage.navigateToMenuOption(SettingsMenuOption.LANGUAGE_SETTINGS);

        try {
            driver.findElement(AppiumBy.xpath("//*[contains(@text, 'System customization')]")).click();
            driver.findElement(AppiumBy.xpath("//*[contains(@text, 'First day of week')]")).click();
            driver.findElement(AppiumBy.xpath("//*[contains(@text, 'Sunday')]")).click();
        } catch (Exception e) {
        }
        
        tearDown();
    }
}