package pages;

import locators.AmazonLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonProductPage {
    private WebDriver driver;

    public AmazonProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart128GB() {
        driver.findElement(By.xpath(AmazonLocators.ADD_TO_CART_128)).click();
    }

    public boolean is128GBSelected() {
        return driver.findElements(By.xpath(AmazonLocators.CART_ITEM_128)).size() > 0;
    }

    public void addToCart256GB() {
        driver.findElement(By.xpath(AmazonLocators.ADD_TO_CART_256)).click();
    }

    public boolean is256GBSelected() {
        return driver.findElements(By.xpath(AmazonLocators.CART_ITEM_256)).size() > 0;
    }
}
