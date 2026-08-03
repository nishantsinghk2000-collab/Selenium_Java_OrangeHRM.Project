@echo off
REM MASTER TEST SCRIPT - SIMPLIFIED (No Maven Required)
REM This script guides you through all tests using the compiled JAR

title NAUKARI SCHEDULER - COMPLETE TEST SUITE (SIMPLIFIED)
color 0B
cls

setlocal enabledelayedexpansion

:START
cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║        NAUKARI SCHEDULER - COMPLETE TEST SUITE                ║
echo ║           (Simplified - No Maven Required)                     ║
echo ║                                                                ║
echo ║  This will guide you through all tests to verify that your     ║
echo ║  scheduler works and will run automatically at 9 AM and 1 PM  ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0"

REM Check if compiled JAR exists
if not exist "target\Selenium_Java-0.0.1-SNAPSHOT.jar" (
    echo ❌ ERROR: Compiled JAR not found!
    echo.
    echo SOLUTION: You need to compile the project first
    echo.
    echo HOW TO FIX:
    echo   1. Open Eclipse IDE
    echo   2. Right-click on project: Selenium_Java_OrangeHRM.Project
    echo   3. Click: Build Project
    echo   4. Wait for "Build complete" message in Console tab
    echo   5. Close Eclipse (optional)
    echo   6. Run this script again
    echo.
    echo Or run: DIAGNOSE.bat
    echo.
    pause
    goto EXIT
)

echo ✓ Project is compiled and ready!
echo.
echo Choose what to do:
echo.
echo   1 = Run TEST 1 (Cron Validator - validates schedule)
echo   2 = Run TEST 2 (Immediate Job - runs NOW, not at 9 AM/1 PM)
echo   3 = Run TEST 3 (Production Scheduler - runs jobs at scheduled times)
echo   4 = View LOGS (see previous results)
echo   5 = Run DIAGNOSTIC (check system configuration)
echo.
echo   A = Run ALL TESTS in sequence (Recommended)
echo   X = Exit
echo.

set /p choice="Enter your choice (1-5, A, or X): "

if "%choice%"=="1" (
    echo.
    echo Running TEST 1: Cron Validator...
    echo.
    call 1_validate_cron.bat
    goto START
)

if "%choice%"=="2" (
    echo.
    echo Running TEST 2: Immediate Job...
    echo.
    call 2_test_job_immediate.bat
    goto START
)

if "%choice%"=="3" (
    echo.
    echo Running TEST 3: Production Scheduler...
    echo.
    call 4_run_production_scheduler.bat
    goto START
)

if "%choice%"=="4" (
    echo.
    echo Viewing LOGS...
    echo.
    call 5_view_logs.bat
    goto START
)

if "%choice%"=="5" (
    echo.
    echo Running DIAGNOSTIC...
    echo.
    call DIAGNOSE.bat
    goto START
)

if /i "%choice%"=="A" (
    goto RUN_ALL
)

if /i "%choice%"=="X" (
    echo.
    echo Exiting...
    exit /b 0
)

echo Invalid choice! Please try again.
timeout /t 2 /nobreak
goto START


:RUN_ALL
cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║              RUNNING ALL TESTS IN SEQUENCE                    ║
echo ║                                                                ║
echo ║  Test 1: Validate Cron Expression                             ║
echo ║  Test 2: Test Job Immediately                                 ║
echo ║  Test 3: Production Scheduler                                 ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo.

echo ════════════════════════════════════════════════════════════════
echo TEST 1: VALIDATE CRON EXPRESSION
echo ════════════════════════════════════════════════════════════════
echo.
call 1_validate_cron.bat

cls
echo.
echo ════════════════════════════════════════════════════════════════
echo TEST 2: TEST JOB IMMEDIATELY
echo ════════════════════════════════════════════════════════════════
echo.
call 2_test_job_immediate.bat

cls
echo.
echo ════════════════════════════════════════════════════════════════
echo TEST 3: PRODUCTION SCHEDULER (FINAL STEP)
echo ════════════════════════════════════════════════════════════════
echo.
echo Ready to start production scheduler?
echo This will run your job at 9 AM and 1 PM every weekday.
echo.
echo Start? (y/n): 
set /p start_prod="Enter choice: "
if /i "%start_prod%"=="y" (
    call 4_run_production_scheduler.bat
) else (
    echo.
    echo Production scheduler not started.
    echo You can run it later with: 4_run_production_scheduler.bat
    echo.
    pause
)

cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║              ALL TESTS COMPLETE!                              ║
echo ║                                                                ║
echo ║  Your Naukari scheduler is now configured!                    ║
echo ║                                                                ║
echo ║  ✓ Job runs at 9:00 AM every weekday                          ║
echo ║  ✓ Job runs at 1:00 PM every weekday                          ║
echo ║                                                                ║
echo ║  Keep the production scheduler window open for daily runs.    ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause
goto START

:EXIT
echo.
echo Exiting...
exit /b 1
