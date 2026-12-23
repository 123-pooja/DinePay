package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class HomePageNavigationTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyCartNavigation() {

        driver.findElement(By.id("cartButton")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart.html"),
                "Cart navigation did not work."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}