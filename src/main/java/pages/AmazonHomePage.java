package pages;

import locators.AmazonLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonHomePage {
    private WebDriver driver;

    public AmazonHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(By.xpath(AmazonLocators.SEARCH_FIELD)).sendKeys(productName + "\n");
    }
}
