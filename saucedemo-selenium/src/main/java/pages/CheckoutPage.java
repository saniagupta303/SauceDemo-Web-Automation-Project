package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    //Locators
    private By cancelBtn = By.id("cancel");
    private By finishBtn = By.id("finish");
    private By completeHeader = By.className("complete-header"); 

    //Initialize WebDriver Method
    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
    }

    //Initialize Click Finish Method
    public void clickFinish() {

        driver.findElement(finishBtn).click();
    }

    //Initialize Click Cancel Method
    public void clickCancel() {

        driver.findElement(cancelBtn).click();
    }

    //Initialize Get Complete Message Method
    public String getCompleteMessage() {

        return driver.findElement(completeHeader).getText();
    }
}