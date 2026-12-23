package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.time.Duration;

public class AddToCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String homePagePath = Path.of(
                "frontend",
                "index.html"
        ).toAbsolutePath().toUri().toString();

        driver.get(homePagePath);
    }

    @Test
    public void verifyAddFoodToCart() {

        // Find Chicken Biryani card
        var foodCard = driver.findElement(
                By.xpath("//div[contains(@class,'food-card')][.//h3[normalize-space()='Chicken Biryani']]")
        );

        // Click Add to Cart
        foodCard.findElement(
                By.className("add-cart")
        ).click();

        // Handle success alert
        wait.until(driver ->
                driver.switchTo().alert() != null
        );

        driver.switchTo().alert().accept();

        // Verify cart count
        String cartText = driver.findElement(
                By.id("cartButton")
        ).getText();

        System.out.println("Cart text: " + cartText);

        Assert.assertTrue(
                cartText.contains("1"),
                "Food was not added to the cart!"
        );

        System.out.println("Add to Cart Test Passed!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}