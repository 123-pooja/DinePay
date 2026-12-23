package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class BankLoginPageTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html").toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayPayment', JSON.stringify({" +
                        "amount:220,method:'Net Banking',status:'PENDING'," +
                        "bank:'SBI',transactionId:null}))"
        );

        driver.get(Path.of("frontend", "bank-login.html").toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyBankLoginPageDetails() {
        Assert.assertEquals(
                driver.findElement(By.id("selectedBank")).getText(),
                "SBI"
        );

        Assert.assertEquals(
                driver.findElement(By.id("bankAmount")).getText(),
                "₹220"
        );

        Assert.assertTrue(
                driver.findElement(By.id("bankLoginForm")).isDisplayed()
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}