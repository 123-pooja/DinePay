package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.util.List;

public class FoodImageTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html")
                .toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyFoodImages() {

        List<WebElement> images = driver.findElements(
                By.cssSelector(".food-card img")
        );

        Assert.assertEquals(
                images.size(),
                4,
                "Expected four food images."
        );

        for (WebElement image : images) {

            String naturalWidth = image.getAttribute("naturalWidth");

            Assert.assertTrue(
                    Integer.parseInt(naturalWidth) > 0,
                    "A food image failed to load."
            );
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
