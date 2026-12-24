# OnlineStore — UI Test Automation Framework

[![Java](https://img.shields.io/badge/Java-21-orange)](https://www.oracle.com/java/)
[![Gradle](https://img.shields.io/badge/Gradle-8.14.3-02303A)](https://gradle.org/)
[![Selenide](https://img.shields.io/badge/Selenide-7.19.1-4B9A3C)](https://selenide.org/)
[![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162)](https://junit.org/junit5/)
[![Allure](https://img.shields.io/badge/Allure-2.46.2-8A2BE2)](https://allurereport.org/)

## Overview

**OnlineStore** is a UI test automation project for the [Mage-OS Demo Store](https://demo.mage-os.org/). It automates typical e-commerce customer journeys using Java, Selenide, JUnit 5 and the Page Object Model (POM).

> The demo store is an external public environment. Its availability, data and behavior may change independently of this project.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Gradle Wrapper 8.14.3 | Build and dependency management |
| Selenide 7.19.1 | Browser UI automation (built on Selenium WebDriver) |
| JUnit Jupiter 5.11.4 | Test framework and lifecycle management |
| Allure Gradle Plugin 4.3.0 | Allure report generation |
| Allure Report 2.46.2 | Test reporting |
| Allure Selenide 2.35.6 | Selenide steps, screenshots and page sources in Allure |
| SLF4J 2.0.17 / Logback 1.5.18 | Logging |

## Project Structure

```
OnlineStore/
├── gradle/wrapper/                  # Gradle Wrapper
├── src/test/
│   ├── java/sel/automation/practice/
│   │   ├── components/              # Registration flow, test data helpers
│   │   ├── dto/                     # Test data records
│   │   ├── listeners/               # JUnit 5 test status logging
│   │   ├── pages/                   # Page Objects
│   │   └── tests/                   # Test classes and base classes
│   └── resources/
│       └── logback-test.xml         # Logging configuration
├── build.gradle
├── settings.gradle
├── gradlew                          # Linux/macOS
└── gradlew.bat                      # Windows
```

## Test Coverage

| Test class | What is covered |
|---|---|
| `MainPageTest` | Home page opening, navigation to the login page |
| `LoginPageTest` | Login form elements, field validation, "Show password", invalid credentials |
| `CreateAccountTest` | New customer registration |
| `RegisteredCustomerTest` | Login, logout, repeated login, incorrect password |
| `DemoCustomerTest` | Adding simple and configurable products to the cart, cart contents, clearing the cart |
| `CheckoutTest` | Proceeding to checkout, fixed rate shipping, placing an order |

## Prerequisites

- JDK 21
- Git
- Google Chrome
- Internet access (demo store and Gradle dependencies)

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Andrey7Shulga/OnlineStore.git
cd OnlineStore
```

Run all tests on Linux/macOS:

```bash
./gradlew clean test
```

Run all tests on Windows (PowerShell):

```powershell
.\gradlew.bat clean test
```

Run a single test class:

```bash
./gradlew test --tests "*LoginPageTest"
```

Run a single test method:

```bash
./gradlew test --tests "sel.automation.practice.tests.LoginPageTest.loginPageShouldDisplayLoginForm"
```

On Windows, replace `./gradlew` with `.\gradlew.bat`.

## Allure Report

After a test run, generate the HTML report:

```bash
./gradlew allureReport
```

The report is created at `build/reports/allure-report/allureReport/index.html`.

To generate the report and open it in a browser:

```bash
./gradlew allureServe
```

The Allure Selenide listener is enabled in `BaseTest` and saves screenshots and page sources.

## Framework Design

- **Page Object Model:** most locators and page actions are encapsulated in Page Objects. Some checkout and cart checks still use locators directly in test classes.
- **Base classes:** `BaseTest` holds browser configuration and shared steps; `RegisteredCustomerBaseTest` registers a new customer before the tests of a class.
- **Test data:** `TestUserFactory` generates random users for registration.
- **Waits:** Selenide conditions are used instead of fixed pauses.
- **Logging:** `TestWatcherExtension` logs the status of each test.

## Notes

- Some tests use a shared public demo customer account and clear its cart. Other users or parallel runs may affect the results.
- Tests that register customers and place orders create data in the demo store.
- UI changes in the store may require locator updates.

## Author

**Andrey Shulga** — [GitHub](https://github.com/Andrey7Shulga)
