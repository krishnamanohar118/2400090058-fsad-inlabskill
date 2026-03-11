@echo off
REM Compilation Script for Product Management System
REM This script compiles all Java files

echo Compiling Product Management System...
echo.

cd /d "%~dp0"

REM Create bin directory if not exists
if not exist "bin" (
    mkdir bin
    echo Created bin directory
)

REM Check if JDBC driver exists
if not exist "lib\mysql-connector-java*.jar" (
    echo.
    echo ERROR: MySQL JDBC Driver not found in lib\ directory!
    echo Please download mysql-connector-java-8.0.X.jar from:
    echo https://dev.mysql.com/downloads/connector/j/
    echo.
    pause
    exit /b 1
)

REM Find the JDBC driver jar file
for %%f in (lib\mysql-connector-java*.jar) do set JDBC_JAR=%%f

echo Using JDBC Driver: %JDBC_JAR%
echo.

REM Compile all Java files
javac -d bin -cp "%JDBC_JAR%" src\com\klef\fsad\exam\*.java

REM Check compilation result
if %errorlevel% equ 0 (
    echo.
    echo ============================================
    echo Compilation SUCCESSFUL!
    echo ============================================
    echo.
    echo Next step: Run 'run.bat' to execute the program
) else (
    echo.
    echo ============================================
    echo Compilation FAILED!
    echo ============================================
    echo.
    echo Please check the errors above
)

pause
