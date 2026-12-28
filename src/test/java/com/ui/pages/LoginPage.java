package com.ui.pages;

import com.utility.BrowserUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class LoginPage extends BrowserUtility {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private static final By EMAILADDRESSLOCATOR = By.id("email");
    private static final By PASSWORDLOCATOR = By.id("passwd");
    private static final By SIGNINBUTTON = By.id("SubmitLogin");

    public MyAccountPage doLoginWith(String emailAddress, String password) {
        enterText(EMAILADDRESSLOCATOR, emailAddress);
        enterText(PASSWORDLOCATOR, password);
        onClick(SIGNINBUTTON);
        MyAccountPage myAccountPage = new MyAccountPage(getDriver());
        return myAccountPage;

    }
}