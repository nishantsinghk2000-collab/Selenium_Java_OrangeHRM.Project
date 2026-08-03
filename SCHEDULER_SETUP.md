# Naukari Automation Scheduler Setup

## Overview
This setup schedules the Naukari automation task to run daily at **9:00 AM** and **1:00 PM** on weekdays (Monday-Friday) using Quartz Scheduler.

## Files Created/Modified

### 1. **pom.xml** (Modified)
Added Quartz Scheduler dependencies:
```xml
<dependency>
    <groupId>org.quartz-scheduler</groupId>
    <artifactId>quartz</artifactId>
    <version>2.3.2</version>
</dependency>
<dependency>
    <groupId>org.quartz-scheduler</groupId>
    <artifactId>quartz-jobs</artifactId>
    <version>2.3.2</version>
</dependency>
```

### 2. **NaukariJob.java** (New)
- Implements Quartz `Job` interface
- Contains the core automation logic extracted from `Naukari.java`
- Includes logging for job execution tracking
- Automatically adds timestamps to screenshots

### 3. **NaukariScheduler.java** (New)
- Sets up the Quartz Scheduler
- Schedules the job to run at 9 AM and 1 PM on weekdays
- Can be run as a standalone application

## How to Use

### Option 1: Run via NaukariScheduler (Recommended for Automated Scheduling)
```bash
# Build the project
mvn clean compile

# Run the scheduler
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"
```

The scheduler will:
- Start and begin listening for scheduled times
- Execute the job at 9:00 AM and 1:00 PM every weekday
- Continue running until you stop it (Ctrl+C)

### Option 2: Run Once Manually
You can still run the original `Naukari.java` class to execute the task immediately:
```bash
mvn exec:java -Dexec.mainClass="SeleniumPractice.Naukari"
```

### Option 3: Create an Executable JAR
To create a standalone JAR that runs the scheduler:
```bash
# Modify pom.xml shade plugin mainClass to:
<mainClass>SeleniumPractice.NaukariScheduler</mainClass>

# Build the fat jar
mvn clean package

# Run it
java -jar target/Selenium_Java-0.0.1-SNAPSHOT.jar
```

## Cron Schedule Explanation

### Current Schedule
```
0 0 9 ? * MON-FRI    → 9:00 AM on Monday-Friday
0 0 13 ? * MON-FRI   → 1:00 PM (13:00) on Monday-Friday
```

### To Modify Schedule
Edit the cron expressions in `NaukariScheduler.java`:

**Cron Format:** `minute hour day month ? dayOfWeek`

**Examples:**
- `0 0 9 * * ?` → 9 AM every day (including weekends)
- `0 0 9,13 * * ?` → 9 AM and 1 PM every day
- `0 0 9 ? * MON-FRI` → 9 AM on weekdays only (current)
- `0 */2 * * * ?` → Every 2 hours

## Environment Setup for Headless Mode (Optional)

If running on a server without display, enable headless mode:
```bash
# Set environment variable
set SELENIUM_HEADLESS=true

# Then run the scheduler
java -jar target/Selenium_Java-0.0.1-SNAPSHOT.jar
```

## Logging

Logs are automatically written to `Logs/app.log` using Log4j2. Check logs for:
- Job execution start/end times
- Screenshots saved location
- Any errors encountered

## Important Notes

1. **Credentials**: Currently hard-coded in `NaukariJob.java`. For production, consider:
   - Using environment variables
   - Using a properties file
   - Using a secure vault

2. **Screenshots**: Screenshots are now timestamped:
   - Format: `Screenshot_2026-08-03_09-15-45.png`
   - Location: `C:\Users\nisha\OneDrive\Desktop\Programming\`

3. **Error Handling**: If a job fails, it will log the error but won't retry automatically. You can modify this in the Job configuration.

4. **Running on Server**: 
   - For Windows: Use Windows Task Scheduler to launch the JAR
   - For Linux: Use cron or systemd service
   - For both: Keep the application running in background

## Docker Deployment (Optional)

To run as a Docker container on any system:

1. Create `Dockerfile`:
```dockerfile
FROM openjdk:21-slim
COPY target/Selenium_Java-0.0.1-SNAPSHOT.jar app.jar
ENV SELENIUM_HEADLESS=true
ENTRYPOINT ["java", "-jar", "app.jar"]
```

2. Build and run:
```bash
docker build -t naukari-scheduler .
docker run -d naukari-scheduler
```

## Troubleshooting

**Issue**: Job not running at scheduled times
- Check system time is correct
- Check logs in `Logs/app.log`
- Ensure scheduler is still running (not crashed)

**Issue**: Browser not launching
- Verify Chrome is installed
- Try running `Naukari.java` directly to test
- Check WebDriver logs

**Issue**: Credentials not working
- Verify credentials are correct in `NaukariJob.java`
- Check if Naukri website made changes to login form selectors

---

For further customization or issues, refer to:
- Quartz Documentation: http://www.quartz-scheduler.org/
- Selenium Documentation: https://www.selenium.dev/documentation/
