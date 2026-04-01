package org.prog.session16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AlloPage {

    private WebDriver driver;
    public AlloPage(WebDriver driver){
        this.driver = driver;
    }
    public void openSite(){
        driver.get("https://allo.ua/");
    }
public void searchProduct(String text){
    WebElement element = driver.findElement(By.name("search"));
    element.sendKeys(text);
    element.sendKeys(Keys.ENTER);
}
public List<WebElement> getPrices() {
        return driver.findElements(By.cssSelector("[class*='price']"));
}
}
