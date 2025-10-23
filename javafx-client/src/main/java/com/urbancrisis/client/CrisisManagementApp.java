package com.urbancrisis.client;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
// import netscape.javascript.JSObject; // Not used in this version

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

// Placeholder for your Incident and ApiClient classes (assuming they exist)
class Incident {
    private Long id;
    private String reporter;
    private String description;
    private double latitude;
    private double longitude;
    private boolean verified;
    private double confidence;
    private java.time.ZonedDateTime reportedAt;

    // Getters and Setters (omitted for brevity, but required)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getReporter() { return reporter; }
    public void setReporter(String reporter) { this.reporter = reporter; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }
    public java.time.ZonedDateTime getReportedAt() { return reportedAt; }
    public void setReportedAt(java.time.ZonedDateTime reportedAt) { this.reportedAt = reportedAt; }
}

class ApiClient {
    // Placeholder method to simulate fetching data
    public List<Incident> getIncidents() {
        // Return a dummy list if needed, or null/empty list if running without a server
        return List.of(); 
    }
    // Placeholder method to simulate incident creation
    public Incident createIncident(Incident incident) {
        incident.setId(new Random().nextLong());
        return incident;
    }
}


public class CrisisManagementApp extends Application {
    private final ApiClient apiClient = new ApiClient();
    private TableView<Incident> incidentTable;
    private Label statusLabel;
    private Label statsLabel;
    private WebView mapView;
    private WebEngine webEngine;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Urban Crisis Management System");
        
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        
        // Header
        HBox header = createHeader();
        
        // Control Panel
        HBox controls = createControls();
        
        // Stats Panel
        HBox stats = createStats();
        
        // Main content with table and map
        SplitPane mainContent = createMainContent();
        
        root.getChildren().addAll(header, controls, stats, mainContent);
        
        Scene scene = new Scene(root, 1200, 800);
        // Apply modern dark theme
        root.setStyle("-fx-background: linear-gradient(to bottom, #2c3e50, #34495e); -fx-font-family: 'Segoe UI', Arial;");
        
        primaryStage.setScene(scene);
        primaryStage.show();
        
        loadIncidents();
        
        // Auto-refresh every 30 seconds
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(30), e -> loadIncidents()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    // --- (createHeader(), createControls(), createStats(), createTable(), createMainContent() are unchanged) ---
    // ... (Omitted for brevity, assuming existing implementation is used)

    private HBox createHeader() {
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setStyle("-fx-background: linear-gradient(to right, #e74c3c, #c0392b); -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 2);");
        
        Label titleLabel = new Label("🚨 Urban Crisis Management System");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 1);");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        statusLabel = new Label("● System Online");
        statusLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 16));
        statusLabel.setTextFill(Color.LIGHTGREEN);
        statusLabel.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 1);");
        
        header.getChildren().addAll(titleLabel, spacer, statusLabel);
        return header;
    }

    private HBox createControls() {
        HBox controls = new HBox(25);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(20));
        controls.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");
        
        Button sosButton = new Button("🚨 EMERGENCY ALERT");
        sosButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sosButton.setStyle("-fx-background-color: linear-gradient(to bottom, #ff6b6b, #ee5a52); -fx-text-fill: white; -fx-background-radius: 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 2); -fx-cursor: hand;");
        sosButton.setPrefSize(220, 55);
        sosButton.setOnAction(e -> triggerSOS());
        
        Button refreshButton = new Button("🔄 Refresh");
        refreshButton.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        refreshButton.setStyle("-fx-background-color: linear-gradient(to bottom, #3498db, #2980b9); -fx-text-fill: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 1); -fx-cursor: hand;");
        refreshButton.setPrefSize(120, 50);
        refreshButton.setOnAction(e -> loadIncidents());
        
        Button reportButton = new Button("📝 Report Incident");
        reportButton.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        reportButton.setStyle("-fx-background-color: linear-gradient(to bottom, #2ecc71, #27ae60); -fx-text-fill: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 1); -fx-cursor: hand;");
        reportButton.setPrefSize(170, 50);
        reportButton.setOnAction(e -> showReportDialog());
        
        controls.getChildren().addAll(sosButton, refreshButton, reportButton);
        return controls;
    }

    private HBox createStats() {
        HBox stats = new HBox();
        stats.setAlignment(Pos.CENTER);
        stats.setPadding(new Insets(15));
        stats.setStyle("-fx-background-color: rgba(255,255,255,0.15); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        
        Label statsTitle = new Label("📊 Statistics Dashboard");
        statsTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        statsTitle.setTextFill(Color.WHITE);
        
        statsLabel = new Label("Loading statistics...");
        statsLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));
        statsLabel.setTextFill(Color.LIGHTGRAY);
        
        VBox statsContainer = new VBox(8);
        statsContainer.setAlignment(Pos.CENTER);
        statsContainer.getChildren().addAll(statsTitle, statsLabel);
        
        stats.getChildren().add(statsContainer);
        return stats;
    }

    private VBox createTable() {
        VBox container = new VBox(10);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");
        
        Label tableTitle = new Label("📋 Recent Incidents");
        tableTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        tableTitle.setTextFill(Color.WHITE);
        
        incidentTable = new TableView<>();
        incidentTable.setPrefHeight(350);
        incidentTable.setStyle("-fx-background-color: rgba(255,255,255,0.95); -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        
        TableColumn<Incident, Long> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(50);
        
        TableColumn<Incident, String> reporterCol = new TableColumn<>("Reporter");
        reporterCol.setCellValueFactory(new PropertyValueFactory<>("reporter"));
        reporterCol.setPrefWidth(100);
        
        TableColumn<Incident, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(250);
        
        TableColumn<Incident, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(cellData -> {
            Incident incident = cellData.getValue();
            return new SimpleStringProperty(String.format("%.4f, %.4f", 
                incident.getLatitude(), incident.getLongitude()));
        });
        locationCol.setPrefWidth(120);
        
        TableColumn<Incident, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(cellData -> {
            Incident incident = cellData.getValue();
            if (incident.getReportedAt() != null) {
                return new SimpleStringProperty(incident.getReportedAt().toString()
                    .substring(0, 19).replace("T", " "));
            }
            return new SimpleStringProperty("Unknown");
        });
        timeCol.setPrefWidth(150);
        
        TableColumn<Incident, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cellData -> {
            Incident incident = cellData.getValue();
            return new SimpleStringProperty(incident.isVerified() ? "✅ Verified" : "⏳ Pending");
        });
        statusCol.setPrefWidth(100);
        
        TableColumn<Incident, String> confidenceCol = new TableColumn<>("Confidence");
        confidenceCol.setCellValueFactory(cellData -> {
            Incident incident = cellData.getValue();
            return new SimpleStringProperty(String.format("%.0f%%", incident.getConfidence() * 100));
        });
        confidenceCol.setPrefWidth(80);
        
        incidentTable.getColumns().addAll(idCol, reporterCol, descCol, locationCol, timeCol, statusCol, confidenceCol);
        
        container.getChildren().addAll(tableTitle, incidentTable);
        VBox.setVgrow(incidentTable, Priority.ALWAYS);
        
        return container;
    }

    private SplitPane createMainContent() {
        SplitPane splitPane = new SplitPane();
        splitPane.setOrientation(Orientation.HORIZONTAL);
        splitPane.setPrefHeight(400);
        
        // Table on the left
        VBox tableContainer = createTable();
        
        // Map on the right
        VBox mapContainer = createMap();
        
        splitPane.getItems().addAll(tableContainer, mapContainer);
        splitPane.setDividerPositions(0.6);
        
        return splitPane;
    }

    private VBox createMap() {
        VBox container = new VBox(10);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");
        
        Label mapTitle = new Label("🗺️ Incident Locations");
        mapTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        mapTitle.setTextFill(Color.WHITE);
        
        mapView = new WebView();
        webEngine = mapView.getEngine();
        mapView.setPrefHeight(350);
        
        // --- START OF CRITICAL FIX: Debounced invalidateSize Calls ---
        
        // Listener for dynamic window resizing or SplitPane drag
        mapView.widthProperty().addListener((obs, oldVal, newVal) -> {
            // Only attempt to refresh if the map is loaded
            if (webEngine.getLoadWorker().getState() == javafx.concurrent.Worker.State.SUCCEEDED) {
                // Use a short delay (debounce) to ensure the resize event is complete
                Timeline debounceRefresh = new Timeline(new KeyFrame(Duration.millis(50), 
                    e -> webEngine.executeScript("refreshMapSize();")));
                debounceRefresh.play();
            }
        });
        
        mapView.heightProperty().addListener((obs, oldVal, newVal) -> {
            if (webEngine.getLoadWorker().getState() == javafx.concurrent.Worker.State.SUCCEEDED) {
                Timeline debounceRefresh = new Timeline(new KeyFrame(Duration.millis(50), 
                    e -> webEngine.executeScript("refreshMapSize();")));
                debounceRefresh.play();
            }
        });
        // --- END OF CRITICAL FIX ---

        // Load map with proper initialization
        webEngine.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == javafx.concurrent.Worker.State.SUCCEEDED) {
                System.out.println("Map loaded successfully");
                
                // 💡 Initial Fix: Run invalidateSize after a short delay (100ms) 
                // to ensure JavaFX layout has settled after the scene is initially shown.
                Platform.runLater(() -> {
                    try {
                        Timeline delayedRefresh = new Timeline(new KeyFrame(Duration.millis(100), 
                            e -> webEngine.executeScript("refreshMapSize();")));
                        delayedRefresh.play();

                        // Load initial incidents
                        List<Incident> incidents = apiClient.getIncidents();
                        updateMap(incidents);
                    } catch (Exception e) {
                        System.err.println("Error loading initial incidents for map: " + e.getMessage());
                    }
                });
            }
        });
        
        String mapUrl = getClass().getResource("/leaflet-map.html").toExternalForm();
        webEngine.load(mapUrl);
        
        container.getChildren().addAll(mapTitle, mapView);
        VBox.setVgrow(mapView, Priority.ALWAYS);
        
        return container;
    }

    private void triggerSOS() {
        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                System.out.println("Triggering SOS alert...");
                Random random = new Random();
                // Simulating a location slightly off the center of Delhi
                double lat = 28.6139 + (random.nextDouble() - 0.5) * 0.1;
                double lng = 77.2090 + (random.nextDouble() - 0.5) * 0.1;
                
                Incident incident = new Incident();
                incident.setReporter("Desktop User");
                incident.setLatitude(lat);
                incident.setLongitude(lng);
                incident.setDescription("EMERGENCY: SOS Alert triggered from desktop application");
                
                Incident created = apiClient.createIncident(incident);
                return null;
            }
            // ... (succeeded and failed methods are omitted for brevity, they are unchanged)
            @Override
            protected void succeeded() {
                Platform.runLater(() -> {
                    System.out.println("SOS alert succeeded, refreshing incidents...");
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Alert Sent");
                    alert.setHeaderText(null);
                    alert.setContentText("SOS Alert sent successfully!\nHelp is on the way!");
                    alert.showAndWait();
                    loadIncidents();
                });
            }
            
            @Override
            protected void failed() {
                Platform.runLater(() -> {
                    System.err.println("SOS alert failed: " + getException().getMessage());
                    getException().printStackTrace();
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Failed to send SOS alert: " + getException().getMessage());
                    alert.showAndWait();
                });
            }
        };
        
        new Thread(task).start();
    }

    private void showReportDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("📝 Report New Incident");
        
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));
        grid.setStyle("-fx-background: linear-gradient(to bottom, #34495e, #2c3e50);");
        
        TextField reporterField = new TextField();
        reporterField.setPromptText("Enter your name");
        reporterField.setStyle("-fx-background-color: white; -fx-background-radius: 5; -fx-pref-height: 35;");
        
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPrefRowCount(4);
        descriptionArea.setPromptText("Describe the incident in detail...");
        descriptionArea.setStyle("-fx-background-color: white; -fx-background-radius: 5;");
        
        TextField latField = new TextField("28.6139");
        latField.setStyle("-fx-background-color: white; -fx-background-radius: 5; -fx-pref-height: 35;");
        
        TextField lngField = new TextField("77.2090");
        lngField.setStyle("-fx-background-color: white; -fx-background-radius: 5; -fx-pref-height: 35;");
        
        Label[] labels = {
            new Label("👤 Reporter:"),
            new Label("📝 Description:"),
            new Label("🌍 Latitude:"),
            new Label("🌎 Longitude:")
        };
        
        for (Label label : labels) {
            label.setTextFill(Color.WHITE);
            label.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        }
        
        grid.add(labels[0], 0, 0);
        grid.add(reporterField, 1, 0);
        grid.add(labels[1], 0, 1);
        grid.add(descriptionArea, 1, 1);
        grid.add(labels[2], 0, 2);
        grid.add(latField, 1, 2);
        grid.add(labels[3], 0, 3);
        grid.add(lngField, 1, 3);
        
        Button submitButton = new Button("📝 Submit Report");
        submitButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        submitButton.setStyle("-fx-background-color: linear-gradient(to bottom, #27ae60, #229954); -fx-text-fill: white; -fx-background-radius: 20; -fx-pref-width: 150; -fx-pref-height: 40; -fx-cursor: hand;");
        submitButton.setOnAction(e -> {
            try {
                Incident incident = new Incident();
                incident.setReporter(reporterField.getText().trim());
                incident.setDescription(descriptionArea.getText().trim());
                incident.setLatitude(Double.parseDouble(latField.getText()));
                incident.setLongitude(Double.parseDouble(lngField.getText()));
                
                Incident created = apiClient.createIncident(incident);
                
                dialog.close();
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Incident reported successfully!\nID: " + created.getId());
                alert.showAndWait();
                
                loadIncidents();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Error: " + ex.getMessage());
                alert.showAndWait();
            }
        });
        
        grid.add(submitButton, 0, 4, 2, 1);
        
        Scene scene = new Scene(grid, 450, 350);
        scene.getStylesheets().add("data:text/css," + 
            ".text-field:focused { -fx-effect: dropshadow(gaussian, #3498db, 5, 0, 0, 0); }" +
            ".text-area:focused { -fx-effect: dropshadow(gaussian, #3498db, 5, 0, 0, 0); }");
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void loadIncidents() {
        Task<List<Incident>> task = new Task<List<Incident>>() {
            @Override
            protected List<Incident> call() throws Exception {
                return apiClient.getIncidents();
            }
            
            @Override
            protected void succeeded() {
                Platform.runLater(() -> {
                    List<Incident> incidents = getValue();
                    updateTable(incidents);
                    updateStats(incidents);
                    statusLabel.setText("● System Online - Last updated: " + 
                        java.time.LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
                    statusLabel.setTextFill(Color.LIGHTGREEN);
                });
            }
            
            @Override
            protected void failed() {
                Platform.runLater(() -> {
                    statusLabel.setText("● Connection Error");
                    statusLabel.setTextFill(Color.RED);
                    
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Connection Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Failed to load incidents: " + getException().getMessage());
                    alert.showAndWait();
                });
            }
        };
        
        new Thread(task).start();
    }

    private void updateTable(List<Incident> incidents) {
        incidentTable.getItems().clear();
        incidentTable.getItems().addAll(incidents);
        incidentTable.refresh();
        updateMap(incidents);
    }

    private void updateMap(List<Incident> incidents) {
        if (webEngine != null && webEngine.getLoadWorker().getState() == javafx.concurrent.Worker.State.SUCCEEDED) {
            try {
                // Clear existing markers
                webEngine.executeScript("clearIncidents();");
                
                // Add each incident individually
                for (Incident incident : incidents) {
                    String jsCode = String.format(
                        "addIncident({id:%d,reporter:'%s',latitude:%f,longitude:%f,description:'%s',verified:%s,confidence:%f,reportedAt:'%s'});",
                        incident.getId() != null ? incident.getId() : 0,
                        incident.getReporter() != null ? incident.getReporter().replace("'", "\\'"): "Anonymous",
                        incident.getLatitude(),
                        incident.getLongitude(),
                        incident.getDescription() != null ? incident.getDescription().replace("'", "\\'"): "No description",
                        incident.isVerified(),
                        incident.getConfidence(),
                        incident.getReportedAt() != null ? incident.getReportedAt().toString() : ""
                    );
                    webEngine.executeScript(jsCode);
                }
                
                // Fit map to show all markers
                if (incidents.size() > 0) {
                    webEngine.executeScript("fitMapToMarkers();");
                }
                
            } catch (Exception e) {
                System.err.println("Error updating map: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void updateStats(List<Incident> incidents) {
        long activeCount = incidents.stream().filter(i -> !i.isVerified()).count();
        long verifiedCount = incidents.stream().filter(Incident::isVerified).count();
        
        statsLabel.setText(String.format(
            "📊 Total: %d | 🔴 Active: %d | ✅ Verified: %d | ⚡ Response Time: <5min",
            incidents.size(), activeCount, verifiedCount));
    }

    public static void main(String[] args) {
        launch(args);
    }
}