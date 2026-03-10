package org.cmpny.SeleniumBase;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public interface SeleniumAPI {
    /**
     * @exception NullPointerException
     * This function is used to launch chrome browser with url
     * @param url
     */
    void setUp(String url);

    /**
     * @exception NullPointerException
     * This function is used to launch chrome browser with url and browsername
     * @param url
     * @param browserName
     */
    void setUp(Browser browserName, String url);

    /**
     * This function is used to close the page
     */
    void close();

    /**
     * This function is used to quit the browser
     */
    void quit();

    /**
     * This method is to find any webelement in the page
     * @param type -- find element types -- eg: id, name, xpath etc..
     * @param value
     * @return WebElement
     */
    WebElement element(Locators type, String value);

    /**
     * This method is to switch to the required windows
     * @param i
     */
    void swithToWindow(int i);

    /**
     * This method is to select the dropdowns in the page based on the value
     * @param element
     * @param value
     */
    void selectValue(WebElement element, String value);
    /**
     * This method is to select the dropdowns in the page based on the text
     * @param element
     * @param text
     */
    void selectText(WebElement element, String text);
    /**
     * This method is to select the dropdowns in the page based on the index
     * @param element
     * @param position
     */
    void selectIndex(WebElement element, int position);

    /**
     * This method is to click any button on the page
     * @param element
     */
    void click(WebElement element);

    /**
     * This method is to type texts on the page after clearing the existing texts if any
     * @param element
     * @param value
     */
    void type(WebElement element, String value);

    /**
     * This method is to type texts on the page after clearing the existing texts if any and press enter key
     * @param element
     * @param value
     * @param key
     */
    void typeAndEnter(WebElement element, String value, Keys key);

    /**
     * This method is to type texts on the page by appending
     * @param element
     * @param value
     */
    void appendText(WebElement element, String value);

    /**
     * This method is to get title of the page
     * @return
     */
    String getTitle();

    /**
     * This method is to get url of the page
     * @return
     */
    String getUrl();

    /**
     * This method is to assert the button/text displayed on the page
     * @return
     */
    boolean isDisplayed(WebElement element);
}
