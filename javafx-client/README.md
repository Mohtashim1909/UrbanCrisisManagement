# Urban Crisis Management - JavaFX Client

Modern JavaFX desktop application for the Urban Crisis Management System.

## Features

- **Real-time Incident Monitoring**: View all reported incidents in a table format
- **SOS Alert System**: One-click emergency alert button
- **Incident Reporting**: Form-based incident reporting with location coordinates
- **Auto-refresh**: Automatically updates incident list every 30 seconds
- **Modern UI**: Clean, responsive JavaFX interface with proper styling

## Requirements

- Java 17+
- Maven 3.6+
- Running Urban Crisis Management Backend (on localhost:8080)

## Running the Application

### Option 1: Using Maven
```bash
mvn javafx:run
```

### Option 2: Using the run script
```bash
run.bat
```

### Option 3: Compile and run manually
```bash
mvn clean compile
mvn javafx:run
```

## Testing API Connection

To test if the JavaFX client can connect to the backend:

```bash
mvn compile exec:java -Dexec.mainClass="com.urbancrisis.client.ApiTest"
```

## Application Structure

- `CrisisManagementApp.java` - Main JavaFX application
- `ApiClient.java` - HTTP client for backend communication
- `Incident.java` - Data model for incidents
- `ApiTest.java` - Standalone API connectivity test

## Key Improvements over Swing

- **Better Performance**: Hardware-accelerated graphics
- **Modern Look**: Native styling and animations
- **Responsive Design**: Better handling of different screen sizes
- **Cleaner Code**: Declarative UI with better separation of concerns
- **Future-proof**: Active development and modern architecture

## Usage

1. **Start the Backend**: Ensure the Spring Boot backend is running on port 8080
2. **Launch JavaFX App**: Run `mvn javafx:run`
3. **Monitor Incidents**: View real-time incident updates in the table
4. **Report Incidents**: Click "Report Incident" to submit new incidents
5. **Emergency Alerts**: Use "TRIGGER SOS ALERT" for emergency situations

The application will automatically refresh incident data every 30 seconds and display connection status in the header.