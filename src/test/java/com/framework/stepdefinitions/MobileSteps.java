package com.framework.stepdefinitions;

import com.framework.mobile.AppiumDriverFactory;
import com.framework.mobile.MobileActions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class MobileSteps {

    private MobileActions mobileActions;
    private String currentPackage;

    @Given("the Android device is connected via USB debugging")
    public void theAndroidDeviceIsConnectedViaUsbDebugging() {
        mobileActions = new MobileActions(AppiumDriverFactory.getDriver());
        Assert.assertTrue(mobileActions.isDeviceConnected(), "Android device session should be active");
    }

    @When("the user launches the configured Android application")
    public void theUserLaunchesTheConfiguredAndroidApplication() {
        currentPackage = mobileActions.getCurrentPackage();
    }

    @When("the user performs a basic back navigation action")
    public void theUserPerformsABasicBackNavigationAction() {
        mobileActions.navigateBack();
    }

    @Then("the active application package should not be empty")
    public void theActiveApplicationPackageShouldNotBeEmpty() {
        Assert.assertNotNull(currentPackage, "Current package should not be null");
        Assert.assertFalse(currentPackage.isBlank(), "Current package should not be blank");
    }
}

