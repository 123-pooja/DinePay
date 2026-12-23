package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class DebitCardPaymentSectionTest {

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
    public void verifyDebitCardSectionVisibility() {

        driver.findElement(By.cssSelector(
                "input[name='paymentMethod'][value='Debit Card']")).click();

        Assert.assertTrue(
                driver.findElement(By.id("cardSection")).isDisplayed(),
                "Debit card section should be visible.");

        Assert.assertTrue(
                driver.findElement(By.id("cardNumber")).isDisplayed(),
                "Card number field should be visible.");

        Assert.assertTrue(
                driver.findElement(By.id("cvv")).isDisplayed(),
                "CVV field should be visible.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}