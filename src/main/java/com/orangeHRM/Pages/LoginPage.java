package com.orangeHRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangeHRM.Base.Baseclass;
import com.orangeHRMactiondriver.Actiondriverclass;

public class LoginPage {

	private Actiondriverclass action;
	// Define locators using By class
	private By usernamefield = By.name("username");
	private By passwordfield = By.name("password");
	private By login = By.xpath("//button[text()]");
	private By error= By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']");
	
	// Mehtod to perform login

	public void login(String userName,String password) {
		action.entertxt(usernamefield, userName);
		action.entertxt(passwordfield,password );
		action.click(login);
		

	}
	/*public LoginPage(WebDriver driver) {
		this.action= new Actiondriverclass(driver);
	}*/
	
	public LoginPage(WebDriver driver) {
		this.action=Baseclass.Actiondriver();
	}
	//method to display error message
	public boolean errormessageisdisplayed() {
		return action.isdisplayed(error);
		
	}
	
	public String geterrortext() {
		return action.gettext(error);
	}
	
	
}
