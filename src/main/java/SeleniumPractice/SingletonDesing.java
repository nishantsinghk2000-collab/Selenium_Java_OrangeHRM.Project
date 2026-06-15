package SeleniumPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingletonDesing {
	private static SingletonDesing driver;

	public SingletonDesing() {
		
	}
	public static SingletonDesing getdriver() {
		if(driver==null) {
			 driver= new SingletonDesing();
		}
		return driver;
		}
	public void run() {
		System.out.println("run class");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SingletonDesing.getdriver().run();
	}

}
