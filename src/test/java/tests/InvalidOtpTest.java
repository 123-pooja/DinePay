package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Path;

public class InvalidOtpTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayPayment', JSON.stringify({" +
                        "amount:220, method:'UPI', status:'PENDING'}));"
        );

        driver.get(Path.of("frontend", "verify-payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyInvalidOtpFormat() {

        driver.findElement(By.id("otp")).sendKeys("12345");

        driver.findElement(
                By.cssSelector("#verifyForm button[type='submit']")
        ).click();

        boolean otpIsInvalid = (Boolean)
                ((JavascriptExecutor) driver).executeScript(
                        "return !document.getElementById('otp').checkValidity();"
                );

        Assert.assertTrue(
                otpIsInvalid,
                "Five-digit OTP should be rejected!"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("verify-payment.html"),
                "Invalid OTP unexpectedly proceeded to payment result!"
        );

        System.out.println("Invalid OTP format test passed!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}