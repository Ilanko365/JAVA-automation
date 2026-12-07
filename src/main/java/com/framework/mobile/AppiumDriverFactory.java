package com.framework.mobile;

import com.framework.config.ConfigReader;
import com.framework.utils.LoggerUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public final class AppiumDriverFactory {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private AppiumDriverFactory() {
    }

    public static AndroidDriver getDriver() {
        return DRIVER.get();
    }

    public static void initDriver() {
        if (DRIVER.get() != null) {
            return;
        }
        String serverUrl = ConfigReader.get("appium.server.url");
        String deviceName = ConfigReader.get("android.device.name");
        String automationEngine = ConfigReader.get("automation.engine");
        String appPackage = ConfigReader.get("app.package");
        String appActivity = ConfigReader.get("app.activity");

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(deviceName)
                .setAutomationName(automationEngine)
                .setAppPackage(appPackage)
                .setAppActivity(appActivity)
                .setNoReset(true)
                .setIgnoreHiddenApiPolicyError(true)
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(60));

        try {
            AndroidDriver androidDriver = new AndroidDriver(URI.create(serverUrl).toURL(), options);
            androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            DRIVER.set(androidDriver);
            LoggerUtil.info("Initialized AndroidDriver on " + deviceName);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL: " + serverUrl, e);
        }
    }

    public static void quitDriver() {
        AndroidDriver androidDriver = DRIVER.get();
        if (androidDriver != null) {
            androidDriver.quit();
            DRIVER.remove();
            LoggerUtil.info("Closed AndroidDriver");
        }
    }
}

