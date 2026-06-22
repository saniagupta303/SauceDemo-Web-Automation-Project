package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    WebDriver driver;

    //Locators
    private By addBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private By addFleeceJacket = By.id("add-to-cart-sauce-labs-fleece-jacket");
    private By removeBikeLight = By.id("remove-sauce-labs-bike-light");
    private By removeFleeceJacket = By.id("remove-sauce-labs-fleece-jacket");

    //Initialize WebDriver
    public InventoryPage(WebDriver driver) {
    	
        this.driver = driver;
    }

    //Initialize Add Single Product Method
    public void addSingleProduct() {
    	
        driver.findElement(addBikeLight).click();
    }

    //Initialize Add Multiple Product Method
    public void addMultipleProduct() {
    	
        driver.findElement(addBikeLight).click();
        driver.findElement(addFleeceJacket).click();
    }

    //Initialize Remove Single Product
    public void removeSingleProduct() {
    	
        driver.findElement(removeBikeLight).click();
    }

    //Initialize Remove Multiple Product
    public void removeMultipleProduct() {
    	
        driver.findElement(removeBikeLight).click();
        driver.findElement(removeFleeceJacket).click();
    }
}