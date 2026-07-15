package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Map;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class InventoryTest extends BaseTest {

	//Initialize Login & Inventory Page
    LoginPage loginPage;
    InventoryPage inventoryPage;

    //Initialize SetUp Method
    @BeforeAll
    void setUp() {

    	//Matching Chrome Browser Version
    	WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        //Disable Chrome Browser Popup Messsage
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));

        options.addArguments("--disable-notifications");
        
        options.addArguments("--disable-infobars");
        
        options.addArguments("--disable-save-password-bubble");

        //SetUp WebDriver
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    //Initialize Inventory Testflow Method
    @Test
    void inventoryTestFlow() {

        try {
        	
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));

            //Login Credentials
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLogin();

            wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));

            //Call Inventory Page
            inventoryPage = new InventoryPage(driver);

            //Add Single Product
            //inventoryPage.addSingleProduct();
            //takeScreenshot("2_Success_InventoryTestFlow_AddSingleProduct");

            //Add Multiple Product
            inventoryPage.addMultipleProduct();
            takeScreenshot("4_Success_InventoryTestFlow_AddMultipleProduct");

            //Remove Single Product
            //inventoryPage.removeSingleProduct();
            //takeScreenshot("3_Success_InventoryTestFlow_RemoveSingleProduct");

            //Remove Multiple Product
            //inventoryPage.removeMultipleProduct();
            //takeScreenshot("5_Success_InventoryTestFlow_RemoveMultipleProduct");

        } 
        catch (Throwable e) {
        	
            takeScreenshot("Fail_InventoryTestFlow");
            
            throw e;
        }
    }

    
    //Exit WebDriver
    @AfterAll
    void tearDown() {
        if (driver != null) {
        	
            driver.quit();
        }
    }
}