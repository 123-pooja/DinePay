package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class NetBankingBankSelectionTest {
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
    public void verifySelectedBank() {
        driver.findElement(
                By.cssSelector("input[name='paymentMethod'][value='Net Banking']")
        ).click();

        Select bank = new Select(driver.findElement(By.id("bankName")));
        bank.selectByValue("HDFC");

        driver.findElement(By.id("continuePayment")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("bank-login.html")
        );

        String selectedBank = (String) ((JavascriptExecutor) driver)
                .executeScript(
                        "return JSON.parse(localStorage.getItem('dinePayPayment')).bank"
                );

        Assert.assertEquals(selectedBank, "HDFC");

        Assert.assertEquals(
                driver.findElement(By.id("selectedBank")).getText(),
                "HDFC"
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}