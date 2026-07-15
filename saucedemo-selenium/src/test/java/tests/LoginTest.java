package tests;

import base.BaseTest;
import pages.LoginPage;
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
public class LoginTest extends BaseTest {

	//Initialize Login Page
    LoginPage loginPage;

    //Initialize Setup Method
    @BeforeAll
    void setUp() {

        //Matching Chrome Browser Version
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        //Disable Chrome Browser Popup Message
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

    //Initialize Login Testflow Method
    @Test
    void loginTestFlow() {

        try {
        	
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

            //Login Credentials
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLogin();

            wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));

            assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());

            takeScreenshot("1_Success_LoginTestFlow");

        } 
        catch(Throwable e) {

            takeScreenshot("Fail_LoginTestFlow");
            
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