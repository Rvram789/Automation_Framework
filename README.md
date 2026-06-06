# Selenium TestNG E-Commerce Automation Framework

This project is a from-scratch Selenium WebDriver automation framework built with Java, TestNG, and Maven. It demonstrates maintainable Page Object Model coverage for an e-commerce application, including product discovery, cart management, checkout, data-driven validation, reporting, screenshots, and cross-browser execution.

## Tech Stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- WebDriverManager
- Extent Reports
- JSON and CSV test data

## Framework Structure

```text
src/test/java/com/ecommerce
├── base          # Test setup and teardown
├── config        # Config loading with system property overrides
├── constants     # Shared framework paths
├── data          # TestNG data providers
├── driver        # Browser factory and ThreadLocal driver manager
├── listeners     # TestNG listener for reports and screenshots
├── pages         # Page Object Model classes
├── reports       # Extent report manager
├── tests         # E-commerce test classes
└── utils         # Waits, screenshots, CSV, JSON helpers
```

## Automated User Journeys

- Product discovery and price validation
- Product sorting by name and price
- Add product to cart
- Add multiple products and remove one
- Continue shopping from cart
- Complete checkout using data-driven scenarios

The sample implementation targets `https://www.saucedemo.com`. To run against your own e-commerce application, update `src/test/resources/config/config.properties` and replace locators in the Page Object classes.

## Run Tests

Run the default regression suite:

```bash
mvn clean test
```

Run a specific browser:

```bash
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
```

Run headless:

```bash
mvn clean test -Dheadless=true
```

Run the cross-browser suite:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng-cross-browser.xml
```

Run a specific TestNG group:

```bash
mvn clean test -Dgroups=smoke
mvn clean test -Dgroups=regression
```

## Data-Driven Testing

Test data is stored under `src/test/resources/testdata`.

- `products.json` drives product discovery and price validation.
- `users.json` is ready for user-configuration scenarios.
- `checkout.csv` drives multiple checkout combinations.

Add rows to these files to scale the suite toward 50+ data-driven scenarios without changing test logic.

## Reports and Screenshots

- Extent reports are generated under `reports/`.
- Failure screenshots are generated under `screenshots/`.
- Screenshot capture can be disabled in `config.properties`.

## Scaling to 40+ Test Cases

Recommended next modules:

- Login positive and negative scenarios
- Product details validation
- Search/filter combinations for your actual application
- Cart quantity updates
- Promo code validation
- Shipping method selection
- Payment method validation
- Order confirmation and order history
- Cross-browser smoke suite for Chrome, Firefox, and Edge

Keep new scenarios thin: put browser interactions in Page Objects, test data in resource files, and assertions in test classes.
