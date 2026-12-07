package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return waitForAllVisible(inventoryItems).size();
    }

    public void addBackpackToCart() {
        click(addBackpackButton);
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public void goToCart() {
        click(cartLink);
    }

    public void logout() {
        click(menuButton);
        click(logoutLink);
    }
}

