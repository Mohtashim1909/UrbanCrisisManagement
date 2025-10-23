package com.urbancrisis.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.entity.StringEntity;

import java.util.Arrays;
import java.util.List;

public class ApiClient {
    private static final String BASE_URL = "http://localhost:8080/api";
    private final CloseableHttpClient httpClient;
    private final ObjectMapper objectMapper;

    public ApiClient() {
        this.httpClient = HttpClients.createDefault();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public List<Incident> getIncidents() throws Exception {
        HttpGet request = new HttpGet(BASE_URL + "/incidents");
        
        return httpClient.execute(request, response -> {
            String json = new String(response.getEntity().getContent().readAllBytes());
            return Arrays.asList(objectMapper.readValue(json, Incident[].class));
        });
    }

    public Incident createIncident(Incident incident) throws Exception {
        HttpPost request = new HttpPost(BASE_URL + "/incidents");
        String json = objectMapper.writeValueAsString(incident);
        request.setEntity(new StringEntity(json, ContentType.APPLICATION_JSON));
        
        return httpClient.execute(request, response -> {
            String responseJson = new String(response.getEntity().getContent().readAllBytes());
            return objectMapper.readValue(responseJson, Incident.class);
        });
    }

    public void close() throws Exception {
        httpClient.close();
    }
}