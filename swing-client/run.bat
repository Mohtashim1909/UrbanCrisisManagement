@echo off
echo Starting Urban Crisis Management Swing Client...
echo Make sure your Spring Boot backend is running on localhost:8080
echo.
cd /d "%~dp0"
mvn exec:java -Dexec.mainClass="com.urbancrisis.client.CrisisManagementApp"
pause