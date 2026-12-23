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

public class CheckoutRequiredFieldTest {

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
    public void verifyRequiredCheckoutFields() {

        driver.findElement(By.cssSelector(
                "#checkoutForm button[type='submit']"
        )).click();

        Boolean formInvalid = (Boolean)
                ((JavascriptExecutor) driver).executeScript(
                        "return !document.getElementById('checkoutForm').checkValidity();"
                );

        Assert.assertTrue(
                formInvalid,
                "Checkout should require mandatory customer details."
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout.html"),
                "Checkout should not proceed with empty fields."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}