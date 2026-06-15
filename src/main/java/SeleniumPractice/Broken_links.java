package SeleniumPractice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import dev.failsafe.internal.util.Durations;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Broken_links {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		option.addArguments("--start-maximized");
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver(option);
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		List<WebElement> linklist= driver.findElements(By.tagName("a"));
		System.out.println(linklist.size());
		for (WebElement link:linklist) {
		String linkUrl = link.getAttribute("href");
		URL url = new URL(linkUrl);
	URLConnection urlconnection =	url.openConnection();
		HttpURLConnection  HttpURLConnection= (java.net.HttpURLConnection) urlconnection;
		HttpURLConnection.connect();
		
		if (HttpURLConnection.getResponseCode()==200) 
			System.out.println(linkUrl +"-"+HttpURLConnection.getResponseMessage());
			
			else {
				
			System.err.println(linkUrl+"-"+HttpURLConnection.getResponseCode()+"-"+HttpURLConnection.getResponseMessage());
			
		}
		HttpURLConnection.disconnect();
		}
	}

}
