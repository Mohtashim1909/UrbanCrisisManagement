package com.urbancrisis.backend.controller;

import com.urbancrisis.backend.model.Incident;
import com.urbancrisis.backend.repo.IncidentRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentRepo repo;
    private final RestTemplate restTemplate;
    private final String aiServiceUrl;

    // constructor injection for beans
    public IncidentController(IncidentRepo repo, RestTemplate restTemplate, @Value("${ai.service.url}") String aiServiceUrl) {
        this.repo = repo;
        this.restTemplate = restTemplate;
        this.aiServiceUrl = aiServiceUrl;
    }

    @GetMapping
    public List<Incident> list() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Incident> create(@RequestBody Incident incident) {
        // set reporter from authenticated principal if available
        String reporter = null;
        if (org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication() != null) {
            reporter = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        }
        if (reporter != null) incident.setReporter(reporter);
        Incident saved = repo.save(incident);
        // call AI verification microservice (best-effort)
        try {
            var req = new java.util.HashMap<String,Object>();
            req.put("reporter", saved.getReporter());
            req.put("latitude", saved.getLatitude());
            req.put("longitude", saved.getLongitude());
            req.put("description", saved.getDescription());
            var resp = restTemplate.postForObject(aiServiceUrl, req, java.util.Map.class);
            if (resp != null && resp.containsKey("confidence")) {
                double confidence = Double.parseDouble(resp.get("confidence").toString());
                boolean verified = Boolean.parseBoolean(resp.getOrDefault("verified", false).toString());
                saved.setConfidence(confidence);
                saved.setVerified(verified);
                repo.save(saved);
            }
        } catch (Exception e) {
            // log and continue (AI service may be down)
            System.err.println("AI verification failed: " + e.getMessage());
        }

        // TODO: notify volunteers (WebSocket/email/SMS)
        return ResponseEntity.created(URI.create("/api/incidents/" + saved.getId())).body(saved);
    }

    // volunteer matching stub - returns nearest volunteers (placeholder)
    @GetMapping("/match")
    public ResponseEntity<String> matchVolunteer(@RequestParam double lat, @RequestParam double lng) {
        // Stub algorithm
        return ResponseEntity.ok("[]");
    }
}
