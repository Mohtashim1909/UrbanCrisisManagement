-- Create database for Urban Crisis Management
CREATE DATABASE ucmdb;

-- Connect to the database
\c ucmdb;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create incidents table
CREATE TABLE IF NOT EXISTS incidents (
    id BIGSERIAL PRIMARY KEY,
    reporter VARCHAR(255),
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    description TEXT,
    reported_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    verified BOOLEAN DEFAULT FALSE,
    confidence DOUBLE PRECISION DEFAULT 0.0
);

-- Insert sample data
INSERT INTO incidents (reporter, latitude, longitude, description, verified, confidence) VALUES
('Emergency Services', 28.6139, 77.2090, 'Fire emergency at residential complex', true, 0.95),
('Traffic Police', 28.7041, 77.1025, 'Major traffic accident on highway', false, 0.75),
('Hospital Staff', 28.6500, 77.2300, 'Medical emergency - ambulance dispatched', true, 0.88),
('Citizen Report', 28.6200, 77.2100, 'Flooding in residential area', false, 0.65),
('Fire Department', 28.6800, 77.1800, 'Building collapse reported', true, 0.92);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_incidents_reported_at ON incidents(reported_at);
CREATE INDEX IF NOT EXISTS idx_incidents_verified ON incidents(verified);
CREATE INDEX IF NOT EXISTS idx_incidents_location ON incidents(latitude, longitude);

-- Display created tables
\dt