@echo off
REM SIMPLE TEST RUNNER - No Maven required
REM This directly runs the compiled classes using Java

title TEST 1 - CRON VALIDATOR (Simple)
color 0A
cls

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║          TEST 1: CRON EXPRESSION VALIDATOR                    ║
echo ║                (Direct Java Execution)                        ║
echo ║                                                                ║
echo ║  This validates the schedule: 9:00 AM and 1:00 PM             ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0"

REM Check if compiled class exists
if not exist "target\classes\SeleniumPractice\CronExpressionValidator.class" (
    echo.
    echo ❌ ERROR: Compiled classes not found!
    echo.
    echo SOLUTION: You need to compile the project first
    echo.
    echo METHOD 1 (Recommended - Using Eclipse):
    echo   1. Open Eclipse IDE
    echo   2. Right-click on project: Selenium_Java_OrangeHRM.Project
    echo   3. Click: Build Project
    echo   4. Wait for build to complete (see Console tab)
    echo   5. Come back here and run this script again
    echo.
    echo METHOD 2 (Using Maven command line):
    echo   1. Make sure Maven is installed and in PATH
    echo   2. Open command prompt in this folder
    echo   3. Run: mvn clean compile
    echo   4. Run this script again
    echo.
    pause
    exit /b 1
)

echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo.
    echo ❌ ERROR: Java is not in your PATH
    echo.
    echo SOLUTION:
    echo   1. Install Java JDK 21 or higher
    echo   2. Add Java to your Windows PATH:
    echo      • Right-click "This PC" → Properties
    echo      • Click "Advanced system settings"
    echo      • Click "Environment Variables"
    echo      • Edit PATH and add Java bin folder (e.g., C:\Program Files\Java\jdk-21\bin)
    echo      • Click OK, OK, OK
    echo   3. Open a NEW command prompt (so PATH takes effect)
    echo   4. Run this script again
    echo.
    pause
    exit /b 1
)

echo ✓ Java found
echo.
echo Running CronExpressionValidator...
echo ════════════════════════════════════════════════════════════════
echo.

REM Use the shaded JAR that includes all dependencies
java -cp "target\Selenium_Java-0.0.1-SNAPSHOT.jar" SeleniumPractice.CronExpressionValidator

if %errorlevel% equ 0 (
    echo.
    echo ════════════════════════════════════════════════════════════════
    echo.
    echo ✓ TEST PASSED!
    echo.
    echo IF YOU SEE above:
    echo   • "Valid Cron Expression"
    echo   • Next 5 times showing 9:00 and 13:00 (1:00 PM)
    echo.
    echo THEN: Cron validation is successful!
    echo.
    echo NEXT STEP:
    echo   Double-click: 1_SIMPLE_TEST.bat (for immediate job test)
    echo.
) else (
    echo.
    echo ════════════════════════════════════════════════════════════════
    echo.
    echo ❌ TEST FAILED
    echo.
    echo SOLUTIONS TO TRY:
    echo.
    echo 1. Recompile using Eclipse:
    echo    • Open Eclipse IDE
    echo    • Right-click project → Build Project
    echo    • Run this script again
    echo.
    echo 2. Run diagnostic:
    echo    • Double-click: DIAGNOSE.bat
    echo.
    echo 3. Check if Eclipse compiled successfully:
    echo    • In Eclipse, check Console tab for error messages
    echo    • Fix any compilation errors
    echo    • Rebuild project
    echo.
)

echo.
pause
exit /b %errorlevel%
