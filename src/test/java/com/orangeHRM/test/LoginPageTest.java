package com.orangeHRM.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangeHRM.Base.Baseclass;
import com.orangeHRM.Pages.HomePage;
import com.orangeHRM.Pages.LoginPage;

public class LoginPageTest extends Baseclass{

	private LoginPage loginpage;
	private HomePage home;
	static ExtentReports report;
	static ExtentTest test;
	
	@BeforeMethod
public void setuppages() {
	 loginpage= new LoginPage(getdriver());
	 home =new HomePage(getdriver());
		

}
	@Test
	public void logintest() {
		loginpage.login(getprop().getProperty("username"), getprop().getProperty("password"));
	 Assert.assertTrue(home.admintabisdisplayed(),"Is Displayed");
	 System.out.println("working");
	 Staticwait(2);
	 
	}
	}

