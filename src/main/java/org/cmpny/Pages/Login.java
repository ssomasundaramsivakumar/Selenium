package org.cmpny.Pages;

import org.cmpny.SeleniumBase.ServiceNowBase;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Login extends ServiceNowBase {

public  Login(RemoteWebDriver driver){
    this.driver =driver;
}
    public boolean getuname(){
       return driver.findElement(By.xpath("//label[@for='user_name']")).isDisplayed();
    }

    public boolean getpwd(){
        return driver.findElement(By.xpath("//label[@for='user_password']")).isDisplayed();
    }

    /**
     * @param uname -- username for login
     * @return
     * @description username for login
     */
    public Login enterUername(String uname){

        driver.findElement(By.xpath("//input[@id='user_name']")).sendKeys(uname);
        return this;
    }

    /**
     * @param pwd
     * @return
     * @description password for login
     */
    public Login enterPassword(String pwd){
        driver.findElement(By.xpath("//input[@id='user_password']")).sendKeys(pwd);
        return this;

    }

    public DashBoardPage clickLogin(){
driver.findElement(By.xpath("//button[@type='submit']")).click();
return new DashBoardPage();
    }


public ForgotPwdPage forgotPwd(){
    driver.findElement(By.linkText("Forgot Password ?")).click();
    return new ForgotPwdPage();
}

    /**
     * @description function is to do the login for the Service now page
     * @param username
     * @param password
     */
    public void CompleteLogin(String username, String password){
        enterUername(username);
        enterPassword(password);
        clickLogin();
}
}
