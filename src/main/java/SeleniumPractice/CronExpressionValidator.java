package SeleniumPractice;

import org.quartz.CronExpression;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * Utility to validate and test Cron expressions for the Naukari scheduler.
 * 
 * This helps you verify:
 * 1. Cron expressions are valid
 * 2. Next run times are calculated correctly
 * 3. Schedule matches your expectations
 * 
 * Usage:
 *   mvn exec:java -Dexec.mainClass="SeleniumPractice.CronExpressionValidator"
 */
public class CronExpressionValidator {
    
    public static void main(String[] args) {
        System.out.println("\n========================================");
        System.out.println("CRON EXPRESSION VALIDATOR");
        System.out.println("========================================\n");
        
        // Test the actual cron expressions used in the scheduler
        testCronExpression("0 0 9 ? * MON-FRI", "9 AM on Weekdays");
        testCronExpression("0 0 13 ? * MON-FRI", "1 PM on Weekdays");
        
        System.out.println("\n--- Other Useful Schedules ---\n");
        
        // Additional examples
        testCronExpression("0 0 9 * * ?", "9 AM Every Day");
        testCronExpression("0 0 9,13 * * ?", "9 AM and 1 PM Every Day");
        testCronExpression("0 */2 * * * ?", "Every 2 Hours");
        testCronExpression("0 30 8 * * MON-FRI", "8:30 AM on Weekdays");
        
        System.out.println("\n--- Cron Expression Format ---");
        System.out.println("Minute (0-59) | Hour (0-23) | Day (1-31) | Month (1-12) | ? | Day of Week (MON-SUN)");
        System.out.println("\nSpecial characters:");
        System.out.println("  * = any value");
        System.out.println("  ? = no specific value (used for day or day-of-week)");
        System.out.println("  , = multiple values (e.g., MON,WED,FRI)");
        System.out.println("  - = range (e.g., MON-FRI)");
        System.out.println("  / = increments (e.g., */2 = every 2)");
        System.out.println("  L = last");
        System.out.println("  W = weekday");
        System.out.println("  # = nth occurrence\n");
    }
    
    /**
     * Tests a cron expression and shows the next 5 execution times
     */
    public static void testCronExpression(String cronExpression, String description) {
        System.out.println("📋 " + description);
        System.out.println("   Expression: " + cronExpression);
        
        try {
            CronExpression cron = new CronExpression(cronExpression);
            System.out.println("   ✓ Valid Cron Expression\n");
            
            // Get current time
            LocalDateTime now = LocalDateTime.now();
            Date nextDate = new Date();
            
            System.out.println("   Next 5 execution times:");
            for (int i = 0; i < 5; i++) {
                nextDate = cron.getNextValidTimeAfter(nextDate);
                LocalDateTime nextExecution = LocalDateTime.ofInstant(
                        nextDate.toInstant(),
                        ZoneId.systemDefault()
                );
                System.out.println("     " + (i + 1) + ". " + nextExecution);
            }
            System.out.println();
            
        } catch (ParseException e) {
            System.out.println("   ❌ INVALID Cron Expression!");
            System.out.println("   Error: " + e.getMessage() + "\n");
        }
    }
}
