# HOW TO VERIFY THE SCHEDULER IS WORKING

## 📍 What You Need to Know

Your Naukari automation is now scheduled to run:
- **9:00 AM** every weekday (Monday-Friday)
- **1:00 PM (13:00)** every weekday (Monday-Friday)

To verify it's working correctly, follow the steps below.

---

## ✅ STEP-BY-STEP VERIFICATION (30 minutes total)

### 🟢 STEP 1: Validate the Schedule (2 minutes)

**Why?** To confirm the cron expressions are correct and the job will actually run at 9 AM and 1 PM.

**Option A - Using Batch Script (Easiest):**
```
Double-click: 1_validate_cron.bat
```

**Option B - Using Command Line:**
```powershell
cd C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project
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

**✅ If you see "Valid Cron Expression" → Go to Step 2**
**❌ If you see "INVALID" → There's a syntax error, contact support**

---

### 🟢 STEP 2: Test Job Execution (70 seconds)

**Why?** To verify the job actually works before waiting until 9 AM. The browser will open, log in, refresh profile, and save a screenshot.

**Option A - Using Batch Script (Easiest):**
```
Double-click: 2_test_job_immediate.bat
```

**Option B - Using Command Line:**
```powershell
cd C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="immediate"
```

**What Happens:**
- Console shows: "Test Mode: IMMEDIATE EXECUTION"
- Browser opens (or headless if SELENIUM_HEADLESS=true)
- Logs into naukri.com
- Refreshes profile
- Saves screenshot with timestamp
- Takes ~60 seconds total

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
   • Browser: Chrome
   • Logs: Check 'Logs/app.log' for detailed execution info

⏳ Waiting for job execution...
   ... still waiting (15 seconds remaining)
✓ Test completed. Check 'Logs/app.log' for detailed execution logs.
```

**✅ If job completes without error → Go to Step 3**
**❌ If it fails → See Troubleshooting section below**

**Verify Screenshots Saved:**
```
✅ Check: C:\Users\nisha\OneDrive\Desktop\Programming\
You should see: Screenshot_2026-08-03_15-45-23.png (or similar with timestamp)
```

---

### 🟢 STEP 3: Test Scheduler Trigger (2+ minutes)

**Why?** To confirm Quartz scheduler correctly triggers jobs at scheduled times. The job should run automatically in ~2 minutes without you clicking anything.

**Option A - Using Batch Script (Easiest):**
```
Double-click: 3_test_scheduler_2min.bat
```

**Option B - Using Command Line:**
```powershell
cd C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="test"
```

**What Happens:**
- Console shows: "Test Mode: 2-MINUTE DELAY"
- Scheduler starts and waits
- After ~2 minutes, job automatically runs
- Screenshot saves automatically
- Shows completion message

**Expected Output:**
```
📋 Test Mode: 2-MINUTE DELAY
The job will run in approximately 2 minutes at: 2026-08-03 15:47:23
Keep this window open to monitor execution.

✓ Job scheduled
⏰ Next Execution: 2026-08-03 15:47:23

⏳ Waiting for job execution...
   ... still waiting (120 seconds remaining)
   [After ~2 minutes, job runs automatically]
   ... still waiting (60 seconds remaining)
✓ Test completed. Check 'Logs/app.log' for detailed execution logs.
```

**✅ If job runs automatically after 2 minutes → Scheduler is working!**
**❌ If nothing happens → Check Step 4 for logs**

---

### 🟢 STEP 4: Check Execution Logs

**Why?** To see detailed information about what happened during execution.

**Option A - Using Batch Script (Easiest):**
```
Double-click: 5_view_logs.bat
```

**Option B - Using PowerShell:**
```powershell
Get-Content -Path "C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project\Logs\app.log" -Tail 50
```

**Option C - Open in Notepad:**
```
Open: C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project\Logs\app.log
```

**What to Look For (Successful Execution):**
```
[INFO] Starting Naukari Job at: 2026-08-03 15:45:23
[INFO] ✓ Scheduler started successfully
[INFO] Parent Title: Naukri.com - Home
[INFO] Screenshot saved to: C:\Users\nisha\OneDrive\Desktop\Programming\Screenshot_2026-08-03_15-45-23.png
[INFO] WebDriver closed
[INFO] Naukari Job completed successfully at: 2026-08-03 15:46:45
```

**What to Look For (If Failed):**
```
[ERROR] Naukari Job failed with error: <error message>
[ERROR] Element not found: <xpath>
[ERROR] Login failed
```

If you see errors, use the Troubleshooting section below.

---

## 🚀 STEP 5: Run Production Scheduler

**Once all 4 steps above pass, your scheduler is ready!**

**Option A - Using Batch Script (Easiest):**
```
Double-click: 4_run_production_scheduler.bat
```

**Option B - Using Command Line:**
```powershell
cd C:\Users\nisha\eclipse-workspace\Selenium_Java_OrangeHRM.Project
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"
```

**Expected Output:**
```
✓ Scheduler started successfully
Naukari Job scheduled to run at 9:00 AM and 1:00 PM on weekdays
Scheduler is now running. Press Ctrl+C to stop.
```

**🎯 The scheduler is now running!**
- Job will run at 9:00 AM every weekday
- Job will run at 1:00 PM every weekday
- Keep the command window open for it to work
- Check `Logs/app.log` after each run for confirmation

---

## 🔍 TROUBLESHOOTING

### Problem: "Chrome not found" Error

**Cause:** Chrome browser is not installed or not in PATH

**Solution:**
1. Install Google Chrome from https://www.google.com/chrome/
2. Retry the test

**Alternative:** Use headless mode:
```powershell
set SELENIUM_HEADLESS=true
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="immediate"
```

---

### Problem: "Login failed" or "Element not found"

**Cause:** Either credentials are wrong or Naukri changed their website layout

**Solution:**

1. **Check Credentials** in `NaukariJob.java`:
   ```java
   private static final String USERNAME = "nishantsinghk2000@gmail.com";
   private static final String PASSWORD = "Nishant@123";
   ```

2. **Test Login Manually:**
   - Open https://www.naukri.com/mnjuser/homepage in your browser
   - Try logging in manually with those credentials
   - If it fails, update the credentials in `NaukariJob.java`

3. **Check Element Selectors:**
   - Right-click on login button in browser → "Inspect"
   - Find the XPath for the element
   - Update it in `NaukariJob.java` if it changed

---

### Problem: Scheduler Starts But Job Never Runs

**Cause:** System time is wrong or scheduler crashed

**Solution:**
1. Check system time: `echo %date% %time%`
2. Check logs: Run `5_view_logs.bat`
3. Restart scheduler: Stop the window (Ctrl+C) and run again
4. Try immediate test: `2_test_job_immediate.bat`

---

### Problem: "Screenshot not found"

**Cause:** Path doesn't exist or no write permission

**Solution:**
1. Create folder if missing:
   ```powershell
   New-Item -Path "C:\Users\nisha\OneDrive\Desktop\Programming" -ItemType Directory -Force
   ```

2. Check folder permissions:
   - Right-click folder → Properties → Security
   - Ensure your user has full control

3. Try different path in `NaukariJob.java`:
   ```java
   File destination = new File("C:\\Users\\nisha\\Desktop\\Screenshot_" + timestamp + ".png");
   ```

---

### Problem: "Port already in use"

**Cause:** Another scheduler instance is already running

**Solution:**
```powershell
# Kill all Java processes
Get-Process java | Stop-Process -Force

# Try again
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"
```

---

## ✅ VERIFICATION CHECKLIST

Before you can confirm the scheduler is working, verify these:

- [ ] **Cron Expressions Valid** - Run Step 1, see "✓ Valid Cron Expression"
- [ ] **Job Runs Now** - Run Step 2, see browser open and screenshot save
- [ ] **Scheduler Triggers** - Run Step 3, see job run automatically after 2 minutes
- [ ] **Logs Show Success** - Run Step 4, see "[INFO] ...completed successfully"
- [ ] **Screenshots Saved** - Check `C:\Users\nisha\OneDrive\Desktop\Programming\`
- [ ] **Production Scheduler Starts** - Run Step 5, see "Scheduler is now running"

**✅ If ALL checks pass → Your scheduler is working perfectly!**

---

## 📋 Quick Commands Reference

| Task | Command |
|------|---------|
| Validate cron | `mvn exec:java -Dexec.mainClass="SeleniumPractice.CronExpressionValidator"` |
| Test immediate | `mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="immediate"` |
| Test 2-min delay | `mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="test"` |
| Production run | `mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"` |
| View logs (PS) | `Get-Content -Path "Logs/app.log" -Tail 50` |
| View logs (Notepad) | `notepad "Logs/app.log"` |

---

## 🎯 Summary

| Step | Action | Expected Result | Time |
|------|--------|-----------------|------|
| 1 | Run CronExpressionValidator | See valid cron times | 2 min |
| 2 | Run immediate test | Browser opens, screenshot saves | 1 min |
| 3 | Run 2-min delay test | Job runs automatically | 2 min |
| 4 | Check logs | See success messages | 1 min |
| 5 | Run production scheduler | "Scheduler is now running" | ongoing |

**Total verification time: ~7 minutes**

**Then your scheduler runs automatically every weekday at 9 AM and 1 PM!** 🎉

---

## 📞 Need Help?

1. Check `TESTING_GUIDE.md` for detailed testing information
2. Check `SCHEDULER_SETUP.md` for setup details
3. Check `QUICK_REFERENCE.md` for quick commands
4. Check `Logs/app.log` for error messages
5. Review the code in `NaukariJob.java` and `NaukariScheduler.java`

---

**Your scheduler is ready to automate your Naukri profile refresh at 9 AM and 1 PM! ✅**
