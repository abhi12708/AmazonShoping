package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ExcelUtils;
import java.io.IOException;

public class BaseTest {
    protected WebDriver driver;
    protected ExcelUtils excel;

    @BeforeClass
    public void setUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        excel = new ExcelUtils("testdata/TestData.xlsx");
    }

    @AfterClass
    public void tearDown() throws IOException {
        excel.close();
        driver.quit();
    }
}
