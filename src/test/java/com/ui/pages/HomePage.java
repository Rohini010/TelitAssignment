package com.ui.pages;

import com.constants.BrowserName;
import com.constants.Env;

import static com.constants.Env.*;
import com.utility.BrowserUtility;
import com.utility.JsonUtility;

import static com.utility.PropertiesUtils.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public final class HomePage extends BrowserUtility {
    private static final By SIGN_IN_LINK_LOCATOR = By.xpath("//a[contains(text(),'Sign in')]");


    /*
     * Constructor 1: Accepts an already initialized WebDriver instance.
     *
     * The WebDriver is initialized in the calling class (e.g., LoginTest)
     * and passed to the HomePage constructor.
     *
     * super(driver) invokes the parent class (BrowserUtility) constructor,
     * which stores the existing WebDriver reference.
     *
     * Browser initialization does not happen inside BrowserUtility.
     */

    /*
    public HomePage(WebDriver driver) {
        super(driver);
        goToWebsite("https://automationpractice.techwithjatin.com/login");
    }
    */


    /*
     * Constructor 2: Accepts the browser name as a String.
     *
     * The browser name is passed from the calling class (e.g., LoginTest).
     *
     * super(browserName) invokes the parent class (BrowserUtility)
     * String constructor, which initializes the corresponding browser
     * and stores its WebDriver instance.
     *
     * Browser initialization happens inside BrowserUtility.
     */

    /*
    public HomePage(String browserName) {
        super(browserName);
        goToWebsite("https://automationpractice.techwithjatin.com/login");
    }
    */


    /*
     * Constructor 3: Accepts the browser name as an Enum value.
     *
     * The BrowserName enum provides predefined browser values
     * such as CHROME, FIREFOX and EDGE.
     *
     * super(browserName) invokes the parent class (BrowserUtility)
     * Enum constructor, which initializes the corresponding browser
     * and stores its WebDriver instance.
     *
     * Browser initialization happens inside BrowserUtility.
     */

    public HomePage(BrowserName browserName) {

        super(browserName);
       // goToWebsite(readProperty(QA, "url"));
goToWebsite(JsonUtility.readJson(Env.QA));
		maximizeWindow();
    }

    public LoginPage goToLoginPage() {
        onClick(SIGN_IN_LINK_LOCATOR);
        LoginPage loginPage = new LoginPage(getDriver());
        return loginPage;

    }
}