package org.cmpny.SeleniumBase;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

public class SeleniumBase implements SeleniumAPI {

    long maxWaitTime = 10;
    long timeout = 30;
    RemoteWebDriver driver= null;
    WebDriverWait wait = null;
    /**
     * @param url
     * @throws NullPointerException
     * This function is used to launch chrome browser with url
     */
    public void setUp(String url) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        driver.get(url);
        wait = new WebDriverWait(driver,Duration.ofSeconds(maxWaitTime));

    }

    /**
     * @param browserName
     * @param url
     * @throws NullPointerException This function is used to launch chrome browser with url and browsername
     */
    @Override
    public void setUp(Browser browserName, String url) {
        switch (browserName){
            case CHROME:
                driver = new ChromeDriver();
                break;

            case EDGE:
                driver = new EdgeDriver();
                break;

            case FIREFOX:
                driver = new FirefoxDriver();
                break;

            default:
                System.err.println("driver is not defined");
                break;
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        driver.get(url);
        wait = new WebDriverWait(driver,Duration.ofSeconds(maxWaitTime));

    }

    /**
     * @param browserName
     * @param url
     * @throws NullPointerException
     * This function is used to launch chrome browser with url and browsername
     */
    public void setUp(String browserName, String url) {
        switch (browserName.toLowerCase()){
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            default:
                System.err.println("driver is not defined");
                break;
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        driver.get(url);
        wait = new WebDriverWait(driver,Duration.ofSeconds(maxWaitTime));

    }

    /**
     * This function is used to close the page
     */
    public void close() {

        driver.close();
    }

    /**
     * This function is used to quit the browser
     */
    public void quit() {
    driver.quit();
    }

    /**
     * This method is to find any webelement in the page
     *
     * @param type  -- find element types -- eg: id, name, xpath etc..
     * @param value
     * @return WebElement
     */

    /**
     * This method is to find any webelement in the page
     *
     * @param type  -- find element types -- eg: id, name, xpath etc..
     * @param value
     * @return WebElement
     */
    public WebElement element(Locators type, String value) {
        try {
            switch (type){
                case ID:
                    return driver.findElement(By.id(value));

                case NAME:
                    return driver.findElement(By.name(value));

                case CLASSNAME:
                    return driver.findElement(By.className(value));

                case XPATH:
                    return driver.findElement(By.xpath(value));

                case TAGNAME:
                    return driver.findElement(By.tagName(value));

                case LINKTEXT:
                    return driver.findElement(By.linkText(value));

                case PARTIALLINKTEXT:
                    return driver.findElement(By.partialLinkText(value));

                case CSSSELECTOR:
                    return driver.findElement(By.cssSelector(value));

                default:
                    break;
            }
        } catch (NoSuchElementException e) {
            System.err.println("element not found" +e.getMessage());
            throw new NoSuchElementException("No element found");
        }
        catch (WebDriverException e){
            System.err.println(e.getMessage());
            throw new WebDriverException("some webdriver error maybe");
        }
        catch (Exception e){
            System.err.println(e.getMessage());
          //  throw new Exception("Something fishy");
        }
        return null;
    }

    /**
     * This method is to switch to the required windows
     *
     * @param i
     */
    public void swithToWindow(int i) {

        Set<String> windowHandles = driver.getWindowHandles();
        ArrayList<String> list = new ArrayList<>(windowHandles);
        driver.switchTo().window(list.get(i));
    }

    // Function to check the dropdown is selected
    public boolean dropDownCheck(WebElement element, String value,String expValue){
        WebElement elementVisible = isElementVisible(element);
        Select act=new Select(elementVisible);
        act.selectByValue(value);
        WebElement chk= act.getFirstSelectedOption();
        boolean status = false;
        if(chk.toString().equalsIgnoreCase(value)){
            status= true;
        }
        return status;
    }

    /**
     * This method is to select the dropdowns in the page based on the value
     *
     * @param element
     * @param value
     */
    public void selectValue(WebElement element, String value) {
        WebElement elementVisible = isElementVisible(element);
        Select act=new Select(elementVisible);
        act.selectByValue(value);
    }

    /**
     * This method is to select the dropdowns in the page based on the text
     *
     * @param element
     * @param text
     */
    public void selectText(WebElement element, String text) {
        WebElement elementVisible = isElementVisible(element);
        new Select(elementVisible).selectByVisibleText(text);
    }

    /**
     * This method is to select the dropdowns in the page based on the index
     *
     * @param element
     * @param position
     */
    public void selectIndex(WebElement element, int position) {
        WebElement elementVisible = isElementVisible(element);
        new Select(elementVisible).selectByIndex(position);
    }

    /**
     * This method is to click any button on the page
     *
     * @param element
     */
    public void click(WebElement element) {
        WebElement ele = wait.withMessage("Element is not clickable").until(ExpectedConditions.elementToBeClickable(element));
        ele.click();
    }

    /**
     * This method is to type texts on the page after clearing the existing texts if any
     *
     * @param element
     * @param value
     */
    public void type(WebElement element, String value) {
        try {
            WebElement ele = isElementVisible(element);
            ele.clear();
            ele.sendKeys(value);
        } catch (NullPointerException e) {
            System.err.println("NULLLLLL EROOOOOrrrrrr" + e.getMessage());
        }
    }

    private WebElement isElementVisible(WebElement element) {
        WebElement ele= wait.withMessage("element is not visible").until(ExpectedConditions.visibilityOf(element));
        return ele;
    }

    /**
     * This method is to type texts on the page after clearing the existing texts if any and press enter key
     *
     * @param element
     * @param value
     * @param key
     */
    public void typeAndEnter(WebElement element, String value, Keys key) {
        WebElement ele = isElementVisible(element);
        ele.clear();
        ele.sendKeys(value, key);
    }

    /**
     * This method is to type texts on the page by appending
     *
     * @param element
     * @param value
     */
    public void appendText(WebElement element, String value) {
        WebElement ele = isElementVisible(element);
        ele.sendKeys(value);
    }

    /**
     * This method is to get title of the page
     *
     * @return
     */
    public String getTitle() {
        return driver.getTitle();
    }

    /**
     * This method is to get url of the page
     *
     * @return
     */
    public String getUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * This method is to assert the button/text displayed on the page
     *
     * @return
     */
    public boolean isDisplayed(WebElement element) {
        return element.isDisplayed();
    }
}
