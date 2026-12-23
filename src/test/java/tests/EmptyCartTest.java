package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class EmptyCartTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String home = Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString();

        driver.get(home);

        driver.manage().deleteAllCookies();

        driver.navigate().refresh();

        driver.get(Path.of("frontend", "cart.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyEmptyCart() {

        Assert.assertTrue(
                driver.findElement(By.id("cartItems"))
                        .getText().toLowerCase().contains("empty"),
                "Empty cart message was not displayed."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}