package org.cmpny.Tests;

import org.cmpny.SeleniumBase.Browser;
import org.cmpny.SeleniumBase.Locators;
import org.cmpny.SeleniumBase.SeleniumBase;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FWTC003 extends SeleniumBase {


    @BeforeMethod
    public void launch(){
        setUp(Browser.CHROME, "https://practicetestautomation.com/practice-test-login/");

    }
    @Test
    public void GoogleTest() throws InterruptedException, IOException {

       WebElement uName= element(Locators.XPATH, "//input[@name='username']");

       WebElement pwd= element(Locators.XPATH, "//input[@name='password']");

       WebElement btn= element(Locators.XPATH, "//button[@id='submit']");

        Properties prop = new Properties();
        prop.load(new FileInputStream("./testdata.properties"));
        type(uName, prop.getProperty("userName"));
        type(pwd, prop.getProperty("password"));

       Thread.sleep(3000);
//       WebElement ele1= element("xpath", "//button[@type='submit']");

        click(btn );

        System.out.println("Completed");

    }

    @AfterMethod(alwaysRun = true)
    public void close(){
        quit();
    }
}
