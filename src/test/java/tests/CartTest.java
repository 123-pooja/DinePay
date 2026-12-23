package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Path;

public class CartTest {

    WebDriver driver;

    By chickenBiryaniCard = By.xpath(
            "//div[contains(@class,'food-card')][.//h3[normalize-space()='Chicken Biryani']]"
    );

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String home = Path.of(
                "frontend", "index.html"
        ).toAbsolutePath().toUri().toString();

        driver.get(home);

        // Clear previous cart data
        ((JavascriptExecutor) driver).executeScript(
                "localStorage.removeItem('dinePayCart');"
        );

        driver.navigate().refresh();
    }

    @Test
    public void verifyCartQuantityAndRemove() {

        // Add Chicken Biryani
        WebElement food = driver.findElement(chickenBiryaniCard);

        food.findElement(By.className("add-cart")).click();

        // Accept success alert
        driver.switchTo().alert().accept();

        // Open cart
        driver.findElement(By.id("cartButton")).click();

        // Increase quantity
        driver.findElement(chickenBiryaniCard)
                .findElement(By.xpath(".//button[normalize-space()='+']"))
                .click();

        // Find the updated element again
        String quantityAfterIncrease = driver.findElement(
                chickenBiryaniCard
        ).getText();

        Assert.assertTrue(
                quantityAfterIncrease.contains("Quantity: 2"),
                "Quantity did not increase!"
        );

        System.out.println("Quantity increased successfully!");

        // Decrease quantity
        driver.findElement(chickenBiryaniCard)
                .findElement(By.xpath(".//button[normalize-space()='-']"))
                .click();

        // Find the updated element again
        String quantityAfterDecrease = driver.findElement(
                chickenBiryaniCard
        ).getText();

        Assert.assertTrue(
                quantityAfterDecrease.contains("Quantity: 1"),
                "Quantity did not decrease!"
        );

        System.out.println("Quantity decreased successfully!");

        // Remove item
        driver.findElement(chickenBiryaniCard)
                .findElement(By.xpath(".//button[normalize-space()='Remove']"))
                .click();

        String cartMessage = driver.findElement(
                By.id("cartItems")
        ).getText();

        Assert.assertTrue(
                cartMessage.contains("Your cart is empty"),
                "Cart item was not removed!"
        );

        System.out.println("Item removed successfully!");
        System.out.println("Cart Test Passed!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}