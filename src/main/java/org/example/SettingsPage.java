package com.mobile.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import com.mobile.automation.model.SettingsMenuOption;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SettingsPage {
    private AndroidDriver driver;
    private WebDriverWait wait;
    
    private static final String ADD_USER_TEXT = "Add user";
    private static final String NEXT_BUTTON_XPATH = "//android.widget.Button[contains(@text, 'Next')]";
    private static final String DONE_BUTTON_XPATH = "//android.widget.Button[@text='Done' or @text='OK']";
    private static final String NOT_NOW_BUTTON_XPATH = "//*[@text='Not now']";
    private static final String SWITCH_TO_TEXT = "Switch to";
    private static final String OK_BUTTON_XPATH = "//*[@text='OK']";

    public SettingsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void navigateToMenuOption(SettingsMenuOption menuOption) {
        String text = menuOption.getValue();
        try {
            driver.findElement(AppiumBy.xpath("//*[@text='" + text + "']")).click();
        } catch (Exception e) {
            try {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));

                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//*[@text='" + text + "']"))).click();
            } catch (Exception e2) {
                throw e2;
            }
        }
    }
    
    public void scrollToAndClick(SettingsMenuOption menuOption) {
        navigateToMenuOption(menuOption);
    }

    public boolean isPageTitleVisible(String title) {
        try {
            String xpath = "//*[contains(@text, '" + title + "') or contains(@content-desc, '" + title + "')]";
            return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath(xpath))).isDisplayed();
        } catch (Exception e) { 
            return false; 
        }
    }

    public void addNewUser(String userName) {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//*[contains(@text, '" + ADD_USER_TEXT + "')]"))).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath(NEXT_BUTTON_XPATH))).click();
        
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.className("android.widget.EditText")));
        input.sendKeys(userName);
        
        driver.findElement(AppiumBy.xpath(DONE_BUTTON_XPATH)).click();
    }

    public void switchToUser(String userName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//*[contains(@text, '" + userName + "')]"))).click();

            try {
                driver.findElement(AppiumBy.xpath(NOT_NOW_BUTTON_XPATH)).click();
            } catch (Exception e) {
            }

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//*[contains(@text, '" + SWITCH_TO_TEXT + "')]"))).click();

            try {
                driver.findElement(AppiumBy.xpath(OK_BUTTON_XPATH)).click();
            } catch (Exception e) { 
            }
        } catch (Exception e) {
        }
    }

    public String getCurrentUserName() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[contains(@text, 'Racheli') or contains(@text, 'You') or contains(@text, 'Owner')]")
            )).getText();
        } catch (Exception e) { 
            return "Unknown User"; 
        }
    }
}