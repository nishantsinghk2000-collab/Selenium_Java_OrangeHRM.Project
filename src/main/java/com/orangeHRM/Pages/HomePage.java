package com.orangeHRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangeHRM.Base.Baseclass;
import com.orangeHRMactiondriver.Actiondriverclass;

public class HomePage {

	private Actiondriverclass action;
	
	private By admintab= By.xpath("//span[text()='Admin']");
	
	public void clickText(WebDriver driver)
	{
		action.click(admintab);
	}
	
	/*public HomePage(WebDriver driver) {
		this.action=new Actiondriverclass(driver);
	}*/
	
	public HomePage(WebDriver driver) {
		this.action=Baseclass.Actiondriver();
	}
	public boolean admintabisdisplayed() {
		return action.isdisplayed(admintab);
	}
}
