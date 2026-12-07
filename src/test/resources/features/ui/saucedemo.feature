@ui
Feature: SauceDemo Web UI Automation

  Background:
    Given the user is on the SauceDemo login page

  @smoke @regression
  Scenario: Verify successful login
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should be navigated to the products page

  @regression
  Scenario: Verify invalid login
    When the user logs in with username "invalid_user" and password "wrong_password"
    Then an error message containing "Username and password do not match" should be displayed

  @smoke @regression
  Scenario: Verify product listing
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the product listing should display at least 6 products

  @smoke @regression
  Scenario: Add a product to the cart and verify cart contents
    When the user logs in with username "standard_user" and password "secret_sauce"
    And the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show "1"
    When the user opens the shopping cart
    Then the cart should contain "Sauce Labs Backpack"

  @regression
  Scenario: Logout successfully
    When the user logs in with username "standard_user" and password "secret_sauce"
    And the user logs out from the application
    Then the user should be redirected to the login page

