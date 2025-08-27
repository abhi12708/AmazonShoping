package pages;

import locators.AmazonLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonLoginPage {
    private WebDriver driver;

    public AmazonLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSignInText() {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(AmazonLocators.SIGNIN_TEXT)));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(AmazonLocators.SIGNIN_TEXT))).click();
    }

    public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(AmazonLocators.EMAIL_INPUT)));
        driver.findElement(By.xpath(AmazonLocators.EMAIL_INPUT)).sendKeys(email);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(AmazonLocators.CONTINUE_BTN)));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(AmazonLocators.CONTINUE_BTN))).click();
    }

    public void enterPassword(String password) {
        driver.findElement(By.xpath(AmazonLocators.PASSWORD_INPUT)).sendKeys(password);
        driver.findElement(By.xpath(AmazonLocators.SIGNIN_BTN)).click();
       
    }

    public boolean isLoginSuccessful() {
        return driver.findElements(By.xpath(AmazonLocators.HELLO_USER)).size() > 0;
    }
}
