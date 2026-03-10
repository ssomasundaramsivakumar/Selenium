package org.cmpny.Tests;

import org.cmpny.Pages.Login;
import org.cmpny.SeleniumBase.ServiceNowBase;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC002Login extends ServiceNowBase {
    @BeforeTest
    public void SetData(){
        fileName = "TC001";
    }

    @Test(dataProvider = "data")
    public void LoginTest1(String[] data){

        Login lp = new Login(driver);
        boolean ulabel=lp.getuname();
        Assert.assertEquals(ulabel,true);
        boolean plabel=lp.getpwd();
        Assert.assertTrue(plabel);
        new Login(driver)
                .enterUername(data[0])
                .enterPassword(data[1])
                .clickLogin();

    }
}
