package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class HomePageTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open the local HTML file directly
        String homePagePath = Path.of(
                "frontend",
                "index.html"
        ).toAbsolutePath().toUri().toString();

        System.out.println("Opening URL: " + homePagePath);

        driver.get(homePagePath);

        System.out.println("Page Title: " + driver.getTitle());
    }

    @Test
    public void verifyHomePageTitle() {

        String actualTitle = driver.getTitle();

        System.out.println("Testing DinePay Homepage...");

        Assert.assertEquals(
                actualTitle,
                "DinePay | Food Delivery",
                "Homepage title does not match!"
        );

        System.out.println("DinePay Homepage Test Passed!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}