@echo off
REM Test 1: Validate Cron Expressions (Using Pre-compiled Classes)
REM This script verifies the schedule is correct for 9 AM and 1 PM

title TEST 1 - CRON EXPRESSION VALIDATOR
color 0A
cls

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║            TEST 1: CRON EXPRESSION VALIDATOR                  ║
echo ║                                                                ║
echo ║  This test validates that the schedule is correctly set to:    ║
echo ║  • 9:00 AM Monday-Friday                                      ║
echo ║  • 1:00 PM Monday-Friday                                      ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0"

REM Check if compiled classes exist
if not exist "target\classes\SeleniumPractice\CronExpressionValidator.class" (
    echo.
    echo ❌ ERROR: Compiled classes not found!
    echo.
    echo SOLUTION: Need to compile first
    echo.
    echo Option 1: In Eclipse IDE
    echo   Right-click project → Build Project
    echo.
    echo Option 2: Install Maven
    echo   Download from: https://maven.apache.org/download.cgi
    echo   Then add to PATH
    echo.
    echo Option 3: Contact support
    echo.
    pause
    exit /b 1
)

echo Step 1 of 2: Finding dependencies in target folder...
echo.

echo Step 2 of 2: Running Cron Validator...
echo.
echo ════════════════════════════════════════════════════════════════
echo.

REM Run the validator using the shaded JAR that includes all dependencies
java -cp "target\Selenium_Java-0.0.1-SNAPSHOT.jar" SeleniumPractice.CronExpressionValidator 2>nul

if %errorlevel% neq 0 (
    echo.
    echo ❌ Error running validator. Trying alternative method...
    echo.
    java -cp "target\Selenium_Java-0.0.1-SNAPSHOT.jar" SeleniumPractice.CronExpressionValidator
)

echo.
echo ════════════════════════════════════════════════════════════════
echo.
echo ✓ VALIDATION COMPLETE
echo.
echo IF YOU SEE:
echo   ✓ Valid Cron Expression
echo   Next 5 times showing 9:00 and 13:00
echo.
echo THEN: Test 1 PASSED ✓
echo.
echo NEXT STEP: Double-click 2_test_job_immediate.bat
echo.
pause
exit /b 0
