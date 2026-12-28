package com.utility;

import com.constants.BrowserName;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public abstract class BrowserUtility {
    private WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    /*
    Constructor 1: Accepts an already initialized WebDriver instance.
     *
     * The WebDriver is initialized in the calling class (e.g., LoginTest)
     * and passed to the BrowserUtility constructor through the child class.
     *
     * this.driver = driver assigns the received WebDriver reference
     * to the parent class instance variable.
     *
     * IMPORTANT:
     * Browser initialization happens outside BrowserUtility.
     * This constructor only receives and stores the existing driver reference.
     */
    public BrowserUtility(WebDriver driver) {
        super();
        this.driver = driver;
    }

    /*
     * Constructor 2: Accepts the browser name as a String.
     *
     * The browser name is passed from the calling class through
     * the child class constructor.
     *
     * Based on the received browser name, the corresponding WebDriver
     * instance is initialized inside the BrowserUtility constructor.
     *
     * The initialized WebDriver instance is stored in the parent class
     * instance variable.
     *
     * IMPORTANT:
     * Browser initialization happens inside BrowserUtility.
         */
    public BrowserUtility(String browserName) {
        if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            System.err.println("Invalid browser name!!");
        }
    }

    /*
    Constructor 3: Accepts the browser name as an Enum value.
     *
     * The BrowserName enum contains predefined browser values
     * such as CHROME, FIREFOX and EDGE.
     *
     * Based on the received enum value, the corresponding WebDriver
     * instance is initialized inside the BrowserUtility constructor.
     *
     * The initialized WebDriver instance is stored in the parent class
     * instance variable.
     *
     * IMPORTANT:
     * Browser initialization happens inside BrowserUtility.
     * Using Enum avoids passing arbitrary browser-name strings.
     */
    public BrowserUtility(BrowserName browserName) {
        if (browserName == BrowserName.CHROME) {
            driver = new ChromeDriver();
        } else if (browserName == BrowserName.FIREFOX) {
            driver = new FirefoxDriver();
        } else if (browserName == BrowserName.EDGE) {
            driver = new EdgeDriver();
        } else {
            System.err.println("Invalid browser name!!");
        }
    }

    public void goToWebsite(String url) {
        driver.get(url);
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void onClick(By locator) {
        WebElement element = driver.findElement(locator);
        element.click();
    }

    public void enterText(By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.sendKeys(text);
    }

    public String getVisibleText(By locator) {
        WebElement element = driver.findElement(locator);
        return element.getText();
    }

}