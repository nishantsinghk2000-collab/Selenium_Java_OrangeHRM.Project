@echo off
REM Test 2: Immediate Job Execution
REM This script runs the job RIGHT NOW to verify it works

title TEST 2 - IMMEDIATE JOB EXECUTION (70 seconds)
color 0C
cls

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║          TEST 2: IMMEDIATE JOB EXECUTION                      ║
echo ║                                                                ║
echo ║  This test runs the job RIGHT NOW (don't wait until 9 AM)     ║
echo ║                                                                ║
echo ║  Expected:                                                     ║
echo ║  • Browser opens                                              ║
echo ║  • Logs into naukri.com                                       ║
echo ║  • Refreshes profile                                          ║
echo ║  • Saves screenshot                                           ║
echo ║  • Takes ~70 seconds                                          ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo Step 1 of 5: Checking compiled classes...
echo.

cd /d "%~dp0"

REM Check if shaded JAR exists
if not exist "target\Selenium_Java-0.0.1-SNAPSHOT.jar" (
    echo.
    echo ❌ ERROR: Compiled JAR not found!
    echo.
    echo SOLUTION: Need to compile the project first
    echo.
    echo Using Eclipse IDE:
    echo   1. Right-click project: Selenium_Java_OrangeHRM.Project
    echo   2. Click: Build Project
    echo   3. Wait for build to complete
    echo   4. Run this script again
    echo.
    pause
    exit /b 1
)

echo ✓ Compiled JAR found
echo.
echo Step 2 of 5: Running JOB NOW...
echo.
echo ════════════════════════════════════════════════════════════════
echo  WATCH THE BROWSER! The job will run immediately below
echo ════════════════════════════════════════════════════════════════
echo.

java -cp "target\Selenium_Java-0.0.1-SNAPSHOT.jar" SeleniumPractice.NaukariSchedulerTest immediate

echo.
echo ════════════════════════════════════════════════════════════════
echo.
echo ✓ TEST 2 COMPLETE
echo.
echo IF YOU SAW:
echo   • Browser opened and logged in
echo   • Screenshot was saved
echo   • Test showed "Test completed"
echo.
echo THEN: Test 2 PASSED ✓
echo.
echo VERIFY: Check for screenshot file at:
echo   C:\Users\nisha\OneDrive\Desktop\Programming\Screenshot_*.png
echo.
echo NEXT STEP: Double-click 4_run_production_scheduler.bat
echo.
pause
exit /b 0
