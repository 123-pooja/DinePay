package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class FoodListingTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyFoodListings() {

        Assert.assertTrue(
                driver.findElement(By.tagName("body"))
                        .getText().contains("Chicken Biryani"),
                "Chicken Biryani is missing."
        );

        Assert.assertTrue(
                driver.findElement(By.tagName("body"))
                        .getText().contains("Veg Cheese Pizza"),
                "Veg Cheese Pizza is missing."
        );

        Assert.assertTrue(
                driver.findElement(By.tagName("body"))
                        .getText().contains("Classic Burger"),
                "Classic Burger is missing."
        );

        Assert.assertTrue(
                driver.findElement(By.tagName("body"))
                        .getText().contains("Masala Dosa"),
                "Masala Dosa is missing."
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
