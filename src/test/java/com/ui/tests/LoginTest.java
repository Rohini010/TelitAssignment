package com.ui.tests;

import com.constants.BrowserName;
import com.ui.pages.HomePage;
import com.ui.pojo.User;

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

	@Test(description = "Verify that user is able to login with valid credentials",groups = {"smoke","e2e"} , dataProviderClass = com.ui.dataProvider.LoginDataProvider.class, dataProvider = "LoginJsonDataProvider")
	public void validLoginTest(User user) {

		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getLoggedInUserName(),"Rishafv sharmajbj","Username is not matching");

	}

	
	@Test(description = "Verify that user is able to login with valid credentials using CSV ",groups = {"smoke","e2e","csv"} , dataProviderClass = com.ui.dataProvider.LoginDataProvider.class, dataProvider = "LoginCSVDataProvider")
	public void validCSVLoginTest(User user) {

		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getLoggedInUserName(),"Rishafv sharmajbj","Username is not matching");

	}
	
	
	@Test(description = "Verify that user is able to login with valid credentials using CSV ",groups = {"smoke","e2e","xlsx"} , dataProviderClass = com.ui.dataProvider.LoginDataProvider.class, dataProvider = "loginExcelDataProvider")
	public void validExcelLoginTest(User user) {

		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getLoggedInUserName(),"Rishafv sharmajbj","Username is not matching");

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