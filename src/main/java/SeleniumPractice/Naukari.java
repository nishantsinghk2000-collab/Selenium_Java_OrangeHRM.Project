package SeleniumPractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot; // Valid interface import
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Naukari {
    // REMOVED: The problematic "private static final String TakesScreenshot = null;" line

    public static void main(String[] args) throws InterruptedException, IOException {
        
        // Hard-coded credentials for automated login
        String username = "nishantsinghk2000@gmail.com";
        String password = "Nishant@123";

        ChromeOptions option = new ChromeOptions(); 
        option.addArguments("--disable-notifications"); 

        // Enable headless via environment variable SELENIUM_HEADLESS=true
        String headlessEnv = System.getenv("SELENIUM_HEADLESS");
        if (headlessEnv != null && headlessEnv.equalsIgnoreCase("true")) {
            // Use modern headless flag and useful switches for CI environments
            option.addArguments("--headless=new");
            option.addArguments("--no-sandbox");
            option.addArguments("--disable-gpu");
            option.addArguments("--disable-dev-shm-usage");
            option.addArguments("--window-size=1920,1080");
        }

        WebDriverManager.chromedriver().setup(); 
        ChromeDriver driver = new ChromeDriver(option); 
        
        driver.manage().window().maximize(); 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        driver.get("https://www.naukri.com/mnjuser/homepage"); 
        driver.navigate().refresh(); 
        
        // Click Login
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='login_Layer']")));
        loginButton.click();
        
        System.out.println("Parent Title: " + driver.getTitle()); 
        
        // Enter Credentials
        WebElement element1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("usernameField"))); 
        element1.sendKeys(username);
        
        WebElement element2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("passwordField"))); 
        element2.sendKeys(password);
        
        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='loginForm']/div[2]/div[3]/div/button[1]")));
        submitBtn.click();
        
        // Navigate to Profile
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=' profile']"))).click(); 
        
        // FIX 1: Allow browser renderer context to stabilize after loading the profile domain
        Thread.sleep(3000); 
        
        // Click Edit Icon safely
        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//em[text()='editOneTheme']")));
        editBtn.click();
        
        // Save Actions via DOM bypassing
        WebElement savebutton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='saveBasicDetailsBtn']")));
        JavascriptExecutor js = (JavascriptExecutor)driver; 
        js.executeScript("arguments[0].click()", savebutton);
        
        // Locate close drawer element safely using a more flexible relative path strategy
        WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'profileEditDrawer')]//span")));
        closeButton.click();
        
        Thread.sleep(2000);
        
        // FIX 2: Dynamic Screen Capture now functions because the conflicting variable string is removed
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination = new File("C:\\Users\\nisha\\OneDrive\\Desktop\\Programming\\Screenshot.png");
        org.openqa.selenium.io.FileHandler.copy(source, destination);
        
        System.out.println("Execution completed. Screenshot saved to designated Desktop folder directory.");
        driver.quit();
    } 
}