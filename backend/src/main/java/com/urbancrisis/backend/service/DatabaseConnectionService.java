package com.urbancrisis.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Manual JDBC Database Connection Service
 * This shows how to handle database connections manually (without Spring Boot magic)
 */
@Service
public class DatabaseConnectionService {

    @Value("${spring.datasource.url}")
    private String jdbcUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    /**
     * Manual JDBC Connection Method
     */
    public Connection createConnection() throws Exception {
        System.out.println("🔗 Creating manual JDBC connection...");
        System.out.println("📍 Connecting to: " + jdbcUrl);
        
        // Load PostgreSQL Driver
        Class.forName("org.postgresql.Driver");
        
        // Create Connection
        Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
        
        System.out.println("✅ Manual JDBC connection established!");
        return connection;
    }

    /**
     * Test Database Connection
     */
    public boolean testConnection() {
        try (Connection connection = createConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT 1");
            
            if (resultSet.next()) {
                System.out.println("✅ Database connection test successful!");
                return true;
            }
        } catch (Exception e) {
            System.err.println("❌ Database connection test failed: " + e.getMessage());
        }
        return false;
    }

    /**
     * Manual Query Execution Example
     */
    public List<String> getIncidentDescriptions() {
        List<String> descriptions = new ArrayList<>();
        
        try (Connection connection = createConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT description FROM incidents");
            
            while (resultSet.next()) {
                descriptions.add(resultSet.getString("description"));
            }
            
            System.out.println("📊 Retrieved " + descriptions.size() + " incidents manually");
            
        } catch (Exception e) {
            System.err.println("❌ Manual query failed: " + e.getMessage());
        }
        
        return descriptions;
    }

    /**
     * Get Connection Details
     */
    public String getConnectionInfo() {
        return String.format(
            "🔗 Manual Database Connection Info:\n" +
            "📍 URL: %s\n" +
            "👤 Username: %s\n" +
            "🔒 Password: %s\n" +
            "🚀 Driver: org.postgresql.Driver",
            jdbcUrl, username, password.replaceAll(".", "*"));
    }
}