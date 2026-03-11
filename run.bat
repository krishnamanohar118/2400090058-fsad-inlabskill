@echo off
REM Execution Script for Product Management System

cd /d "%~dp0"

echo.
echo ============================================
echo Product Management System - RUNNING
echo ============================================
echo.

REM Find the JDBC driver jar file
for %%f in (lib\mysql-connector-java*.jar) do set JDBC_JAR=%%f

if not defined JDBC_JAR (
    echo ERROR: MySQL JDBC Driver not found in lib\ directory!
    pause
    exit /b 1
)

REM Check if compiled classes exist
if not exist "bin\com\klef\fsad\exam\ClientDemo.class" (
    echo ERROR: Compiled class files not found!
    echo Please run 'compile.bat' first
    pause
    exit /b 1
)

echo Starting application...
echo.

REM Run the application
cd bin
java -cp ".;%JDBC_JAR%" com.klef.fsad.exam.ClientDemo

echo.
echo ============================================
echo Program finished
echo ============================================

pause
