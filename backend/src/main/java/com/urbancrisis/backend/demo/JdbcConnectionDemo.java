package com.urbancrisis.backend.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * DEMONSTRATION: Manual JDBC Connection Code
 * (This is NOT used in the application - Spring Boot handles connections automatically)
 * This is just to show your sir how JDBC connection code looks like
 */
@Component
public class JdbcConnectionDemo {

    @Value("${spring.datasource.url}")
    private String jdbcUrl;
    
    @Value("${spring.datasource.username}")
    private String username;
    
    @Value("${spring.datasource.password}")
    private String password;

    /**
     * Manual JDBC Connection Example (15 lines of code)
     * NOTE: This is NOT used - Spring Boot does this automatically
     */
    public void manualJdbcExample() {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            // 1. Load JDBC Driver (automatic in modern Java)
            Class.forName("org.postgresql.Driver");
            
            // 2. Create Connection
            connection = DriverManager.getConnection(jdbcUrl, username, password);
            
            // 3. Create Statement
            statement = connection.createStatement();
            
            // 4. Execute Query
            resultSet = statement.executeQuery("SELECT * FROM incidents");
            
            // 5. Process Results
            while (resultSet.next()) {
                System.out.println("Incident ID: " + resultSet.getLong("id"));
                System.out.println("Description: " + resultSet.getString("description"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 6. Close Resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * What Spring Boot does automatically (1 line equivalent)
     */
    public void springBootWay() {
        // Spring Boot + JPA does all the above with just:
        // incidentRepository.findAll();
    }
}