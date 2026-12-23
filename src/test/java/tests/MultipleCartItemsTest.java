package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class MultipleCartItemsTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(Path.of("frontend", "index.html").toAbsolutePath().toUri().toString());

        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('dinePayCart', JSON.stringify([" +
                        "{name:'Chicken Biryani',price:220,quantity:1}," +
                        "{name:'Classic Burger',price:150,quantity:2}]))"
        );

        driver.get(Path.of("frontend", "cart.html").toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyMultipleCartItems() {
        Object itemCount = ((JavascriptExecutor) driver).executeScript(
                "return JSON.parse(localStorage.getItem('dinePayCart')).length"
        );

        Object totalAmount = ((JavascriptExecutor) driver).executeScript(
                "return JSON.parse(localStorage.getItem('dinePayCart'))" +
                        ".reduce((sum,item) => sum + item.price * item.quantity, 0)"
        );

        Assert.assertEquals(((Number) itemCount).intValue(), 2);
        Assert.assertEquals(((Number) totalAmount).intValue(), 520);

        Assert.assertTrue(
                driver.findElement(By.id("cartItems")).getText()
                        .contains("Chicken Biryani")
        );

        Assert.assertTrue(
                driver.findElement(By.id("cartItems")).getText()
                        .contains("Classic Burger")
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}