package org.prog.session14;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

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
            public void searchIphone(){
        driver.get("https://allo.ua");
        WebElement element = driver.findElement(By.name("search"));
        element.sendKeys("Iphone 17 pro max");
        element.sendKeys(Keys.ENTER);
        System.out.println("done!");
    }
}