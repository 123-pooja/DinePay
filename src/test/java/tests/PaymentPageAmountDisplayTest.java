package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class PaymentPageAmountDisplayTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', JSON.stringify([" +
                        "{name:'Chicken Biryani',price:220,quantity:1}," +
                        "{name:'Classic Burger',price:150,quantity:2}]));"
        );

        driver.get(Path.of("frontend", "payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyPaymentAmount() {
        String amount = driver.findElement(
                By.id("paymentAmount")).getText();

        Assert.assertTrue(amount.contains("520"),
                "Payment page should display ₹520.");

        System.out.println("Payment amount: ₹" + amount);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}