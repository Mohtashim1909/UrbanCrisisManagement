@echo off
echo Testing PostgreSQL Connection...
echo.

echo 1. Testing if PostgreSQL is running...
netstat -an | findstr :5432
if %ERRORLEVEL% EQU 0 (
    echo ✅ PostgreSQL is running on port 5432
) else (
    echo ❌ PostgreSQL is not running on port 5432
    echo Please start PostgreSQL service
    pause
    exit /b 1
)

echo.
echo 2. Testing connection with psql...
echo Please enter your PostgreSQL password when prompted:
psql -U postgres -h localhost -d postgres -c "SELECT version();"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ PostgreSQL connection successful!
    echo.
    echo 3. Checking if ucmdb database exists...
    psql -U postgres -h localhost -c "SELECT datname FROM pg_database WHERE datname='ucmdb';"
    
    if %ERRORLEVEL% EQU 0 (
        echo ✅ Database connection test complete!
    ) else (
        echo ❌ ucmdb database not found. Creating it...
        psql -U postgres -h localhost -c "CREATE DATABASE ucmdb;"
    )
) else (
    echo ❌ PostgreSQL connection failed!
    echo Please check:
    echo 1. PostgreSQL service is running
    echo 2. Username 'postgres' exists
    echo 3. Password is correct
    echo 4. PostgreSQL is accepting connections on localhost:5432
)

pause