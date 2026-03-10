package org.cmpny.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class test {
    public static void main(String[] args) {
        ChromeDriver driver= new ChromeDriver();
        driver.get("https://www.aldi.us/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement dis=driver.findElement(By.linkText("Easy Meals"));
        Actions act = new Actions(driver);
        act.scrollToElement(dis).perform();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(dis));

        act.click(dis).perform();
        //boolean is= dis.isDisplayed();


        List<WebElement> priceElements = driver.findElements(By.xpath("//div[@class='product-tile__price-container']"));

        List<Double> prices = new ArrayList<>();

        for (WebElement priceEle : priceElements) {

            String priceText = priceEle.getText();   // "$5.99"

            if (!priceText.isEmpty()) {

                priceText = priceText.replace("$", "").replace(",", "").trim();

                double price = Double.parseDouble(priceText);
                prices.add(price);
            }
        }

// Find highest & lowest
        double maxPrice = Collections.max(prices);
        double minPrice = Collections.min(prices);

        System.out.println("Highest Price: " + maxPrice);
        System.out.println("Lowest Price: " + minPrice);

        System.out.println(driver.getTitle());

    }
}
