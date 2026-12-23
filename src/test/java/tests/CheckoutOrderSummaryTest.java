package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Path;
import java.time.Duration;

public class CheckoutOrderSummaryTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(
                Path.of("frontend", "index.html")
                        .toAbsolutePath().toUri().toString()
        );

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', JSON.stringify([" +
                        "{name:'Chicken Biryani',price:220,quantity:1}," +
                        "{name:'Classic Burger',price:150,quantity:2}" +
                        "]));"
        );

        driver.get(
                Path.of("frontend", "checkout.html")
                        .toAbsolutePath().toUri().toString()
        );
    }

    @Test
    public void verifyCheckoutOrderSummary() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        wait.until(d ->
                !d.findElement(By.id("checkoutAmount"))
                        .getText().trim().equals("0")
        );

        String items = driver.findElement(
                By.id("checkoutItems")
        ).getText();

        String amount = driver.findElement(
                By.id("checkoutAmount")
        ).getText();

        Assert.assertEquals(items, "3",
                "Total item quantity should be 3.");

        Assert.assertEquals(amount, "520",
                "Checkout total amount should be 520.");

        System.out.println("Checkout items: " + items);
        System.out.println("Checkout amount: ₹" + amount);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}