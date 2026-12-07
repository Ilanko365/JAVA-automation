package com.framework.hooks;

import com.framework.driver.DriverFactory;
import com.framework.mobile.AppiumDriverFactory;
import com.framework.reporting.ReportManager;
import com.framework.utils.LoggerUtil;
import com.framework.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        ReportManager.initReportDirectories();
        LoggerUtil.info("Starting scenario: " + scenario.getName());
    }

    @Before("@ui")
    public void setUpUi() {
        DriverFactory.initDriver();
    }

    @After("@ui")
    public void tearDownUi(Scenario scenario) {
        if (scenario.isFailed()) {
            LoggerUtil.error("UI Scenario FAILED: " + scenario.getName());
            byte[] screenshot = ScreenshotUtil.captureScreenshot(DriverFactory.getDriver(), scenario.getName());
            if (screenshot.length > 0) {
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }
        }
        DriverFactory.quitDriver();
    }

    @Before("@mobile")
    public void setUpMobile() {
        AppiumDriverFactory.initDriver();
    }

    @After("@mobile")
    public void tearDownMobile(Scenario scenario) {
        if (scenario.isFailed()) {
            LoggerUtil.error("Mobile Scenario FAILED: " + scenario.getName());
        }
        AppiumDriverFactory.quitDriver();
    }
}

