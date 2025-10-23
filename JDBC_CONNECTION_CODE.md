# JDBC PostgreSQL Connection Code

## 📍 **Location of Connection Files:**

### 1. **Configuration File**: `backend/src/main/resources/application.properties`
```properties
# JDBC Connection Configuration (4 lines of code)
spring.datasource.url=${JDBC_URL:jdbc:h2:mem:ucmdb;DB_CLOSE_DELAY=-1}
spring.datasource.username=${JDBC_USERNAME:sa}
spring.datasource.password=${JDBC_PASSWORD:}
spring.datasource.driver-class-name=${JDBC_DRIVER:org.h2.Driver}
```

### 2. **Dependency**: `backend/pom.xml`
```xml
<!-- PostgreSQL JDBC Driver (5 lines of code) -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.6.0</version>
</dependency>
```

## 🔧 **Total JDBC Connection Code: 9 lines**

### **For PostgreSQL Connection:**
```properties
# Set these environment variables (4 lines)
JDBC_URL=jdbc:postgresql://localhost:5432/ucmdb
JDBC_USERNAME=postgres
JDBC_PASSWORD=your_password
JDBC_DRIVER=org.postgresql.Driver
```

## 📂 **Repository Interface** (Auto-JDBC): `backend/src/main/java/com/urbancrisis/backend/repo/IncidentRepository.java`
```java
// Spring Data JPA - No manual JDBC code needed (3 lines)
@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
}
```

## 🎯 **How It Works:**
1. **Spring Boot Auto-Configuration** handles all JDBC connection pooling
2. **HikariCP** (default connection pool) manages connections automatically  
3. **Spring Data JPA** converts method calls to SQL queries
4. **No manual JDBC code** required - Spring handles everything

## 🔍 **Behind the Scenes (Spring Boot Magic):**
- Connection pooling: **Automatic**
- Transaction management: **Automatic** 
- SQL generation: **Automatic**
- Connection lifecycle: **Automatic**

## 📊 **Actual Usage in Controller:**
```java
// This single line executes JDBC operations automatically
return repo.findAll(); // Spring converts this to: SELECT * FROM incidents
```

**Total manual JDBC code needed: 0 lines** ✨
**Configuration needed: 9 lines** 📝