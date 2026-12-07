package com.framework.mobile;

import io.appium.java_client.android.AndroidDriver;

public class MobileActions extends MobileBasePage {

    public MobileActions(AndroidDriver driver) {
        super(driver);
    }

    public boolean isDeviceConnected() {
        return driver != null && driver.getSessionId() != null;
    }

    public String getCurrentPackage() {
        return driver.getCurrentPackage();
    }

    public String getCurrentActivity() {
        return driver.currentActivity();
    }

    public void navigateBack() {
        driver.navigate().back();
    }
}

