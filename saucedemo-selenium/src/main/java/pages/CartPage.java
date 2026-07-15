package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    //Locators
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By continueShoppingBtn = By.id("continue-shopping");
    private By checkoutBtn = By.id("checkout");

    //Initialize WebDriver
    public CartPage(WebDriver driver) {
    	
        this.driver = driver;
    }

    //Initialize Navigate to Cart Page Method
    public void navigateToCartPage() {
    	
        driver.findElement(cartIcon).click();
    }

    //Initialize Get Cart Badge Count Method
    public int getCartBadgeCount() {
    	
        return Integer.parseInt(driver.findElement(cartBadge).getText());
    }
    
    //Initialize Click Continue Shopping Method
    public void clickContinueShopping() {
    	
        driver.findElement(continueShoppingBtn).click();
    }

    //Initialize Click Checkout Method
    public void clickCheckout() {
    	
        driver.findElement(checkoutBtn).click();
    }
}