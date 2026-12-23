package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class InvalidBankSelectionTest {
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
    public void verifyBankSelectionRequired() {
        driver.findElement(By.cssSelector(
                "input[name='paymentMethod'][value='Net Banking']"
        )).click();

        driver.findElement(By.id("continuePayment")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("payment.html"),
                "Payment should not continue without selecting a bank."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}