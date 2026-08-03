package SeleniumPractice;

import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Test Scheduler for Naukari automation task.
 * 
 * This is a TEST VERSION that allows you to:
 * 1. Run the job immediately to test if it works
 * 2. Run the job at a specific time (e.g., 2 minutes from now)
 * 3. Verify logs are being generated
 * 4. Check if Quartz scheduler is functioning properly
 * 
 * Usage:
 *   mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="immediate"
 *   mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="test"
 *   mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="schedule"
 */
public class NaukariSchedulerTest {
    
    private static final Logger logger = LogManager.getLogger(NaukariSchedulerTest.class);
    
    public static void main(String[] args) throws Exception {
        
        String mode = args.length > 0 ? args[0].toLowerCase() : "schedule";
        
        System.out.println("\n========================================");
        System.out.println("NAUKARI SCHEDULER TEST");
        System.out.println("========================================");
        System.out.println("Current Time: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Mode: " + mode);
        System.out.println("========================================\n");
        
        Scheduler scheduler = new StdSchedulerFactory().getScheduler();
        scheduler.start();
        logger.info("✓ Scheduler started successfully");
        System.out.println("✓ Scheduler started successfully");
        
        // Create the Naukari Job
        JobDetail job = JobBuilder.newJob(NaukariJob.class)
                .withIdentity("naukariJob", "testGroup")
                .build();
        
        Trigger trigger = null;
        String nextRunTime = "";
        
        switch(mode.toLowerCase()) {
            case "immediate":
                // Run immediately
                trigger = TriggerBuilder.newTrigger()
                        .withIdentity("immediateRun", "testGroup")
                        .startNow()
                        .withSchedule(SimpleScheduleBuilder.simpleSchedule().withMisfireHandlingInstructionFireNow())
                        .build();
                nextRunTime = "IMMEDIATELY";
                System.out.println("📋 Test Mode: IMMEDIATE EXECUTION");
                System.out.println("The job will run RIGHT NOW to test if it works.\n");
                break;
                
            case "test":
                // Run in 2 minutes (for testing without waiting until 9 AM)
                LocalDateTime nowPlus2Min = LocalDateTime.now().plusMinutes(2);
                trigger = TriggerBuilder.newTrigger()
                        .withIdentity("testRun", "testGroup")
                        .startAt(java.sql.Timestamp.valueOf(nowPlus2Min))
                        .withSchedule(SimpleScheduleBuilder.simpleSchedule().withMisfireHandlingInstructionFireNow())
                        .build();
                nextRunTime = nowPlus2Min.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                System.out.println("📋 Test Mode: 2-MINUTE DELAY");
                System.out.println("The job will run in approximately 2 minutes at: " + nextRunTime);
                System.out.println("Keep this window open to monitor execution.\n");
                break;
                
            case "schedule":
            default:
                // Run at 9 AM and 1 PM (production schedule)
                JobDetail job9AM = JobBuilder.newJob(NaukariJob.class)
                        .withIdentity("naukariJob9AM", "productionGroup")
                        .build();
                
                JobDetail job1PM = JobBuilder.newJob(NaukariJob.class)
                        .withIdentity("naukariJob1PM", "productionGroup")
                        .build();
                
                Trigger trigger9AM = TriggerBuilder.newTrigger()
                        .withIdentity("naukariTrigger9AM", "productionGroup")
                        .withSchedule(CronScheduleBuilder.cronSchedule("0 0 9 ? * MON-FRI"))
                        .build();
                
                Trigger trigger1PM = TriggerBuilder.newTrigger()
                        .withIdentity("naukariTrigger1PM", "productionGroup")
                        .withSchedule(CronScheduleBuilder.cronSchedule("0 0 13 ? * MON-FRI"))
                        .build();
                
                scheduler.scheduleJob(job9AM, trigger9AM);
                scheduler.scheduleJob(job1PM, trigger1PM);
                
                System.out.println("📋 Production Mode: SCHEDULED RUNS");
                System.out.println("⏰ Scheduled Times:");
                System.out.println("   • 9:00 AM Monday-Friday");
                System.out.println("   • 1:00 PM (13:00) Monday-Friday\n");
                System.out.println("✓ Scheduler is running. Keep this window open or run as a background service.");
                System.out.println("✓ Press Ctrl+C to stop the scheduler.\n");
                
                // Keep scheduler running
                Thread.currentThread().join();
                return;
        }
        
        // For immediate and test modes
        scheduler.scheduleJob(job, trigger);
        
        System.out.println("✓ Job scheduled");
        System.out.println("⏰ Next Execution: " + nextRunTime);
        System.out.println("\n📊 Job Details:");
        System.out.println("   • Class: NaukariJob");
        System.out.println("   • Task: Naukri.com profile refresh");
        System.out.println("   • Browser: Chrome (Headless if SELENIUM_HEADLESS=true)");
        System.out.println("   • Logs: Check 'Logs/app.log' for detailed execution info\n");
        
        System.out.println("⏳ Waiting for job execution...");
        System.out.println("Keep this window open until execution completes.\n");
        
        // Wait and show status
        int waitSeconds = mode.equals("test") ? 150 : 30; // Wait 2.5 min for test, 30 sec for immediate
        for (int i = 0; i < waitSeconds; i++) {
            if (i % 10 == 0 && i > 0) {
                System.out.println("   ... still waiting (" + (waitSeconds - i) + " seconds remaining)");
            }
            Thread.sleep(1000);
        }
        
        scheduler.shutdown();
        System.out.println("\n✓ Test completed. Check 'Logs/app.log' for detailed execution logs.");
    }
}
