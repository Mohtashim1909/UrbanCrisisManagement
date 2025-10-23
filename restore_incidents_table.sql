-- Restore incidents table for Urban Crisis Management System
-- Connect to PostgreSQL 17 on port 5433, database: ucmdb

CREATE TABLE IF NOT EXISTS incidents (
    id BIGSERIAL PRIMARY KEY,
    reporter VARCHAR(255),
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    description TEXT,
    reported_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    verified BOOLEAN DEFAULT FALSE,
    confidence DOUBLE PRECISION DEFAULT 0.0
);

-- Create index for better query performance
CREATE INDEX IF NOT EXISTS idx_incidents_reported_at ON incidents(reported_at DESC);
CREATE INDEX IF NOT EXISTS idx_incidents_verified ON incidents(verified);

-- Insert some sample data for testing
INSERT INTO incidents (reporter, latitude, longitude, description, verified, confidence) VALUES
('System Admin', 28.6139, 77.2090, 'Test incident - System restored', false, 0.8),
('Emergency Services', 28.6200, 77.2100, 'Sample emergency report', true, 0.9);

-- Verify table creation
SELECT 'Table created successfully' as status;
SELECT COUNT(*) as incident_count FROM incidents;