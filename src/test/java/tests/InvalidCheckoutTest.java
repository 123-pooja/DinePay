package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Path;

public class InvalidCheckoutTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', JSON.stringify([" +
                        "{name:'Chicken Biryani', price:220, quantity:1, image:'images/chicken biryani.jpg'}]));"
        );

        driver.get(Path.of("frontend", "checkout.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyEmptyCheckoutValidation() {

        driver.findElement(
                By.cssSelector("#checkoutForm button[type='submit']")
        ).click();

        boolean formIsInvalid = (Boolean)
                ((JavascriptExecutor) driver).executeScript(
                        "return !document.getElementById('checkoutForm').checkValidity();"
                );

        Assert.assertTrue(
                formIsInvalid,
                "Empty checkout form should not be accepted!"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("checkout.html"),
                "Invalid checkout unexpectedly navigated to another page!"
        );

        System.out.println("Empty checkout validation test passed!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}