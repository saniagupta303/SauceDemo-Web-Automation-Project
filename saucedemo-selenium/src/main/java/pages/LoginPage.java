package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    //Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    //Initialize WebDriver
    public LoginPage(WebDriver driver) {
    	
        this.driver = driver;
    }

    //Initialize Enter User Name Method
    public void enterUsername(String username) {
    	
        driver.findElement(usernameField).sendKeys(username);
    }

    //Initialize Enter Password Method
    public void enterPassword(String password) {
    	
        driver.findElement(passwordField).sendKeys(password);
    }

    //Initialize Enter Click Login Method
    public void clickLogin() {
    	
        driver.findElement(loginButton).click();
    }
}