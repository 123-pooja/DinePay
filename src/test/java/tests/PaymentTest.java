package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Path;

public class PaymentTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String home = Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString();

        driver.get(home);

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', JSON.stringify([" +
                        "{name:'Chicken Biryani', price:220, quantity:1, image:'images/chicken biryani.jpg'}]));"
        );

        String payment = Path.of("frontend", "payment.html")
                .toAbsolutePath().toUri().toString();

        driver.get(payment);
    }

    @Test
    public void verifySuccessfulPayment() {

        driver.findElement(
                By.cssSelector("input[name='paymentMethod'][value='UPI']")
        ).click();

        driver.findElement(
                By.cssSelector("#paymentForm button[type='submit']")
        ).click();

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("verify-payment.html"),
                "OTP verification page did not open!"
        );

        driver.findElement(By.id("otp")).sendKeys("123456");

        driver.findElement(
                By.cssSelector("#verifyForm button[type='submit']")
        ).click();

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("payment-result.html"),
                "Payment result page did not open!"
        );

        Assert.assertEquals(
                driver.findElement(By.id("resultTitle")).getText(),
                "Payment Successful!"
        );

        System.out.println("Successful payment test passed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}