@mobile
Feature: Android Mobile App Automation

  @regression
  Scenario: Verify Android device connection and launch sample app
    Given the Android device is connected via USB debugging
    When the user launches the configured Android application
    And the user performs a basic back navigation action
    Then the active application package should not be empty

