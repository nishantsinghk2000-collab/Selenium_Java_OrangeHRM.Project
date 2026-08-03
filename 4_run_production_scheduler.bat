@echo off
REM Production Scheduler Script
REM This script runs the actual scheduler that will execute at 9 AM and 1 PM

title NAUKARI PRODUCTION SCHEDULER (Running at 9 AM & 1 PM)
color 0B
cls

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║        NAUKARI PRODUCTION SCHEDULER - RUNNING NOW             ║
echo ║                                                                ║
echo ║  This is the FINAL step! The scheduler is now active and      ║
echo ║  will run your job automatically at:                          ║
echo ║                                                                ║
echo ║  • 9:00 AM every weekday (Monday-Friday)                      ║
echo ║  • 1:00 PM every weekday (Monday-Friday)                      ║
echo ║                                                                ║
echo ║  IMPORTANT: KEEP THIS WINDOW OPEN!                            ║
echo ║  (You can minimize it, but don't close it)                    ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo Current Time: %date% %time%
echo.
echo Step 1 of 3: Compiling...
echo.

cd /d "%~dp0"
mvn clean compile -q

echo Step 2 of 3: Starting scheduler...
echo.
echo ════════════════════════════════════════════════════════════════
echo.

mvn -q exec:java -Dexec.mainClass="SeleniumPractice.NaukariScheduler"

echo.
echo ════════════════════════════════════════════════════════════════
echo.
echo Scheduler stopped.
echo.
pause
exit /b 0
