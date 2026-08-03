package SeleniumPractice;

import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Scheduler for Naukari automation task.
 * Schedules the NaukariJob to run daily at 9 AM and 1 PM.
 */
public class NaukariScheduler {
    
    private static final Logger logger = LogManager.getLogger(NaukariScheduler.class);
    
    public static void main(String[] args) {
        try {
            // Get scheduler instance
            Scheduler scheduler = new StdSchedulerFactory().getScheduler();
            scheduler.start();
            logger.info("Naukari Scheduler started successfully");
            
            // Create job detail for Naukari Job
            JobDetail job = JobBuilder.newJob(NaukariJob.class)
                    .withIdentity("naukariJob", "group1")
                    .build();
            
            // Trigger 1: Run at 9 AM daily (weekdays only)
            Trigger trigger9AM = TriggerBuilder.newTrigger()
                    .withIdentity("naukariTrigger9AM", "group1")
                    .withSchedule(CronScheduleBuilder.cronSchedule("0 0 9 ? * MON-FRI")) // 9 AM on weekdays
                    .forJob(job)
                    .build();
            
            // Trigger 2: Run at 1 PM daily (weekdays only)
            Trigger trigger1PM = TriggerBuilder.newTrigger()
                    .withIdentity("naukariTrigger1PM", "group1")
                    .withSchedule(CronScheduleBuilder.cronSchedule("0 0 13 ? * MON-FRI")) // 1 PM on weekdays
                    .forJob(job)
                    .build();
            
            // Schedule job with both triggers
            scheduler.scheduleJob(job, trigger9AM);
            scheduler.rescheduleJob(trigger1PM.getKey(), trigger1PM);
            
            logger.info("Naukari Job scheduled to run at 9:00 AM and 1:00 PM on weekdays");
            logger.info("Scheduler is now running. Press Ctrl+C to stop.");
            
            // Keep the scheduler running
            Thread.currentThread().join();
            
        } catch (SchedulerException | InterruptedException e) {
            logger.error("Failed to start scheduler: " + e.getMessage(), e);
            System.exit(1);
        }
    }
}
