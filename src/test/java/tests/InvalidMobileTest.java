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

public class InvalidMobileTest {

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

        driver.get(Path.of("frontend", "checkout.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyInvalidMobileNumber() {

        driver.findElement(By.id("customerName"))
                .sendKeys("Demo User");

        driver.findElement(By.id("mobile"))
                .sendKeys("987654321");

        driver.findElement(By.id("email"))
                .sendKeys("demo@example.com");

        driver.findElement(By.id("address"))
                .sendKeys("Demo Street");

        driver.findElement(By.id("city"))
                .sendKeys("Hyderabad");

        driver.findElement(By.id("pincode"))
                .sendKeys("500001");

        Boolean mobileInvalid = (Boolean)
                ((JavascriptExecutor) driver).executeScript(
                        "return !document.getElementById('mobile').checkValidity();"
                );

        Assert.assertTrue(
                mobileInvalid,
                "A 9-digit mobile number should be invalid."
        );

        driver.findElement(By.cssSelector(
                "#checkoutForm button[type='submit']"
        )).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout.html"),
                "Checkout should not proceed with an invalid mobile number."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}