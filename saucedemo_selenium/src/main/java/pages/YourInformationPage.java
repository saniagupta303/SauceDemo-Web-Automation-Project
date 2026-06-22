package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class YourInformationPage {

    WebDriver driver;

    //Locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By cancelBtn = By.id("cancel");

    //Initialize WebDriver Method
    public YourInformationPage(WebDriver driver) {
    	
        this.driver = driver;
    }

    //Initialize Enter First Name Method
    public void enterFirstName(String firstName) {
    	
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    //Initialize Enter Last Name Method
    public void enterLastName(String lastName) {
    	
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    //Initialize Enter Postal Code Method
    public void enterPostalCode(String postalCode) {
    	
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    //Initialize Fill Your Information Method
    public void fillYourInformation(String firstName, String lastName, String postalCode) {
    	
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    //Initialize Click Continue Method
    public void clickContinue() {
    	
        driver.findElement(continueBtn).click();
    }

    //Initialize Click Cancel Method
    public void clickCancel() {
    	
        driver.findElement(cancelBtn).click();
    }
}