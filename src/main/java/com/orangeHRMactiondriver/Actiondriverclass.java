package com.orangeHRMactiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangeHRM.Base.Baseclass;

public class Actiondriverclass {

	private WebDriver driver;
	private WebDriverWait wait;
	public static Logger logger= Baseclass.logger;
	public Actiondriverclass (WebDriver driver){
		this.driver=driver;
		int Explicitwait = Integer.parseInt(Baseclass.getprop().getProperty("Explicitwait"));
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(Explicitwait));
		logger.info("Driver instance is created");
	}
	// wait methods for clicking

	public void click(By by) {
		
		try {
			driver.findElement(by).click();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("unable to click element"+ e.getMessage() );
		}
	}
	
	//Get Text method
	public String gettext(By by) {	
	try {
		waitforelementtobevisible(by);
			return driver.findElement(by).getText();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		logger.error("Text is not found:"+e.getMessage());
	return"";
	}
	}
	//Display method
	
	public boolean isdisplayed(By by) {
	    waitforelementtobevisible(by);
	    boolean isdisplayed = driver.findElement(by).isDisplayed();
	    if (isdisplayed) {
	      logger.info("Element is visible");
	    } else {
	    	logger.info("Element is not visible");
	    }
	    return isdisplayed;
	}
	//
    public static void waitForPageLoad(WebDriver driver, Duration timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);

        ExpectedCondition<Boolean> pageLoadCondition = new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete");
            }
        };

        wait.until(pageLoadCondition);
    }



	//ScrollElement
	
    public static void scrollToElement(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

	// Enter Text
	public void entertxt(By by, String value) {
		try {
	
		waitforelementtobevisible(by);
			driver.findElement(by).clear();
			driver.findElement(by).sendKeys(value);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("unable to click element"+ e.getMessage() );
		}
	}
	
	//waitforelementclickable
	public void waitforelementclickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("element is not clickable"+ e.getMessage() );
		}
	}
	
	//waitforelementtobevisible
	public void waitforelementtobevisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("element is not visible"+ e.getMessage() );
		}
	}
	}


