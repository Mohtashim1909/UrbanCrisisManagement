@echo off
echo Testing Manual Database Connection...
echo.

echo Setting PostgreSQL environment variables...
set JDBC_URL=jdbc:postgresql://localhost:5432/ucmdb
set JDBC_USERNAME=postgres
set JDBC_PASSWORD=your_password_here
set JDBC_DRIVER=org.postgresql.Driver

echo.
echo Environment variables set:
echo JDBC_URL=%JDBC_URL%
echo JDBC_USERNAME=%JDBC_USERNAME%
echo JDBC_DRIVER=%JDBC_DRIVER%
echo.

echo Starting backend with manual database configuration...
cd backend
mvn spring-boot:run

pause