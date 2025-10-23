# How JDBC Environment Variables Work in Spring Boot

## ❌ **WRONG ASSUMPTION:**
"I need to use JDBC_URL, password etc. in repository files"

## ✅ **CORRECT ANSWER:**
**You DON'T use them directly in repository files!**

---

## 🔄 **How It Actually Works:**

### **Step 1: Environment Variables** (You set these)
```bash
set JDBC_URL=jdbc:postgresql://localhost:5432/ucmdb
set JDBC_USERNAME=postgres
set JDBC_PASSWORD=your_password
set JDBC_DRIVER=org.postgresql.Driver
```

### **Step 2: Spring Boot Reads Them** (`application.properties`)
```properties
# Spring Boot automatically substitutes environment variables
spring.datasource.url=${JDBC_URL:default_value}
spring.datasource.username=${JDBC_USERNAME:default_value}
spring.datasource.password=${JDBC_PASSWORD:default_value}
spring.datasource.driver-class-name=${JDBC_DRIVER:default_value}
```

### **Step 3: Repository Files** (NO JDBC code needed!)
```java
// IncidentRepository.java - NO JDBC_URL here!
public interface IncidentRepository extends JpaRepository<Incident, Long> {
    // Spring Boot automatically connects to PostgreSQL
    // using the environment variables you set
}

// UserRepository.java - NO password here!
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    // Spring Boot handles all database connections automatically
}
```

---

## 🎯 **Key Point:**
**Repository files are CLEAN - no connection details!**

### **What Repository Files Contain:**
- ✅ Business logic methods
- ✅ Query definitions  
- ❌ NO JDBC URLs
- ❌ NO passwords
- ❌ NO connection code

### **What Spring Boot Does Automatically:**
1. **Reads** environment variables
2. **Creates** connection pool
3. **Manages** database connections
4. **Injects** connections into repositories
5. **Handles** transactions

---

## 📂 **File Locations:**

### **Environment Variables Used In:**
- `application.properties` ← **ONLY HERE**

### **Environment Variables NOT Used In:**
- `IncidentRepository.java` ← **CLEAN**
- `UserRepository.java` ← **CLEAN**  
- `IncidentController.java` ← **CLEAN**
- Any other Java files ← **CLEAN**

---

## 🔍 **Proof - Repository Files:**

**IncidentRepository.java** (7 lines, NO JDBC):
```java
package com.urbancrisis.backend.repo;

import com.urbancrisis.backend.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
}
```

**UserRepository.java** (8 lines, NO JDBC):
```java
package com.urbancrisis.backend.repo;

import com.urbancrisis.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
```

## 🎉 **Result:**
**Repository files are 100% clean of JDBC connection details!**
**Spring Boot magic handles everything behind the scenes!**