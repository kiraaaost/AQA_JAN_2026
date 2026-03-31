package org.prog.session14;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import java.util.List;

public class AlloTest {
    private WebDriver driver;
    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
}
    public void tearDown(){
        driver.quit();
    }
    @Test
            public void searchIphone() throws InterruptedException {
        driver.get("https://allo.ua");
        WebElement element = driver.findElement(By.name("search"));
        element.sendKeys("Iphone 17 pro max");
        element.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        List<WebElement> prices = driver.findElements(By.cssSelector("[class*='price']"));
        int count = Math.min(prices.size(), 3);
        for (int i = 0; i < count; i++) {
            String price = prices.get(i).getText();
            System.out.println("Price " + i + ": " + price);
            assert price != null;
            assert prices.size() >= 3;

        }
    }
}