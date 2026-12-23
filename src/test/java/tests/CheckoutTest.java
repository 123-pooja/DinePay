package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Path;

public class CheckoutTest {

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

        String checkout = Path.of("frontend", "checkout.html")
                .toAbsolutePath().toUri().toString();

        driver.get(checkout);
    }

    @Test
    public void verifyCheckoutSubmission() {

        driver.findElement(By.id("customerName"))
                .sendKeys("John");

        driver.findElement(By.id("mobile"))
                .sendKeys("9876543210");

        driver.findElement(By.id("email"))
                .sendKeys("john@example.com");

        driver.findElement(By.id("address"))
                .sendKeys("123 Main Street");

        driver.findElement(By.id("city"))
                .sendKeys("Hyderabad");

        driver.findElement(By.id("pincode"))
                .sendKeys("500001");

        Assert.assertEquals(
                driver.findElement(By.id("checkoutAmount")).getText(),
                "220"
        );

        driver.findElement(
                By.cssSelector("#checkoutForm button[type='submit']")
        ).click();

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("payment.html"),
                "Checkout did not navigate to payment page!"
        );

        System.out.println("Checkout test passed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}