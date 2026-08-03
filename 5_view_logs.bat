@echo off
REM View Logs Script
REM This script displays the app.log file to see execution details

title LOGS VIEWER - See Execution Details
color 0F
cls

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║              NAUKARI SCHEDULER - LOGS VIEWER                  ║
echo ║                                                                ║
echo ║  This shows the last execution details and any errors.        ║
echo ║                                                                ║
echo ║  Look for:                                                     ║
echo ║  ✓ "Starting Naukari Job at:"                                 ║
echo ║  ✓ "Screenshot saved to:"                                     ║
echo ║  ✓ "completed successfully"                                   ║
echo ║                                                                ║
echo ║  If you see these = Job worked! ✓                             ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0"

REM Check if log file exists
if not exist "Logs\app.log" (
    echo ERROR: Logs\app.log not found!
    echo.
    echo This means the job hasn't run yet.
    echo.
    echo WHAT TO DO:
    echo   1. Run: 2_test_job_immediate.bat
    echo   2. Wait for it to complete
    echo   3. Then run this script again
    echo.
    pause
    exit /b 1
)

echo Last 100 lines of execution log:
echo ════════════════════════════════════════════════════════════════
echo.

powershell -Command "Get-Content -Path 'Logs\app.log' -Tail 100"

echo.
echo ════════════════════════════════════════════════════════════════
echo.
echo LOOK FOR:
echo   ✓ "[INFO] Starting Naukari Job at:"
echo   ✓ "[INFO] Screenshot saved to:"
echo   ✓ "[INFO] Naukari Job completed successfully"
echo.
echo If you see these messages = Everything is working! ✓
echo.
pause
exit /b 0
