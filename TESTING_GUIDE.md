# Testing Guide: Naukari Scheduler Verification

## Quick Start - Test the Job Works in 3 Steps

### Step 1: Verify Cron Expressions ✓
Run this to confirm the schedule is correct:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="SeleniumPractice.CronExpressionValidator"
```

**Expected Output:**
```
9 AM on Weekdays
   Expression: 0 0 9 ? * MON-FRI
   ✓ Valid Cron Expression
   Next 5 execution times:
     1. 2026-08-04 09:00:00
     2. 2026-08-05 09:00:00
     3. 2026-08-06 09:00:00
     4. 2026-08-07 09:00:00
     5. 2026-08-08 09:00:00
```

If you see ❌ INVALID, there's a cron syntax error that needs fixing.

---

### Step 2: Test Job Execution Immediately ⏱️

Run this to verify the job actually works before waiting until 9 AM:

```bash
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="immediate"
```

**What happens:**
- Naukari automation runs **RIGHT NOW** (not at 9 AM)
- Browser opens and logs into naukri.com
- Profile is refreshed
- Screenshot is saved
- Job completes and shows in logs

**Expected Output:**
```
========================================
NAUKARI SCHEDULER TEST
========================================
Current Time: 2026-08-03 15:45:23
Mode: immediate
========================================

✓ Scheduler started successfully
📋 Test Mode: IMMEDIATE EXECUTION
The job will run RIGHT NOW to test if it works.

✓ Job scheduled
⏰ Next Execution: IMMEDIATELY
📊 Job Details:
   • Class: NaukariJob
   • Task: Naukri.com profile refresh
   • Browser: Chrome (Headless if SELENIUM_HEADLESS=true)
   • Logs: Check 'Logs/app.log' for detailed execution info

⏳ Waiting for job execution...
Keep this window open until execution completes.

   ... still waiting (15 seconds remaining)
✓ Test completed. Check 'Logs/app.log' for detailed execution logs.
```

**If this works:**
- ✅ Your job logic is correct
- ✅ Selenium and Chrome setup is working
- ✅ Credentials are valid
- ✅ File saving path exists

**If this fails:**
- Check error message in console
- Check `Logs/app.log` for detailed error
- Verify Chrome is installed
- Verify Naukri.com credentials are correct

---

### Step 3: Test Scheduled Execution (2-Minute Delay) ⏳

Run this to test the scheduler WITHOUT waiting until 9 AM:

```bash
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="test"
```

**What happens:**
- Scheduler starts and waits 2 minutes
- Job automatically executes at the scheduled time (in ~2 minutes)
- Tests that Quartz scheduler actually triggers jobs correctly

**Expected Output:**
```
========================================
NAUKARI SCHEDULER TEST
========================================
Current Time: 2026-08-03 15:45:23
Mode: test
========================================

✓ Scheduler started successfully
📋 Test Mode: 2-MINUTE DELAY
The job will run in approximately 2 minutes at: 2026-08-03 15:47:23
Keep this window open to monitor execution.

✓ Job scheduled
⏰ Next Execution: 2026-08-03 15:47:23

📊 Job Details:
   • Class: NaukariJob
   • Task: Naukri.com profile refresh
   • Browser: Chrome (Headless if SELENIUM_HEADLESS=true)
   • Logs: Check 'Logs/app.log' for detailed execution info

⏳ Waiting for job execution...
Keep this window open until execution completes.

   ... still waiting (140 seconds remaining)
   ... still waiting (130 seconds remaining)
   ... still waiting (120 seconds remaining)
   ... still waiting (60 seconds remaining)
✓ Test completed. Check 'Logs/app.log' for detailed execution logs.
```

**If this works:**
- ✅ Quartz scheduler is correctly triggering jobs
- ✅ The scheduler will run at 9 AM and 1 PM as configured

**If this fails:**
- Check `Logs/app.log` for scheduler errors
- Verify system date/time is correct
- Check if port 5432 (or configured Quartz port) is available

---

## Method 2: Run the Production Scheduler

Once tested, run the actual scheduler that will run at 9 AM and 1 PM:

```bash
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"
```

**Output:**
```
Naukari Job scheduled to run at 9:00 AM and 1:00 PM on weekdays
Scheduler is now running. Press Ctrl+C to stop.
```

The scheduler will now run automatically at:
- **9:00 AM** Monday-Friday
- **1:00 PM (13:00)** Monday-Friday

---

## Method 3: Verify via Logs

After any execution, check the logs:

```bash
# Windows PowerShell
Get-Content -Path "C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project\Logs\app.log" -Tail 50

# Or open directly
notepad "C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project\Logs\app.log"
```

**What to look for:**
```
[INFO] Starting Naukari Job at: 2026-08-03 15:45:23
[INFO] Parent Title: Naukri.com - Home
[INFO] Screenshot saved to: C:\Users\nisha\OneDrive\Desktop\Programming\Screenshot_2026-08-03_15-45-23.png
[INFO] WebDriver closed
[INFO] Naukari Job completed successfully at: 2026-08-03 15:46:45
```

If you see errors, they'll be logged here with full stack traces.

---

## Method 4: Create Executable JAR (For Production Deployment)

Once verified, create a standalone JAR:

```bash
mvn clean package
```

This creates: `target\Selenium_Java-0.0.1-SNAPSHOT.jar`

Run it anytime:
```bash
java -jar target/Selenium_Java-0.0.1-SNAPSHOT.jar
```

---

## Troubleshooting Checklist

### ❌ "Chrome not found" or browser won't open
- [ ] Chrome is installed on your system
- [ ] Run in non-headless mode first (remove SELENIUM_HEADLESS env var)
- [ ] Try the `Naukari.java` direct test first

### ❌ "Login failed" or "Element not found"
- [ ] Verify credentials in `NaukariJob.java` are correct
- [ ] Visit naukri.com manually to ensure site is accessible
- [ ] Check if Naukri changed their login form (XPath selectors may have changed)
- [ ] Review browser console in manual test for JavaScript errors

### ❌ Scheduler starts but job doesn't run
- [ ] Verify system time is correct
- [ ] Run CronExpressionValidator to ensure cron syntax is valid
- [ ] Check `Logs/app.log` for scheduler errors
- [ ] Ensure scheduler window stays open (don't close the terminal)

### ❌ "Port already in use" error
- [ ] Another scheduler instance is running
- [ ] Kill existing Java processes:
  ```bash
  Get-Process java | Stop-Process -Force
  ```

### ❌ Screenshot not saving
- [ ] Verify path exists: `C:\Users\nisha\OneDrive\Desktop\Programming\`
- [ ] Check file permissions on that directory
- [ ] Try running with admin privileges

---

## Advanced Testing: Custom Schedule

To test with a custom time (e.g., run every 5 minutes):

Edit `NaukariScheduler.java` and change the cron expression:

```java
// Original (9 AM and 1 PM weekdays)
CronScheduleBuilder.cronSchedule("0 0 9 ? * MON-FRI")

// Change to: Every 5 minutes
CronScheduleBuilder.cronSchedule("0 */5 * * * ?")

// Or: Every minute (for quick testing)
CronScheduleBuilder.cronSchedule("0 * * * * ?")
```

Then recompile and run.

---

## Windows Task Scheduler Integration (Permanent Automation)

To run the scheduler permanently on Windows startup:

### 1. Create a BAT file (`run_naukari_scheduler.bat`):
```batch
@echo off
REM Navigate to project directory
cd /d "C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project"

REM Run the scheduler
java -jar target/Selenium_Java-0.0.1-SNAPSHOT.jar
pause
```

### 2. Create a VBS wrapper (`run_naukari_hidden.vbs`):
```vbscript
Set WshShell = CreateObject("WScript.Shell")
WshShell.Run """C:\path\to\run_naukari_scheduler.bat""", 0
```

### 3. Add to Windows Task Scheduler:
- Open Task Scheduler (type `taskschd.msc` in Windows)
- Click "Create Basic Task"
- Name: "Naukari Scheduler"
- Trigger: "At startup" or "On a schedule"
- Action: Start program: `C:\path\to\run_naukari_hidden.vbs`
- Check "Run whether user is logged in or not"
- Check "Run with highest privileges"

---

## Expected Next Runs (Today)

Run this command to see when the job will actually execute:

```bash
mvn exec:java -Dexec.mainClass="SeleniumPractice.CronExpressionValidator"
```

Look for the "9 AM on Weekdays" and "1 PM on Weekdays" sections to see exact execution times.

---

## Summary: How to Verify It's Working

| Step | Command | Result |
|------|---------|--------|
| 1 | Validate cron | Check if schedule syntax is correct |
| 2 | Run immediate test | Verify job logic works now |
| 3 | Run 2-min delay test | Verify scheduler triggers jobs |
| 4 | Check logs | See detailed execution info |
| 5 | Run production scheduler | Job runs at 9 AM & 1 PM |

Once all 5 steps pass, your scheduler is working correctly! ✅

---

## Questions?

Check these files for more info:
- `SCHEDULER_SETUP.md` - Initial setup instructions
- `NaukariScheduler.java` - Production scheduler code
- `NaukariSchedulerTest.java` - Test scheduler code
- `NaukariJob.java` - Job implementation
- `Logs/app.log` - Execution logs
