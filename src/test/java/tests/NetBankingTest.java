package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class NetBankingTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String homePage = Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString();

        driver.get(homePage);

        driver.manage().deleteAllCookies();

        driver.get(homePage);

        driver.navigate().refresh();

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        // Prepare demo cart
        driver.get(homePage);

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "localStorage.setItem('dinePayCart', " +
                                "JSON.stringify([{name:'Chicken Biryani'," +
                                "price:220,quantity:1}]))"
                );

        driver.get(Path.of("frontend", "payment.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyNetBankingPaymentFlow() {

        // Select Net Banking
        driver.findElement(
                By.cssSelector("input[name='paymentMethod'][value='Net Banking']")
        ).click();

        // Select bank
        Select bank = new Select(
                driver.findElement(By.id("bankName"))
        );

        bank.selectByValue("SBI");

        // Continue to bank login
        driver.findElement(By.id("continuePayment")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("bank-login.html"),
                "Bank login page did not open."
        );

        // Enter demo credentials
        driver.findElement(By.id("bankUsername"))
                .sendKeys("demoUser");

        driver.findElement(By.id("bankPassword"))
                .sendKeys("demo123");

        driver.findElement(By.cssSelector(
                "#bankLoginForm button[type='submit']"
        )).click();

        // Verify OTP page opens
        Assert.assertTrue(
                driver.getCurrentUrl().contains("verify-payment.html"),
                "OTP verification page did not open."
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
