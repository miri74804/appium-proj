package com.mobile.automation.tests;

import com.mobile.automation.core.BaseTest;
import com.mobile.automation.pages.TimerPage;

public class ClockTest extends BaseTest {

    public void runTimerTest() {
        try {
            setUp();
            TimerPage timerPage = new TimerPage(driver);

            timerPage.goToTimer();

            timerPage.setOneMinute();

            String currentValue = timerPage.getSetupText();
            if (currentValue.contains("1") && currentValue.contains("00")) {
                System.out.println("Timer setup verified");
            }

            timerPage.clickStart();

            System.out.println("Timer running - waiting 15 seconds");
            Thread.sleep(15000);
            
            String timeRemaining = timerPage.getRunningTime();
            System.out.println("Time remaining: " + timeRemaining);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            tearDown();
        }
    }

    public static void main(String[] args) {
        new ClockTest().runTimerTest();
    }
}