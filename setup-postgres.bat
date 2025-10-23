@echo off
echo Setting up PostgreSQL connection for Urban Crisis Management
echo.
echo Please provide your PostgreSQL details:
echo.

set /p DB_NAME="Database name (default: ucmdb): "
if "%DB_NAME%"=="" set DB_NAME=ucmdb

set /p DB_USER="PostgreSQL username (default: postgres): "
if "%DB_USER%"=="" set DB_USER=postgres

set /p DB_PASSWORD="PostgreSQL password: "
if "%DB_PASSWORD%"=="" (
    echo Password cannot be empty!
    pause
    exit /b 1
)

set /p DB_PORT="PostgreSQL port (default: 5432): "
if "%DB_PORT%"=="" set DB_PORT=5432

echo.
echo Setting environment variables...
set JDBC_URL=jdbc:postgresql://localhost:%DB_PORT%/%DB_NAME%
set JDBC_USERNAME=%DB_USER%
set JDBC_PASSWORD=%DB_PASSWORD%
set JDBC_DRIVER=org.postgresql.Driver

echo.
echo Environment variables set:
echo JDBC_URL=%JDBC_URL%
echo JDBC_USERNAME=%JDBC_USERNAME%
echo JDBC_DRIVER=%JDBC_DRIVER%
echo.

echo Starting Spring Boot backend with PostgreSQL...
cd backend
mvn spring-boot:run