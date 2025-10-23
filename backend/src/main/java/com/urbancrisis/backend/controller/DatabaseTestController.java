package com.urbancrisis.backend.controller;

import com.urbancrisis.backend.service.DatabaseConnectionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller to test manual database connections
 */
@RestController
@RequestMapping("/api/database")
public class DatabaseTestController {

    private final DatabaseConnectionService dbService;

    public DatabaseTestController(DatabaseConnectionService dbService) {
        this.dbService = dbService;
    }

    @GetMapping("/test")
    public String testConnection() {
        boolean success = dbService.testConnection();
        return success ? "✅ Manual JDBC connection successful!" : "❌ Manual JDBC connection failed!";
    }

    @GetMapping("/info")
    public String getConnectionInfo() {
        return dbService.getConnectionInfo();
    }

    @GetMapping("/incidents-manual")
    public List<String> getIncidentsManually() {
        return dbService.getIncidentDescriptions();
    }
}