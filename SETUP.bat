@echo off
REM SETUP SCRIPT - Fix Missing Maven Dependencies
REM This script helps you compile the project with all dependencies

title NAUKARI SCHEDULER - SETUP & COMPILE
color 0B
cls

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║         NAUKARI SCHEDULER - SETUP & COMPILE                   ║
echo ║                                                                ║
echo ║  Problem: Maven is not installed or not in PATH               ║
echo ║  Solution: This script will help you fix it                   ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo.
echo Choose an option:
echo.
echo   1 = Check Maven status (recommended first)
echo   2 = Compile using Eclipse's built-in Maven (if using Eclipse)
echo   3 = Download and install Maven (advanced)
echo   4 = View installation instructions
echo.

set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" goto CHECK_MAVEN
if "%choice%"=="2" goto USE_ECLIPSE
if "%choice%"=="3" goto INSTALL_MAVEN
if "%choice%"=="4" goto INSTRUCTIONS
goto SETUP

:CHECK_MAVEN
cls
echo.
echo Checking for Maven installation...
echo.
mvn --version
if %errorlevel% equ 0 (
    echo.
    echo ✓ Maven is installed!
    echo.
    echo Run this command to compile:
    echo   mvn clean compile
    echo.
) else (
    echo.
    echo ❌ Maven is NOT installed
    echo.
    echo Option 1: Use Eclipse IDE
    echo   • Open Eclipse
    echo   • Right-click project → Build Project
    echo.
    echo Option 2: Install Maven
    echo   • Download: https://maven.apache.org/download.cgi
    echo   • Add to PATH
    echo   • Then run: mvn clean compile
    echo.
)
echo.
pause
goto SETUP

:USE_ECLIPSE
cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║       TO COMPILE USING ECLIPSE:                               ║
echo ║                                                                ║
echo ║  1. Open Eclipse IDE                                          ║
echo ║                                                                ║
echo ║  2. Right-click on project:                                   ║
echo ║     Selenium_Java_OrangeHRM.Project → Build Project           ║
echo ║                                                                ║
echo ║  3. Wait for build to complete                                ║
echo ║     (you'll see messages in Console window)                   ║
echo ║                                                                ║
echo ║  4. After build completes, come back here and run the         ║
echo ║     batch files - they should work now!                       ║
echo ║                                                                ║
echo ║  NOTE: Make sure Eclipse has Maven plugin (M2E)               ║
echo ║       Most installations include it by default                ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
echo.
echo After Eclipse completes the build, try running:
echo   1_validate_cron.bat
echo.
pause
goto SETUP

:INSTALL_MAVEN
cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║       TO INSTALL MAVEN:                                       ║
echo ║                                                                ║
echo ║  1. Download Maven from:                                      ║
echo ║     https://maven.apache.org/download.cgi                     ║
echo ║                                                                ║
echo ║  2. Extract to a folder (e.g., C:\maven)                      ║
echo ║                                                                ║
echo ║  3. Add to Windows PATH:                                      ║
echo ║     • Right-click This PC → Properties                        ║
echo ║     • Advanced system settings → Environment Variables        ║
echo ║     • Edit PATH → Add: C:\maven\bin                           ║
echo ║     • Click OK, OK, OK                                        ║
echo ║                                                                ║
echo ║  4. Restart command prompt                                    ║
echo ║                                                                ║
echo ║  5. Run this command:                                         ║
echo ║     mvn clean compile                                         ║
echo ║                                                                ║
echo ║  6. Then run the batch files!                                 ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause
goto SETUP

:INSTRUCTIONS
cls
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║       QUICK INSTRUCTIONS:                                     ║
echo ║                                                                ║
echo ║  The scheduler batch files need Maven to work.                ║
echo ║                                                                ║
echo ║  Maven compiles Java code and downloads dependencies.         ║
echo ║                                                                ║
echo ║  EASIEST METHOD:                                              ║
echo ║  ───────────────                                              ║
echo ║  1. Open Eclipse IDE                                          ║
echo ║  2. Right-click project → Build Project                       ║
echo ║  3. Wait for build to complete                                ║
echo ║  4. Run the batch files - they should work!                   ║
echo ║                                                                ║
echo ║  ALTERNATIVE METHOD:                                          ║
echo ║  ────────────────────                                         ║
echo ║  1. Install Maven (see option 3)                              ║
echo ║  2. Run: mvn clean compile                                    ║
echo ║  3. Run the batch files - they should work!                   ║
echo ║                                                                ║
echo ║  MANUAL METHOD:                                               ║
echo ║  ───────────────                                              ║
echo ║  In Eclipse IDE → Right-click project → Maven → Update Project
echo ║  This downloads all dependencies automatically                ║
echo ║                                                                ║
echo ║  Then run the batch files!                                    ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause
goto SETUP

:SETUP
cls
echo.
echo What would you like to do now?
echo.
echo   1 = Check Maven again
echo   2 = Try to compile with Maven (if installed)
echo   3 = Exit and use Eclipse to build
echo.
set /p choice2="Enter choice (1-3): "

if "%choice2%"=="1" goto CHECK_MAVEN
if "%choice2%"=="2" goto TRY_COMPILE
if "%choice2%"=="3" goto END
goto SETUP

:TRY_COMPILE
cls
echo.
echo Attempting to compile with Maven...
echo.
cd /d "%~dp0"
mvn clean compile
if %errorlevel% equ 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo Now you can run the batch files:
    echo   • 1_validate_cron.bat
    echo   • 2_test_job_immediate.bat
    echo   • etc.
    echo.
) else (
    echo.
    echo ❌ Maven not found or compilation failed
    echo.
    echo Please use Eclipse to build the project:
    echo   Right-click project → Build Project
    echo.
)
echo.
pause
goto SETUP

:END
echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                                                                ║
echo ║  Next Steps:                                                  ║
echo ║  ──────────                                                   ║
echo ║                                                                ║
echo ║  1. Open Eclipse IDE                                          ║
echo ║                                                                ║
echo ║  2. Right-click on project:                                   ║
echo ║     Selenium_Java_OrangeHRM.Project → Build Project           ║
echo ║                                                                ║
echo ║  3. Wait for build to complete                                ║
echo ║                                                                ║
echo ║  4. Come back and run:                                        ║
echo ║     1_validate_cron.bat                                       ║
echo ║                                                                ║
echo ║  5. If it works, run the rest of the tests!                   ║
echo ║                                                                ║
echo ║  Questions? See: BATCH_FILES_GUIDE.txt                        ║
echo ║                                                                ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause
exit /b 0
