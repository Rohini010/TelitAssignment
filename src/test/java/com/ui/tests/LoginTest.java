package com.ui.tests;

import com.constants.BrowserName;
import com.ui.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginTest {

    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();

//            HomePage homePage=new HomePage(driver);
            /* Create HomePage object by passing the browser name
            // Browser initialization will happen inside the BrowserUtility constructor*/
//            HomePage homePage=new HomePage("edge");

        HomePage homePage = new HomePage(BrowserName.EDGE);
        homePage.maximizeWindow();
        String username = homePage.goToLoginPage().doLoginWith("vetljb8369@minitts.net", "password").getLoggedInUserName();
        System.out.println(username);
    }

}