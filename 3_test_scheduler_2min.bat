@echo off
REM Test Script for Scheduler Trigger
REM This script tests that Quartz scheduler can trigger jobs correctly
REM The job will run in ~2 minutes

echo.
echo ========================================
echo SCHEDULER TRIGGER TEST (2-Minute Delay)
echo ========================================
echo.
echo This will test if Quartz scheduler works correctly.
echo The job will automatically run in approximately 2 minutes.
echo.
echo Expected sequence:
echo   1. Scheduler starts
echo   2. Wait ~2 minutes
echo   3. Job runs automatically
echo   4. Screenshots saved
echo.
echo Keep this window open during the test!
echo Press any key to start...
pause

mvn compile
mvn exec:java -Dexec.mainClass="SeleniumPractice.NaukariSchedulerTest" -Dexec.args="test"

echo.
echo Test completed!
echo Check Logs/app.log for detailed execution info.
echo.
pause
