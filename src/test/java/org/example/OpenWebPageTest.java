package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OpenWebPageTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void verifyGoogleSearchBox() {
        driver.get("https://www.google.com");

        WebElement searchBox = driver.findElement(By.name("q"));

        Assert.assertTrue(searchBox.isDisplayed(),
                "❌ Google Search box is NOT visible!");

        System.out.println("✔ Google Search box is visible.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
