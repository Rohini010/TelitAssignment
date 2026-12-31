package com.ui.tests;

import com.constants.BrowserName;
import com.ui.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.testng.Assert.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
	HomePage homePage ;

	@BeforeMethod(description = "Load the  homepage of website")
	public void setup() {
		homePage =new HomePage(BrowserName.EDGE);
	}

	@Test(description = "Verify that user is able to login with valid credentials",groups = {"smoke","e2e"})
	public void validLoginTest() {

		assertEquals(homePage.goToLoginPage().doLoginWith("vetljb8369@minitts.net", "password").getLoggedInUserName(),"Rishafv sharmajbj","Username is not matching");

	}


	//public static void main(String[] args){
	////            HomePage homePage=new HomePage(driver);
	//            /* Create HomePage object by passing the browser name
	//            // Browser initialization will happen inside the BrowserUtility constructor*/
	////            HomePage homePage=new HomePage("edge");
	//
	//        HomePage homePage = new HomePage(BrowserName.EDGE);
	//        homePage.maximizeWindow();
	//        String username = homePage.goToLoginPage().doLoginWith("vetljb8369@minitts.net", "password").getLoggedInUserName();
	//        System.out.println(username);
	//        Assert.assertEquals(username,"Rishafv sharmajbj","Username is not matching");
	//
	//    }


}