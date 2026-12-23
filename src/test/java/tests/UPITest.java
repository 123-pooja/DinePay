package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class UPITest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String home = Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString();

        driver.get(home);

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart'," +
                        "JSON.stringify([{name:'Chicken Biryani'," +
                        "price:220,quantity:1}]))"
        );

        driver.get(Path.of("frontend", "payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyUPIPayment() {

        driver.findElement(
                By.cssSelector(
                        "input[name='paymentMethod'][value='UPI']"
                )
        ).click();

        WebElement qrCode = driver.findElement(
                By.cssSelector("#upiSection img")
        );

        Assert.assertTrue(qrCode.isDisplayed(),
                "UPI QR code is not displayed.");

        Assert.assertTrue(
                driver.findElement(By.id("upiSection"))
                        .getText().contains("dinepay.demo@upi"),
                "Demo UPI ID is missing."
        );

        driver.findElement(By.id("continuePayment")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("verify-payment.html"),
                "OTP page did not open."
        );

        driver.findElement(By.id("otp")).sendKeys("123456");

        driver.findElement(
                By.cssSelector("#verifyForm button[type='submit']")
        ).click();

        Assert.assertEquals(
                driver.findElement(By.id("resultTitle")).getText(),
                "Payment Successful!"
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}