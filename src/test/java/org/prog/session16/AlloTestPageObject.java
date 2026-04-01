package org.prog.session16;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import java.util.List;

public class AlloTestPageObject {

    private WebDriver driver;
    private AlloPage alloPage;

    @BeforeSuite
    public void setUp(){
        driver = new ChromeDriver();
        alloPage = new AlloPage(driver);

    }
    @AfterSuite
    public void tearDown(){
        driver.quit();
    }
    @Test
    public void searchIphoneTest() throws InterruptedException{
        alloPage.openSite();
        alloPage.searchProduct("Iphone 17 Pro max");
        Thread.sleep(3000);

        List<WebElement> prices = alloPage.getPrices();
        int count = Math.min(prices.size(), 3);
         for (int i = 0; i < count;i++){
             String price = prices.get(i).getText();
             System.out.println("Price" + i + ":" + price);
             assert price != null;
         }
assert prices.size() >= 3;

    }
}




    


