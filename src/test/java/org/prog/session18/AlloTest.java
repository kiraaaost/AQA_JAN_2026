package org.prog.session18;

import io.cucumber.java.After;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.awt.*;
import java.time.Duration;
import java.util.List;

public class AlloTest {
WebDriver driver;
    private String model;

    @BeforeTest
    public void setUp() {
    driver = new ChromeDriver();
}
@After
    public void tearDown() {
    driver.quit();
}
@Test
    public void searchIphone() throws InterruptedException{
    driver.get("https://allo.ua");
    WebElement element = driver.findElement(By.name("search"));
    element.sendKeys("Iphone 17 pro max");
    element.sendKeys(Keys.ENTER);
    WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));

       java.util.List<WebElement> prices= driver.findElements(By.cssSelector("[class*='price']"));
    int count = Math.min(prices.size(), 3);
    for (int i = 0; i < count; i++){
        String model = "Iphone" + i;
        String price = prices.get(i).getText();
        System.out.println("Price" + i + ":" + price);
        if (DataStore.contains(model)) {
            String savedPrice = DataStore.getPrice(model);
            assert price.equals(savedPrice);
        }
    else {
        DataStore.save(model, price);
        }
    assert price != null;
    }
assert prices.size() >= 3;

}
}
