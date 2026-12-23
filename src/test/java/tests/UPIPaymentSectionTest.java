package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class UPIPaymentSectionTest {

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
    public void verifyUPISectionVisibility() {

        driver.findElement(By.cssSelector(
                "input[name='paymentMethod'][value='UPI']")).click();

        Assert.assertTrue(
                driver.findElement(By.id("upiSection")).isDisplayed(),
                "UPI section should be visible.");

        Assert.assertFalse(
                driver.findElement(By.id("cardSection")).isDisplayed(),
                "Card section should be hidden.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}