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

public class DebitCardTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart'," +
                        "JSON.stringify([{name:'Chicken Biryani'," +
                        "price:220,quantity:1}]))"
        );

        driver.get(Path.of("frontend", "payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyInvalidDebitCard() {

        driver.findElement(
                By.cssSelector(
                        "input[name='paymentMethod'][value='Debit Card']"
                )
        ).click();

        driver.findElement(By.id("cardName"))
                .sendKeys("Demo User");

        driver.findElement(By.id("cardNumber"))
                .sendKeys("12345");

        driver.findElement(By.id("expiry"))
                .sendKeys("2030-12");

        driver.findElement(By.id("cvv"))
                .sendKeys("123");

        driver.findElement(By.id("continuePayment")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("payment.html"),
                "Invalid card should not proceed to OTP."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}