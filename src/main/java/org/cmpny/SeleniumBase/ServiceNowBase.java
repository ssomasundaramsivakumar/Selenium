package org.cmpny.SeleniumBase;

import org.cmpny.Utils.ReadExcel;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import java.time.Duration;

public class ServiceNowBase {

    protected RemoteWebDriver driver = null;

    public String fileName = "";
    @DataProvider(name="data")
    public String[][] dataprovider(){
       String[][] excelData= ReadExcel.getExcelData(fileName);
       return excelData;

    }
    @BeforeMethod
    public void startBrowser(){

        String url="https://dev188501.service-now.com/navpage.do";
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get(url);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
}
