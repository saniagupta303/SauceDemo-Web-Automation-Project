# SauceDemo Web Automation Project

## Overview
This project is a web automation testing suite built for the **SauceDemo** e-commerce demo application. It uses the **Page Object Model (POM)** design pattern to automate key end-to-end user flows such as Login Page, Inventory Page, Cart Page, Information Page and Checkout Page. The framework is designed to be modular, maintainable and easy to extend with additional test scenarios.

## Tech Stack
- **Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Testing Framework:** JUnit
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA
- **Design Pattern:** Page Object Model (POM)

## Features Automated
- **Login** 
  - Username
  - Password
- **Inventory**
  - Add Single Product
  - Add Multiple Product
  - Remove Single Product
  - Remove Multiple Product
- **Cart**
  - Verify Count of Product in Cart
  - Continue Shopping Button
  - Checkout Button
- **Your Information (Checkout Step One)**
  - First Name Field
  - Last Name Field
  - Postal Code Field
  - Continue Button
  - Cancel Button

## Prerequisites
Before running this project, ensure you have the following installed:
- Java Development Kit (JDK) 8 or above
- Maven
- IntelliJ IDEA (or any preferred IDE)
- Google Chrome (or preferred browser)
- Compatible WebDriver (e.g., ChromeDriver)
- Internet connection to access https://www.saucedemo.com

## Project Structure
```
SauceDemo-AutomationProject/
├── .idea/
├── .metadata/
├── saucedemo-selenium/
│   ├── .settings/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   ├── base/
│   │   │   │   │   └── BaseTest.java
│   │   │   │   └── pages/
│   │   │   │       ├── CartPage.java
│   │   │   │       ├── CheckoutPage.java
│   │   │   │       ├── InventoryPage.java
│   │   │   │       ├── LoginPage.java
│   │   │   │       └── YourInformationPage.java
│   │   │   └── resources/
│   │   └── test/
│   │       ├── java/
│   │       │   └── tests/
│   │       │       ├── CartTest.java
│   │       │       ├── CheckoutTest.java
│   │       │       ├── InventoryTest.java
│   │       │       ├── LoginTest.java
│   │       │       └── YourInformationTest.java
│   │       └── resources/
│   │           └── screenshots/
│   │               ├── 1_Success_LoginTestFlow_...
│   │               ├── 2_Success_InventoryTestFlow_AddSingle...
│   │               └── 3_Success_InventoryTestFlow_Remove...
```

## Test Scenarios
1. Verify user can login successfully with valid credentials.
2. Verify user can add a single product to the cart from the Inventory Page.
3. Verify user can add multiple product to the cart from the Inventory Page.
4. Verify user can remove a single product from the cart.
5. Verify user can remove multiple product from the cart.
6. Verify the cart display the correct count of product.
7. Verify the continue shopping button navigates back to the Inventory Page.
8. Verify the checkout button navigates to the Your Information Page.
9. Verify user can enter First Name, Last Name and Postal Code on the Your Information Page.
10. Verify the continue button proceeds to the next checkout step.
11. Verify the cancel button returns the user to the Cart Page.

## Test Cases

| Test Case Title | Description |
|---|---|
| Login | Verifies that a user can successfully login to the SauceDemo Application using valid credentials. |
| Add Single Product | Verifies that a single product (e.g., Bike Light) can be added to the cart from the Inventory Page. |
| Add Multiple Product | Verifies that multiple product (e.g., Bike Light and Fleece Jacket) can be added to the cart from the Inventory Page. |
| Remove Single Product | Verifies that a single product (e.g., Bike Light) can be removed from the cart. |
| Remove Multiple Product | Verifies that multiple product (e.g., Bike Light and Fleece Jacket) can be removed from the cart. |
| Cart Product Count | Verifies that the cart icon/badge correctly reflects the number of product added. |
| Continue Shopping Button | Verifies that clicking the Continue Shopping button on the Cart Page navigates the user back to the Inventory Page. |
| Checkout Button | Verifies that clicking the Checkout button on the Cart Page navigates the user to the Your Information Page. |
| Your Information Field | Verifies that the First Name, Last Name and Postal Code Fields on the Your Information Page accept and retain valid input. |
| Continue Button | Verifies that clicking the Continue button after entering valid details proceeds to the next checkout step. |
| Cancel Button Test | Verifies that clicking the Cancel button on the Your Information page returns the user to the Cart page. |

## How to Run
1. Clone or download the repository to your local machine.
2. Open the project in IntelliJ IDEA (or your preferred IDE).
3. Ensure Maven dependencies are downloaded (right-click `pom.xml` → **Maven → Reload Project**).
4. Verify that the correct WebDriver (e.g., ChromeDriver) is configured and accessible in your system PATH, or update the path in `BaseTest.java`.
5. Navigate to `src/test/java/tests`.
6. Right-click on a specific test class (e.g., `LoginTest.java`) and select **Run** or right-click the `tests` package to run all test classes together.
7. View test execution results in the IDE console and check `src/test/resources/screenshots` for captured screenshots of test runs.

## Important Points
- The framework follows the **Page Object Model (POM)**, keeping locators and page actions separate from test logic for better maintainability.
- `BaseTest.java` handles common setup and teardown logic (e.g., WebDriver initialization and browser quit) shared across all test classes.
- Screenshots are automatically captured during test execution and saved under `src/test/resources/screenshots` for verification and debugging purposes.
- Test data used (such as login credentials and product names) is based on the standard SauceDemo demo application and may need adjustment if the target application changes.
- This project is intended for learning, practice and demonstration purposes using the publicly available SauceDemo test site.

## License
This project is open-source and available for personal learning and educational use.

## Author
**Sania Gupta**
