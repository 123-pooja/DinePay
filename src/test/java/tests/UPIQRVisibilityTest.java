package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class UPIQRVisibilityTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html").toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', JSON.stringify([" +
                        "{name:'Chicken Biryani',price:220,quantity:1}]))"
        );

        driver.get(Path.of("frontend", "payment.html").toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyUPIQRCodeVisibility() {
        driver.findElement(
                By.cssSelector("input[name='paymentMethod'][value='UPI']")
        ).click();

        WebElement qrCode = driver.findElement(
                By.cssSelector("#upiSection img")
        );

        Assert.assertTrue(qrCode.isDisplayed());
        Assert.assertTrue(
                driver.findElement(By.id("upiSection"))
                        .getText().contains("dinepay.demo@upi")
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}