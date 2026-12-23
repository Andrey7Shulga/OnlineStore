# OnlineStore — UI Test Automation Framework

[![Java](https://img.shields.io/badge/Java-21-orange)](https://www.oracle.com/java/)
[![Gradle](https://img.shields.io/badge/Gradle-8.14.3-02303A)](https://gradle.org/)
[![Selenide](https://img.shields.io/badge/Selenide-7.19.1-4B9A3C)](https://selenide.org/)
[![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162)](https://junit.org/junit5/)
[![Allure](https://img.shields.io/badge/Allure-2.46.2-8A2BE2)](https://allurereport.org/)

## Overview

**OnlineStore** is a UI test automation project for the [Mage-OS Demo Store](https://demo.mage-os.org/). It demonstrates automated testing of typical e-commerce customer journeys using Java, Selenide, JUnit 5, and the Page Object Model (POM).

The framework is structured to keep browser interaction and page-specific behavior in Page Objects while test scenarios and their assertions remain in test classes.

## Application Under Test

- **Website:** https://demo.mage-os.org/
- **Application:** Mage-OS Demo Store
- **Test scope:** customer authentication, account registration, product selection, shopping cart operations, and checkout-related UI flows.

> The demo application is an external environment. Its availability, data, and behavior may change independently of this test project.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Gradle Wrapper 8.14.3 | Build and dependency management |
| Selenide 7.19.1 | Browser UI automation |
| Selenium 4.51.0 | WebDriver implementation used by Selenide |
| JUnit Jupiter 5.11.4 | Test framework and lifecycle management |
| Allure Gradle Plugin 4.3.0 | Allure report generation integration |
| Allure Report 2.46.2 | Test reporting |
| Allure Selenide 2.35.6 | Selenide actions and browser attachments in Allure |
| SLF4J 2.0.17 / Logback 1.5.18 | Logging |
| Apache Commons Math 3.5 | Supporting utilities |

## Project Structure

The project follows the Page Object Model. The main source areas are:

```text
OnlineStore/
├── gradle/                 # Gradle Wrapper configuration
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/      # Page Objects and page-level actions
│       │   ├── tests/      # JUnit 5 test scenarios and assertions
│       │   └── ...         # Test support, extensions and utilities
│       └── resources/      # Test resources
├── build.gradle            # Plugins and dependencies
├── settings.gradle         # Gradle project settings
├── gradlew                 # Gradle Wrapper (Linux/macOS)
├── gradlew.bat             # Gradle Wrapper (Windows)
└── README.md
```

Package and class names may evolve as the framework is refactored.

## Test Coverage

The current test suite covers key UI areas of the demo store, including:

- **Login:** required-field validation and login form behavior.
- **Customer registration:** creation of a customer account and verification of the resulting account page.
- **Registered customer flows:** authentication and account-related checks.
- **Demo customer flows:** sign-in with the demo customer and product/cart interactions.
- **Product catalog:** navigation through product categories and selection of products.
- **Shopping cart:** adding products and checking the corresponding cart feedback.
- **Checkout:** checkout-related scenarios are being developed and expanded incrementally.

The suite is a work in progress; the list describes implemented areas and ongoing coverage, not a claim that every end-to-end purchase path is fully automated.

## Prerequisites

- Java Development Kit (JDK) 21.
- Git.
- Internet access to reach the demo store and download Gradle dependencies.
- Google Chrome installed. Selenide is configured to run Chrome in the current project setup.

Check the Java installation:

```bash
java -version
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Andrey7Shulga/OnlineStore.git
cd OnlineStore
```

### 2. Run the test suite

On Linux/macOS:

```bash
./gradlew clean test
```

On Windows:

```bat
gradlew.bat clean test
```

The Gradle Wrapper downloads the configured Gradle distribution automatically if it is not already available locally.

## Running Tests

Run all tests:

```bash
./gradlew test
```

Run a specific test class (replace the example with an existing fully qualified class name):

```bash
./gradlew test --tests "*LoginPageTest"
```

Run a single test method:

```bash
./gradlew test --tests "fully.qualified.TestClass.testMethod"
```

For a clean test execution:

```bash
./gradlew clean test
```

## Allure Reports

The project is integrated with Allure for test result visualization.

Generate the Allure HTML report after running tests:

```bash
./gradlew allureReport
```

The generated report is available at:

```text
build/reports/allure-report/allureReport/index.html
```

Depending on the local Allure Gradle Plugin setup, the report can also be opened with:

```bash
./gradlew allureServe
```

Test result data is written to the Gradle build directory (under `build/allure-results`). The report should be regenerated after a new test run to display the latest results.

## Framework Design

- **Page Object Model:** page-specific locators and user-facing page actions are encapsulated in Page Objects.
- **Separation of concerns:** test classes own test scenarios and assertions; Page Objects provide interaction methods and state accessors.
- **JUnit 5:** tests use Jupiter annotations and assertions, with shared setup/teardown handled by the base test infrastructure.
- **Selenide:** provides concise element interaction, condition-based waits, and browser management.
- **Allure:** supports readable test reports and, when the listener is enabled, browser interaction attachments such as screenshots and page source.

## Notes

- Tests interact with a public demo environment; test data and application state may be reset or modified by other users.
- Some scenarios may depend on the availability of demo customer credentials or preconfigured demo data.
- UI changes in the external application may require locator or test updates.
- Do not commit personal credentials, access tokens, or other secrets to the repository.

## Author

**Andrey Shulga**

- GitHub: [Andrey7Shulga](https://github.com/Andrey7Shulga)
- Repository: [OnlineStore](https://github.com/Andrey7Shulga/OnlineStore)
