package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeOptions option = new ChromeOptions();
option.addArguments("--disable-notifications");
WebDriverManager.chromedriver().setup();
WebDriver driver= new ChromeDriver(option);
driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
System.out.println(driver.getTitle());
driver.manage().window().maximize();
driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("Hello");

driver.switchTo().frame(driver.findElement(By.id("frm1")));

Select s =new Select(driver.findElement(By.id("course")));
s.selectByVisibleText("Java");


driver.switchTo().defaultContent();
driver.findElement(By.xpath("//*[@id=\"name\"]")).clear();
	}

}
