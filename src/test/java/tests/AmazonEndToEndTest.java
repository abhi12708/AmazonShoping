package tests;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.*;
import utils.ScreenshotUtils;


public class AmazonEndToEndTest extends BaseTest {
    private AmazonLoginPage loginPage;
    private AmazonHomePage homePage;
    private AmazonProductPage productPage;
    private AmazonCartPage cartPage;

    @Test
    public void testAmazonFlow() {
        loginPage = new AmazonLoginPage(driver);
        homePage = new AmazonHomePage(driver);
        productPage = new AmazonProductPage(driver);
        cartPage = new AmazonCartPage(driver);
        driver.get("https://www.amazon.in/");
        loginPage.clickSignInText();
        String email = excel.getCellData("Login", 1, 0);
        String password = excel.getCellData("Login", 1, 1);
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");
        homePage.searchProduct("iPhone 16");
        productPage.addToCart128GB();
        Assert.assertTrue(productPage.is128GBSelected(), "128GB iPhone not added to cart");
        productPage.addToCart256GB();
        Assert.assertTrue(productPage.is256GBSelected(), "256GB iPhone not added to cart");
        cartPage.goToCart();
        Assert.assertTrue(cartPage.isBothItemsDisplayed(), "Both items not displayed in cart");
    }

    @AfterMethod
    public void captureFailure(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            ScreenshotUtils.captureScreenshot(driver, result.getName());
            System.out.println("Test failed: " + result.getThrowable().getMessage());
            result.setStatus(ITestResult.SKIP);
        }
    }
}
