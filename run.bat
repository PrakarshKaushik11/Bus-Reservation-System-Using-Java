@echo off
setlocal

cd /d "%~dp0"

echo Starting Bus Reservation System...
call mvn javafx:run
if errorlevel 1 (
    echo.
    echo Failed to start. Make sure Java 17+ and Maven are installed,
    echo then configure src\main\resources\db.properties as described in README.md.
    pause
    exit /b 1
)

pause
