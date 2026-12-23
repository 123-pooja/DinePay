package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class OTPFieldValidationTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayPayment', JSON.stringify({" +
                        "amount:520," +
                        "method:'UPI'," +
                        "status:'PENDING'" +
                        "}));"
        );

        driver.get(Path.of("frontend", "verify-payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyOTPFieldValidationAttributes() {

        WebElement otp = driver.findElement(By.id("otp"));

        Assert.assertTrue(
                otp.getAttribute("required") != null,
                "OTP field should be required.");

        Assert.assertEquals(
                otp.getAttribute("maxlength"), "6",
                "OTP should accept a maximum of 6 characters.");

        Assert.assertEquals(
                otp.getAttribute("pattern"), "[0-9]{6}",
                "OTP should accept exactly six digits.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}