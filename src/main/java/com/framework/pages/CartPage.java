package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private final By cartTitle = By.cssSelector("[data-test='title']");
    private final By cartItemNames = By.cssSelector("[data-test='inventory-item-name']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getCartTitle() {
        return getText(cartTitle);
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> items = waitForAllVisible(cartItemNames);
        return items.stream().anyMatch(item -> item.getText().trim().equalsIgnoreCase(productName));
    }
}

