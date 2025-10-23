# PostgreSQL Setup for Urban Crisis Management

## Quick Setup Steps:

### 1. **Set Environment Variables** (Windows Command Prompt):
```cmd
set JDBC_URL=jdbc:postgresql://localhost:5432/ucmdb
set JDBC_USERNAME=postgres
set JDBC_PASSWORD=your_password_here
set JDBC_DRIVER=org.postgresql.Driver
```

### 2. **Create Database** (using psql):
```sql
CREATE DATABASE ucmdb;
```

### 3. **Run the Setup Script**:
```cmd
psql -U postgres -h localhost -f create-database.sql
```

### 4. **Start Backend with PostgreSQL**:
```cmd
cd backend
mvn spring-boot:run
```

## Alternative: Use the Automated Scripts

### Option 1: Automated Setup
```cmd
setup-postgres.bat
```

### Option 2: Test Connection First
```cmd
test-postgres.bat
```

## Verify Connection

After starting the backend, check the logs for:
```
HikariPool-1 - Added connection conn0: url=jdbc:postgresql://localhost:5432/ucmdb
```

## Test the API
```cmd
curl http://localhost:8080/api/incidents
```

You should see the sample incidents from PostgreSQL instead of empty H2 data.

## Troubleshooting

1. **Connection refused**: Check if PostgreSQL is running
2. **Authentication failed**: Verify username/password
3. **Database not found**: Run the create-database.sql script
4. **Port issues**: Ensure PostgreSQL is on port 5432