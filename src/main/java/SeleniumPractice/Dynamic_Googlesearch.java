package SeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dynamic_Googlesearch {

	public static void main(String[] args) {
		WebDriverManager setup;
		ChromeOptions option= new ChromeOptions();
		option.addArguments("--disable-notifications");
		option.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://www.google.com");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("Testing");
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("(//ul[@role='listbox'])[1]//li/descendant::div[@class='wM6W7d']")));
		List<WebElement> list=driver.findElements(By.xpath("(//ul[@role='listbox'])[1]//li/descendant::div[@class='wM6W7d']"));
		System.out.println(list.size());
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i).getText());
			if (list.get(i).getText().contains("testing in hindi")) {
				list.get(i).click();
				break;
			}
			
		}
	}

}
