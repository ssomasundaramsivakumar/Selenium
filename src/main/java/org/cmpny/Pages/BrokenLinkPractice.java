package org.cmpny.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinkPractice {
    public static void main(String[] args) {

        WebDriver driver= new ChromeDriver();
        driver.get("https://leafground.com/link.xhtml");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        List<WebElement> Url= driver.findElements(By.tagName("a"));
        System.out.println("Total Links: " + Url.size());

        for(WebElement link: Url){
            String UrlLink = link.getAttribute("href");

            if(UrlLink==null || UrlLink.isEmpty() ||UrlLink.equalsIgnoreCase("javascript")||UrlLink.equalsIgnoreCase("mailto")){
                continue;
            }

            try {
                URL ULink = new URL(UrlLink);
                HttpURLConnection httpconn = (HttpURLConnection) ULink.openConnection();
                httpconn.setConnectTimeout(5000);
                httpconn.connect();

                int responseCode = httpconn.getResponseCode();

                if(responseCode >= 400){
                    System.out.println(UrlLink + " --> Broken Link" + "(" + responseCode + ")");
                }
                else {

                    System.out.println(UrlLink + " --> Valid Link" + "(" + responseCode + ")");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        driver.quit();
        }
    }

