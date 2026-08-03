# Quick Reference: How to Verify the Scheduler Works

## 🚀 Quick Test (3 Commands)

### 1️⃣ Verify Schedule is Correct
```powershell
mvn compile
mvn exec:java -Dexec.mainClass="SeleniumPractice.CronExpressionValidator"
```
**Expected:** Shows next 5 execution times at 9 AM and 1 PM on weekdays

---

### 2️⃣ Test Job Works NOW (Don't Wait Until 9 AM!)
```powershell
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="immediate"
```
**Expected:** Browser opens, Naukri login happens, screenshot saves in ~60 seconds

---

### 3️⃣ Test Scheduler Triggers Job (2-Minute Wait)
```powershell
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="test"
```
**Expected:** Scheduler starts, job runs automatically in ~2 minutes

---

## ✅ After Tests Pass

### Run Production Scheduler (Runs at 9 AM & 1 PM)
```powershell
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"
```
Keep this window open! The job will run automatically at 9 AM and 1 PM every weekday.

---

## 📋 Checklist

- [ ] Step 1: Cron expressions validated ✓
- [ ] Step 2: Job executed immediately ✓
- [ ] Step 3: Scheduler triggered job in 2 minutes ✓
- [ ] Step 4: Screenshots were saved
- [ ] Step 5: Logs show successful execution
- [ ] Step 6: Production scheduler running

✅ **If all checks pass, your scheduler is working!**

---

## 📊 Where to Check Results

### Logs
```powershell
# View last 50 lines
Get-Content -Path "Logs/app.log" -Tail 50

# Or open in notepad
notepad "Logs/app.log"
```

### Screenshots
```
C:\Users\nisha\OneDrive\Desktop\Programming\
```

Look for files named: `Screenshot_2026-08-03_15-45-23.png` with timestamps

---

## ❓ Most Common Issues

| Issue | Solution |
|-------|----------|
| "Chrome not found" | Install Chrome or verify path |
| "Login failed" | Check username/password in NaukariJob.java |
| "Element not found" | Naukri.com may have changed layout - update XPath selectors |
| "Scheduler starts but no job" | Check Logs/app.log for errors |
| "Screenshot not saving" | Verify folder exists: `C:\Users\nisha\OneDrive\Desktop\Programming\` |

---

## 📝 Files Created

1. **NaukariJob.java** - The actual job that runs (extracted from Naukari.java)
2. **NaukariScheduler.java** - Production scheduler (runs at 9 AM & 1 PM)
3. **NaukariSchedulerTest.java** - Test scheduler (immediate or 2-min delay)
4. **CronExpressionValidator.java** - Validates cron expressions
5. **SCHEDULER_SETUP.md** - Full setup instructions
6. **TESTING_GUIDE.md** - Detailed testing guide
7. **QUICK_REFERENCE.md** - This file

---

## 🎯 Summary

**To verify the scheduler works:**

1. Run the **immediate test** to confirm the job logic works
2. Run the **2-minute delay test** to confirm the scheduler triggers
3. Check **logs** to see execution details
4. Run the **production scheduler** when ready

🎉 **Once all tests pass, your job will run automatically at 9 AM and 1 PM every weekday!**

---

## 🔗 Related Files

- `pom.xml` - Added Quartz Scheduler dependencies
- `src/main/java/SeleniumPractice/Naukari.java` - Original one-time run script
- `src/main/java/SeleniumPractice/NaukariJob.java` - ⭐ Job class for scheduler
- `src/main/java/SeleniumPractice/NaukariScheduler.java` - ⭐ Production scheduler
- `src/main/java/SeleniumPractice/NaukariSchedulerTest.java` - ⭐ Test scheduler
- `Logs/app.log` - Execution logs
