package SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaScript_Executer {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager setup;
		ChromeOptions option= new ChromeOptions();
		option.addArguments("--disable-notifications");
		option.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(option);
		
		driver.get("https://www.hyrtutorials.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='widget-title']/child::h2[contains(text(),'Recent Tutorials')]")));
		//element.sendKeys("Admin");
Thread.sleep(10);
		JavascriptExecutor js= (JavascriptExecutor)driver;
		//js.executeScript("window.scrollTo(arguments[0],arguments[1]);", element.getLocation().x,element.getLocation().y);
		//js.executeScript("alert('Hello')");
		js.executeScript("document.getElementsByName(\"username\")[0].value='Admin'");
		js.executeScript("arguments[0].value='admin'" ,element);
		//String txt=(String)js.executeScript(" return document.getElementsByName(\\\"username\\\")[0]");
		//System.out.println(txt);
	}

}
