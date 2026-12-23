package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class CODTest {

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
    public void verifyCashOnDeliveryOrder() {

        // Select Cash on Delivery
        driver.findElement(
                By.cssSelector("input[name='paymentMethod'][value='COD']")
        ).click();

        // Click Continue
        driver.findElement(By.id("continuePayment")).click();

        // Verify order confirmation page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("payment-result.html"),
                "Order confirmation page did not open."
        );

        // Verify COD confirmation
        String title = driver.findElement(By.id("resultTitle"))
                .getText();

        Assert.assertEquals(
                title,
                "Order Placed Successfully!",
                "COD order was not confirmed."
        );

        String status = driver.findElement(By.id("paymentStatus"))
                .getText();

        Assert.assertEquals(status, "PAY ON DELIVERY");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
