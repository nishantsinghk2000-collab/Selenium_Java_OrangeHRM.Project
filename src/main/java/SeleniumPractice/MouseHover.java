package SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager setup;
		ChromeOptions option= new ChromeOptions();
		option.addArguments("--disable-notifications");
		option.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(option);
		
		driver.get("https://www.hyrtutorials.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id=\"nav1\"]/li[2]/a")));
		Actions action= new Actions(driver);
		action.moveToElement(element).perform();
	}

}
