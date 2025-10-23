@echo off
echo Testing PostgreSQL connection...
echo.

set /p DB_USER="PostgreSQL username (default: postgres): "
if "%DB_USER%"=="" set DB_USER=postgres

set /p DB_PASSWORD="PostgreSQL password: "

echo.
echo Testing connection to PostgreSQL...
psql -U %DB_USER% -h localhost -c "SELECT version();"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ PostgreSQL connection successful!
    echo.
    echo Creating database and tables...
    psql -U %DB_USER% -h localhost -f create-database.sql
    echo.
    echo ✅ Database setup complete!
) else (
    echo.
    echo ❌ PostgreSQL connection failed!
    echo Please check:
    echo 1. PostgreSQL is running
    echo 2. Username and password are correct
    echo 3. PostgreSQL is accessible on localhost:5432
)

pause