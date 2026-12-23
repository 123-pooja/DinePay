package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class InvalidBankLoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String homePage = Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString();

        driver.get(homePage);

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayPayment', " +
                        "JSON.stringify({" +
                        "amount:220," +
                        "method:'Net Banking'," +
                        "status:'PENDING'," +
                        "bank:'SBI'," +
                        "transactionId:null" +
                        "}))"
        );

        driver.get(Path.of("frontend", "bank-login.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyInvalidBankLogin() {

        // Enter incorrect demo credentials
        driver.findElement(By.id("bankUsername"))
                .sendKeys("wrongUser");

        driver.findElement(By.id("bankPassword"))
                .sendKeys("wrongPassword");

        driver.findElement(By.cssSelector(
                "#bankLoginForm button[type='submit']"
        )).click();

        // Check the error alert
        String alertMessage = driver.switchTo()
                .alert()
                .getText();

        Assert.assertEquals(
                alertMessage,
                "Invalid demo banking credentials. Please try again."
        );

        driver.switchTo().alert().accept();

        // User should remain on bank login page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("bank-login.html"),
                "Invalid login should not proceed."
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}