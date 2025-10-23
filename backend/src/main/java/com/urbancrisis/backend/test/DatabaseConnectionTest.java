package com.urbancrisis.backend.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Simple Database Connection Test
 * Run this to test PostgreSQL connection without starting full Spring Boot app
 */
public class DatabaseConnectionTest {
    
    public static void main(String[] args) {
        // PostgreSQL connection details - connect to PostgreSQL 17 on port 5433
        String jdbcUrl = "jdbc:postgresql://localhost:5433/ucmdb";
        String username = "postgres";
        String password = "samop12#@"; // Replace with your actual password
        
        System.out.println("🔗 Testing Manual PostgreSQL Connection...");
        System.out.println("📍 URL: " + jdbcUrl);
        System.out.println("👤 User: " + username);
        System.out.println();
        
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            // 1. Load PostgreSQL Driver
            Class.forName("org.postgresql.Driver");
            System.out.println("✅ PostgreSQL Driver loaded successfully");
            
            // 2. Create Connection
            connection = DriverManager.getConnection(jdbcUrl, username, password);
            System.out.println("✅ Database connection established successfully");
            
            // 3. Test Connection
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT version()");
            
            if (resultSet.next()) {
                System.out.println("✅ Database query executed successfully");
                System.out.println("📊 PostgreSQL Version: " + resultSet.getString(1));
            }
            
            // 4. List all databases
            resultSet = statement.executeQuery("SELECT datname FROM pg_database WHERE datistemplate = false");
            System.out.println("📋 Available databases:");
            while (resultSet.next()) {
                String dbName = resultSet.getString(1);
                System.out.println("  - " + dbName);
            }
            
            // 5. Check if incident table exists in ucmdb database
            try {
                resultSet = statement.executeQuery("SELECT COUNT(*) FROM incident");
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    System.out.println("✅ incident table found with " + count + " records");
                }
            } catch (Exception e) {
                System.out.println("❌ incident table not found: " + e.getMessage());
            }
            
            System.out.println();
            System.out.println("🎉 Manual Database Connection Test SUCCESSFUL!");
            
        } catch (Exception e) {
            System.err.println("❌ Database Connection Test FAILED:");
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 5. Close Resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
                System.out.println("🔒 Database connection closed");
            } catch (Exception e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}