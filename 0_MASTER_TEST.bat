@echo off
REM MASTER TEST SCRIPT
REM This script guides you through all 5 tests in order

title NAUKARI SCHEDULER - COMPLETE TEST SUITE (MASTER)
color 0B
cls

setlocal enabledelayedexpansion

:START
cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║        NAUKARI SCHEDULER - COMPLETE TEST SUITE                ║
echo ║                                                                ║
echo ║  This will guide you through ALL tests to verify that your     ║
echo ║  scheduler works and will run automatically at 9 AM and 1 PM  ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo Choose what to do:
echo.
echo   1 = Run TEST 1 (Validate Cron - 2 min)
echo   2 = Run TEST 2 (Job Immediate - 70 sec)
echo   3 = Run TEST 3 (Scheduler Test - 2 min, OPTIONAL)
echo   4 = Run TEST 4 (Production Scheduler)
echo   5 = View LOGS (See results)
echo.
echo   A = Run ALL TESTS in sequence (Recommended)
echo   X = Exit
echo.

set /p choice="Enter your choice (1-5, A, or X): "

if "%choice%"=="1" (
    echo.
    echo Running TEST 1...
    call 1_validate_cron.bat
    goto START
)

if "%choice%"=="2" (
    echo.
    echo Running TEST 2...
    call 2_test_job_immediate.bat
    goto START
)

if "%choice%"=="3" (
    echo.
    echo Running TEST 3...
    call 3_test_scheduler_2min.bat
    goto START
)

if "%choice%"=="4" (
    echo.
    echo Running TEST 4...
    call 4_run_production_scheduler.bat
    goto START
)

if "%choice%"=="5" (
    echo.
    echo Viewing LOGS...
    call 5_view_logs.bat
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
echo ║  Test 1: Validate Cron Expression (2 min)                     ║
echo ║  Test 2: Test Job Immediately (70 sec)                        ║
echo ║  Test 3: Test Scheduler Trigger (OPTIONAL - 2 min)            ║
echo ║  Test 4: Production Scheduler                                 ║
echo ║  Test 5: View Logs                                            ║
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
echo TEST 3: TEST SCHEDULER TRIGGER (OPTIONAL)
echo ════════════════════════════════════════════════════════════════
echo.
echo Skip this? (y/n): 
set /p skip_test3="Enter choice: "
if /i "%skip_test3%"=="n" (
    call 3_test_scheduler_2min.bat
)

cls
echo.
echo ════════════════════════════════════════════════════════════════
echo TEST 4: PRODUCTION SCHEDULER (FINAL STEP)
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
echo ════════════════════════════════════════════════════════════════
echo TEST 5: VIEW LOGS
echo ════════════════════════════════════════════════════════════════
echo.
call 5_view_logs.bat

cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║              ALL TESTS COMPLETE!                              ║
echo ║                                                                ║
echo ║  Your Naukari scheduler is now running!                       ║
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
