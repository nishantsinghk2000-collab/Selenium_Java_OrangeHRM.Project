package com.orangeHRM.Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.hc.core5.util.Timeout;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.OrangeHRMUtilities.LoggerManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangeHRMactiondriver.Actiondriverclass;



public class Baseclass {

	protected static  Properties prop;
	protected static WebDriver driver;
	private static Actiondriverclass action;
public static final Logger logger = LoggerManager.getLogger (Baseclass.class); 

	@BeforeSuite()
	public void loadconfig() throws IOException {
		// load the configuration file
		prop = new Properties();
		FileInputStream file = new FileInputStream("src/main/resources/config.properties");
		prop.load(file);
		logger.info("This is a info massage");
		logger.trace("This is a trace massage");
		logger.error("This is a error massage");
		logger.debug("Thismassage is a error massage");
		logger.fatal("Thismassage is a error massage");
		logger.warn("Thismassage is a error massage");}
	
	//GetMethod for prop
		public static  Properties getprop() {
			return prop;
		}
		
	/*	public WebDriver getdriver() {
			return driver;
		}*/
		
		//new getter method for webdriver
		public static WebDriver getdriver() {
			if(driver==null) {
				System.out.println("deiver is not initialize");
				throw new IllegalStateException("deiver is not initialize");
			}
			return driver;	
		}
		
		//new getter method for ActionDriver
				public static Actiondriverclass Actiondriver() {
					if(action==null) {
						System.out.println("actiondriver is not initialize");
						throw new IllegalStateException("actiondriver is not initialize");
					}
					return action;	
				}
	public void launchbrowse() {
		// Initialize the webdriver

		String browser = prop.getProperty("Browser");
		if (browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
			logger.info("Chrome driver initialize");
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else {
			throw new IllegalArgumentException("Browser not supported" + browser);

		}

	}
	// configure browser

	private void configurebrowser() {
		// Waits
		int Implicitwait = Integer.parseInt(prop.getProperty("implicitwait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Implicitwait));

		// Maximize the Driver

		driver.manage().window().maximize();

		// URL INVOKE

		try {
			driver.get(prop.getProperty("URL"));
		} catch (Exception e) {
			System.out.println("URL Not matching" + e.getMessage());
		}
	}
	
	public void Staticwait(int seconds)
	{
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}

	@BeforeMethod
	public void setup() throws IOException {
		launchbrowse();
		configurebrowser();
		Staticwait(2);
		
		//Initialize the actiondriver only once
		
				if (action==null) {
				action=	new Actiondriverclass(driver);
				System.out.println("Action instance is created");
	}
	}
	@AfterMethod
	public void teardown() {
		try {
			if (driver != null) {
				driver.quit();
			}
		} catch (Exception e) {
			logger.info("Unable to quit the browser" + e.getMessage());
		}
		
		logger.info("Actiondriver instance is closed");
		driver=null;
		action=null;
	}
}
