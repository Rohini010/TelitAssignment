package com.ui.pages;

import com.utility.BrowserUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class MyAccountPage extends BrowserUtility {

    public MyAccountPage(WebDriver driver) {
        super(driver);

    }

    private final static By BY_USERNAME_LOCATOR = By.xpath("//a[@class='account']/span");

    public String getLoggedInUserName() {
        return getVisibleText(BY_USERNAME_LOCATOR);

    }
}