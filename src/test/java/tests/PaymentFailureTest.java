package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class PaymentFailureTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String homePage = Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString();

        driver.get(homePage);

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', " +
                        "JSON.stringify([{name:'Chicken Biryani'," +
                        "price:220,quantity:1}]))"
        );

        driver.get(Path.of("frontend", "payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyFailedPayment() {

        // Select Debit Card
        driver.findElement(
                By.cssSelector(
                        "input[name='paymentMethod'][value='Debit Card']"
                )
        ).click();

        // Enter demo card details
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "document.getElementById('cardName').value = 'Demo User';" +
                        "document.getElementById('cardNumber').value = '1234567890123456';" +
                        "document.getElementById('expiry').value = '2030-12';" +
                        "document.getElementById('cvv').value = '123';"
        );

        // Check form validity
        Boolean valid = (Boolean) js.executeScript(
                "return document.getElementById('paymentForm').checkValidity();"
        );

        Assert.assertTrue(valid, "Payment form contains invalid or missing fields.");

        // Submit payment
        driver.findElement(By.id("continuePayment")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("verify-payment.html"),
                "OTP verification page did not open! Current URL: "
                        + driver.getCurrentUrl()
        );

        // Enter incorrect OTP
        driver.findElement(By.id("otp")).sendKeys("654321");

        driver.findElement(
                By.cssSelector("#verifyForm button[type='submit']")
        ).click();

        // Verify failure page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("payment-result.html"),
                "Payment result page did not open!"
        );

        String result = driver.findElement(By.id("resultTitle"))
                .getText();

        Assert.assertEquals(result, "Payment Failed!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}