package SeleniumPractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Quartz Job that runs the Naukari automation task.
 * This job is scheduled to run daily at 9 AM and 1 PM.
 */
public class NaukariJob implements Job {
    
    private static final Logger logger = LogManager.getLogger(NaukariJob.class);
    
    // Hard-coded credentials for automated login
    private static final String USERNAME = "nishantsinghk2000@gmail.com";
    private static final String PASSWORD = "Nishant@123";
    
    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        logger.info("Starting Naukari Job at: " + java.time.LocalDateTime.now());
        
        try {
            executeNaukariTask();
            logger.info("Naukari Job completed successfully at: " + java.time.LocalDateTime.now());
        } catch (Exception e) {
            logger.error("Naukari Job failed with error: " + e.getMessage(), e);
            throw new JobExecutionException("Naukari automation failed", e, false);
        }
    }
    
    private void executeNaukariTask() throws InterruptedException, IOException {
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
        
        try {
            driver.manage().window().maximize(); 
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            driver.get("https://www.naukri.com/mnjuser/homepage"); 
            driver.navigate().refresh(); 
            
            // Click Login
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='login_Layer']")));
            loginButton.click();
            
            logger.info("Parent Title: " + driver.getTitle()); 
            
            // Enter Credentials
            WebElement element1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("usernameField"))); 
            element1.sendKeys(USERNAME);
            
            WebElement element2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("passwordField"))); 
            element2.sendKeys(PASSWORD);
            
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='loginForm']/div[2]/div[3]/div/button[1]")));
            submitBtn.click();
            
            // Navigate to Profile
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=' profile']"))).click(); 
            
            // Allow browser renderer context to stabilize after loading the profile domain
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
            
            // Capture screenshot
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            File destination = new File("C:\\Users\\nisha\\OneDrive\\Desktop\\Programming\\Screenshot_" + timestamp + ".png");
            org.openqa.selenium.io.FileHandler.copy(source, destination);
            
            logger.info("Screenshot saved to: " + destination.getAbsolutePath());
            
        } finally {
            driver.quit();
            logger.info("WebDriver closed");
        }
    }
}
