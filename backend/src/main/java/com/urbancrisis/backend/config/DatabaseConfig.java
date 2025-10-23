package com.urbancrisis.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

/**
 * Manual Database Connection Configuration
 * This overrides Spring Boot's automatic database configuration
 */
@Configuration
public class DatabaseConfig {

    @Value("${spring.datasource.url}")
    private String jdbcUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    /**
     * Manual DataSource Configuration
     * This replaces Spring Boot's automatic DataSource creation
     */
    @Bean
    @Primary
    public DataSource dataSource() {
        HikariConfig config = new HikariConfig();
        
        // Database Connection Settings
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName(driverClassName);
        
        // Connection Pool Settings
        config.setMaximumPoolSize(20);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        
        // Connection Pool Name
        config.setPoolName("UrbanCrisisDB-Pool");
        
        System.out.println("🔗 Manual Database Connection Created:");
        System.out.println("📍 URL: " + jdbcUrl);
        System.out.println("👤 User: " + username);
        System.out.println("🏊 Pool Size: " + config.getMaximumPoolSize());
        
        return new HikariDataSource(config);
    }
}