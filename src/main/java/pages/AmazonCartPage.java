package pages;

import locators.AmazonLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonCartPage {
    private WebDriver driver;

    public AmazonCartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToCart() {
        driver.findElement(By.xpath(AmazonLocators.GO_TO_CART)).click();
    }

    public boolean isBothItemsDisplayed() {
        boolean item128 = driver.findElements(By.xpath(AmazonLocators.CART_ITEM_128)).size() > 0;
        boolean item256 = driver.findElements(By.xpath(AmazonLocators.CART_ITEM_256)).size() > 0;
        return item128 && item256;
    }
}
