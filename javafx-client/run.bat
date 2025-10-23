@echo off
echo Starting Urban Crisis Management JavaFX Client...
echo.

REM Compile and run JavaFX application
mvn clean compile
if %ERRORLEVEL% neq 0 (
    echo Failed to compile JavaFX application
    pause
    exit /b 1
)

echo.
echo Launching JavaFX application...
mvn javafx:run

pause