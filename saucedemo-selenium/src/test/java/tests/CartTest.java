package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CartTest extends BaseTest {

	//Initialize Login Page, Inventory Page & Cart Page
    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;

    //Initialize SetUp Method
    @BeforeAll
    void setUp() {

        //Match Chrome Browser Version
    	WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        
        //Disable Chrome Browser Popup Messsage
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));

        options.addArguments("--disable-notifications");
        
        options.addArguments("--disable-save-password-bubble");

        //SetUp WebDriver
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    //Initialize Navigate to Cart Testflow Method
    @Test
    void navigateToCartTestFlow() {

        try {
        	
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
            
            //Login Credentials
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLogin();

            wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));

            //Call Inventory & Cart Page
            inventoryPage = new InventoryPage(driver);
            cartPage = new CartPage(driver);
            
            //Add Single Product
            //inventoryPage.addSingleProduct();
            //takeScreenshot("2_Success_InventoryTestFlow_AddSingleProduct");

            //Add Multiple Product
            inventoryPage.addMultipleProduct();
            takeScreenshot("4_Success_InventoryTestFlow_AddMultipleProduct");

            //Validate Cart Page Count
            //assertEquals(1, cartPage.getCartBadgeCount());
            assertEquals(2, cartPage.getCartBadgeCount());
            takeScreenshot("6_Success_ValidateCountForProduct");

            //Navigate to Cart Page
            cartPage.navigateToCartPage();
            wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/cart.html"));
            takeScreenshot("7_Success_NavigateToCartTestFlow");
            
            //Continue Shopping
            //cartPage.clickContinueShopping();
            //wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
            //takeScreenshot("7.1_Success_NavigateToCartTestFlow_ContinueBtn");
            
            //Click Checkout
            cartPage.clickCheckout();
            wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/checkout-step-one.html"));
            takeScreenshot("7.2_Success_NavigateToCartTestFlow_CheckoutBtn");
        } 
        catch (Throwable e) {
        	
            takeScreenshot("Fail_NavigateToCartTestFlow");
            
            throw e;
        }
    }

    //WebDriver Exit
    @AfterAll
    void tearDown() {
        if (driver != null) {
        	
            driver.quit();
        }
    }   
}