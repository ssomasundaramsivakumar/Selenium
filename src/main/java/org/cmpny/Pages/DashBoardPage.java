package org.cmpny.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DashBoardPage {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.kapruka.com/buyonline/velvet-heart-chocolate-blossom/kid/cake00ka002098");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        WebElement fb= driver.findElement(By.cssSelector("//a/img[@alt='Share on Facebook']"));
        fb.click();
        //a[@id='facebookShare']
    }
}
