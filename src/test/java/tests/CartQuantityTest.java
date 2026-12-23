package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class CartQuantityTest {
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

        driver.get(Path.of("frontend", "cart.html").toAbsolutePath().toUri().toString());
    }

    @Test
    public void verifyCartQuantity() {
        By biryaniCard = By.xpath(
                "//div[contains(@class,'food-card')][.//h3[normalize-space()='Chicken Biryani']]"
        );

        driver.findElement(biryaniCard)
                .findElement(By.xpath(".//button[normalize-space()='+']")).click();

        Object increased = ((JavascriptExecutor) driver).executeScript(
                "return JSON.parse(localStorage.getItem('dinePayCart'))[0].quantity"
        );

        Assert.assertEquals(((Number) increased).intValue(), 2);

        driver.findElement(biryaniCard)
                .findElement(By.xpath(".//button[normalize-space()='-']")).click();

        Object decreased = ((JavascriptExecutor) driver).executeScript(
                "return JSON.parse(localStorage.getItem('dinePayCart'))[0].quantity"
        );

        Assert.assertEquals(((Number) decreased).intValue(), 1);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}