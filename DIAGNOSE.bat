@echo off
REM DIAGNOSTIC SCRIPT - Identify and fix batch file issues
REM This script checks everything and helps you fix problems

title NAUKARI SCHEDULER - DIAGNOSTICS
color 0E
cls

setlocal enabledelayedexpansion

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║         NAUKARI SCHEDULER - DIAGNOSTIC TOOL                   ║
echo ║                                                                ║
echo ║  This will check your system and identify the problem          ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo.

:CHECK_JAVA
echo Step 1: Checking Java installation...
echo.
java -version 2>&1
if %errorlevel% equ 0 (
    echo ✓ Java is installed and in PATH
    echo.
) else (
    echo ❌ PROBLEM: Java is NOT in your PATH
    echo.
    echo SOLUTION:
    echo   1. Java needs to be installed and accessible from command line
    echo   2. Add Java to your PATH environment variable
    echo   3. Restart your command prompt after adding Java to PATH
    echo.
    pause
    goto END
)

:CHECK_MAVEN
echo Step 2: Checking Maven installation...
echo.
mvn --version 2>&1
if %errorlevel% equ 0 (
    echo ✓ Maven is installed and in PATH
    echo.
) else (
    echo ⚠ WARNING: Maven is NOT in your PATH
    echo.
    echo NOTE: Maven is optional if you compile using Eclipse
    echo       But the tests need it to run jobs immediately
    echo.
    echo SOLUTION:
    echo   Option 1 - Install Maven:
    echo     • Download: https://maven.apache.org/download.cgi
    echo     • Extract to folder (e.g., C:\maven)
    echo     • Add to PATH: C:\maven\bin
    echo     • Restart command prompt
    echo.
    echo   Option 2 - Use Eclipse to build:
    echo     • Right-click project → Build Project
    echo     • Then run the batch files
    echo.
)

:CHECK_CLASSES
echo Step 3: Checking compiled classes...
echo.
if exist "target\classes\SeleniumPractice\CronExpressionValidator.class" (
    echo ✓ CronExpressionValidator.class found
) else (
    echo ❌ PROBLEM: Compiled classes not found
    echo.
    echo SOLUTION: Need to compile the project
    echo   Option 1: In Eclipse
    echo     • Right-click project → Build Project
    echo     • Wait for build to complete
    echo.
    echo   Option 2: Using Maven (if installed)
    echo     • Run: mvn clean compile
    echo.
    pause
    goto END
)

if exist "target\classes\SeleniumPractice\NaukariSchedulerTest.class" (
    echo ✓ NaukariSchedulerTest.class found
) else (
    echo ❌ PROBLEM: NaukariSchedulerTest.class not found
    echo SOLUTION: Compile using Eclipse or Maven
    pause
    goto END
)

echo.

:CHECK_CLASSPATH
echo Step 4: Checking target directories...
echo.
cd /d "%~dp0"

if exist "target\classes" (
    echo ✓ target\classes exists
) else (
    echo ❌ PROBLEM: target\classes not found
    echo SOLUTION: Compile the project first
    pause
    goto END
)

if exist "target\Selenium_Java-0.0.1-SNAPSHOT.jar" (
    echo ✓ Selenium_Java-0.0.1-SNAPSHOT.jar found
) else (
    echo ℹ  Info: Shaded JAR not found (but not critical)
)

echo.

:TEST_JAVA_RUN
echo Step 5: Testing if Java can run the validator...
echo.
echo Running: java -cp target\classes SeleniumPractice.CronExpressionValidator
echo.
java -cp target\classes SeleniumPractice.CronExpressionValidator
if %errorlevel% equ 0 (
    echo.
    echo ✓ SUCCESS! Java can run the classes!
    echo.
) else (
    echo.
    echo ❌ PROBLEM: Java failed to run the validator
    echo.
    echo POSSIBLE SOLUTIONS:
    echo   1. Make sure you compiled the project:
    echo      • Eclipse: Right-click project → Build Project
    echo      • Maven: mvn clean compile
    echo.
    echo   2. Make sure Java is in your PATH:
    echo      • Open new command prompt
    echo      • Type: java -version
    echo.
    echo   3. Check if there are missing dependencies in pom.xml
    echo.
    pause
    goto END
)

:SUCCESS
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║              ✓ ALL DIAGNOSTICS PASSED!                        ║
echo ║                                                                ║
echo ║  Your system is configured correctly!                         ║
echo ║  You can now run the batch files:                             ║
echo ║                                                                ║
echo ║    • 0_MASTER_TEST.bat (recommended)                          ║
echo ║    • 1_validate_cron.bat                                      ║
echo ║    • 2_test_job_immediate.bat                                 ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause
exit /b 0

:END
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║  If you're still having issues:                               ║
echo ║                                                                ║
echo ║  1. Try compiling using Eclipse:                              ║
echo ║     Right-click project → Build Project                       ║
echo ║                                                                ║
echo ║  2. Open a NEW command prompt (so PATH changes take effect)    ║
echo ║                                                                ║
echo ║  3. Run DIAGNOSE.bat again                                    ║
echo ║                                                                ║
echo ║  If still failing, check:                                     ║
echo ║     • BATCH_FILES_GUIDE.txt                                   ║
echo ║     • HowTO files in project folder                           ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause
exit /b 1
