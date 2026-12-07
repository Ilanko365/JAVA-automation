# Hybrid UI, API & Mobile Test Automation Framework

A modular, beginner-friendly **Hybrid Test Automation Framework** built with **Java 17**, **Maven**, **Selenium WebDriver**, **RestAssured**, **Appium**, **Cucumber (BDD)**, and **TestNG**.

## Tech Stack

- **Language:** Java 17
- **Build Tool:** Apache Maven
- **Web UI Automation:** Selenium WebDriver (Page Object Model)
- **API Automation:** RestAssured
- **Mobile Automation:** Appium Java Client (UiAutomator2 on real Android device)
- **BDD & Test Runner:** Cucumber + TestNG (`AbstractTestNGCucumberTests`)
- **Reporting:** Cucumber HTML & JSON Reports + Failure Screenshots

## Project Structure

```text
Hybrid-Automation-Framework/
├── src/
│   ├── main/java/com/framework/
│   │   ├── api/            # ApiClient, ApiEndpoints
│   │   ├── config/         # ConfigReader
│   │   ├── constants/      # FrameworkConstants
│   │   ├── driver/         # DriverFactory (Selenium)
│   │   ├── mobile/         # AppiumDriverFactory, MobileBasePage, MobileActions
│   │   ├── pages/          # BasePage, LoginPage, HomePage, CartPage
│   │   ├── reporting/      # ReportManager
│   │   └── utils/          # LoggerUtil, ScreenshotUtil
│   └── test/
│       ├── java/com/framework/
│       │   ├── hooks/          # Cucumber @Before/@After hooks
│       │   ├── runners/        # TestRunner (TestNG + Cucumber)
│       │   └── stepdefinitions/# UiSteps, ApiSteps, MobileSteps
│       └── resources/
│           ├── config/         # config.properties
│           └── features/       # ui/, api/, mobile/ feature files
├── reports/                # Generated Cucumber HTML & JSON reports
├── screenshots/            # Failure screenshots
├── logs/                   # Execution logs
├── pom.xml
├── testng.xml
└── README.md
```

## Prerequisites

- **Java JDK 17+** (`java -version`)
- **Apache Maven 3.8+** (`mvn -version`)
- **Google Chrome** (or Edge/Firefox, configurable in `config.properties`)
- **Git** (`git --version`)
- *(Optional for Mobile)* **Node.js**, **Appium Server**, and a **real Android device** with USB Debugging enabled

## Execution Commands

Run from the `Hybrid-Automation-Framework` directory:

- **Run all tests:**
  ```bash
  mvn clean test
  ```
- **Run Web UI tests only:**
  ```bash
  mvn clean test -Dcucumber.filter.tags="@ui"
  ```
- **Run API tests only:**
  ```bash
  mvn clean test -Dcucumber.filter.tags="@api"
  ```
- **Run Mobile tests only (requires Appium server & USB-connected Android phone):**
  ```bash
  mvn clean test -Dcucumber.filter.tags="@mobile"
  ```
- **Run Smoke tests:**
  ```bash
  mvn clean test -Dcucumber.filter.tags="@smoke"
  ```

## Mobile (Appium) Setup Guide (Real Android Phone, No Emulator)

1. Enable **Developer Options** and **USB Debugging** on your Android phone.
2. Connect your phone to your PC via USB and accept the USB debugging prompt.
3. Install Appium globally via Node.js:
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   ```
4. Start the Appium server:
   ```bash
   appium
   ```
5. Update `src/test/resources/config/config.properties` if needed (`app.package`, `app.activity`, `android.device.name`). By default it launches Android Settings (`com.android.settings/.Settings`), or you can install any free sample APK (such as the SauceDemo Android sample app) and update those two properties.

## Reports & Logs

- **Cucumber HTML Report:** `reports/cucumber-report.html`
- **Cucumber JSON Report:** `reports/cucumber-report.json`
- **Failure Screenshots:** `screenshots/`
- **Execution Logs:** `logs/framework.log`

