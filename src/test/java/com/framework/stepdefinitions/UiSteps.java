package com.framework.stepdefinitions;

import com.framework.config.ConfigReader;
import com.framework.driver.DriverFactory;
import com.framework.pages.CartPage;
import com.framework.pages.HomePage;
import com.framework.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class UiSteps {

    private LoginPage loginPage;
    private HomePage homePage;
    private CartPage cartPage;

    @Given("the user is on the SauceDemo login page")
    public void theUserIsOnTheSauceDemoLoginPage() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open(ConfigReader.get("app.url"));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
        homePage = new HomePage(DriverFactory.getDriver());
    }

    @Then("the user should be navigated to the products page")
    public void theUserShouldBeNavigatedToTheProductsPage() {
        Assert.assertEquals(homePage.getPageTitle(), "Products", "Expected Products page title");
    }

    @Then("an error message containing {string} should be displayed")
    public void anErrorMessageContainingShouldBeDisplayed(String expectedText) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedText),
                "Expected error to contain '" + expectedText + "' but got: " + actualError);
    }

    @Then("the product listing should display at least {int} products")
    public void theProductListingShouldDisplayAtLeastProducts(int minCount) {
        int actualCount = homePage.getProductCount();
        Assert.assertTrue(actualCount >= minCount,
                "Expected at least " + minCount + " products, found: " + actualCount);
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsToTheCart(String productName) {
        homePage.addBackpackToCart();
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedCount) {
        Assert.assertEquals(homePage.getCartBadgeCount(), expectedCount, "Cart badge count mismatch");
    }

    @When("the user opens the shopping cart")
    public void theUserOpensTheShoppingCart() {
        homePage.goToCart();
        cartPage = new CartPage(DriverFactory.getDriver());
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String productName) {
        Assert.assertEquals(cartPage.getCartTitle(), "Your Cart");
        Assert.assertTrue(cartPage.isProductInCart(productName),
                "Expected product '" + productName + "' in cart");
    }

    @When("the user logs out from the application")
    public void theUserLogsOutFromTheApplication() {
        homePage.logout();
    }

    @Then("the user should be redirected to the login page")
    public void theUserShouldBeRedirectedToTheLoginPage() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Expected login button to be visible after logout");
    }
}

