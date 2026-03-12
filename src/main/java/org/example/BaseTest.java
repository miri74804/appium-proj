package com.mobile.automation.core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    protected AndroidDriver driver;
    protected WebDriverWait explicitWait;
    
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723/";
    private static final String ANDROID_PLATFORM = "android";
    private static final String DEVICE_ID = "emulator-5554";
    private static final int WAIT_TIMEOUT_SECONDS = 15;

    public void setUp() throws MalformedURLException {
        initializeDriver();
    }

    private void initializeDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ANDROID_PLATFORM)
                .setPlatformVersion("15")
                .setDeviceName(DEVICE_ID)
                .setAppPackage("com.android.settings")
                .setAppActivity("com.android.settings.Settings")
                .setAutomationName("UiAutomator2")
                .setNoReset(false);

        driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}