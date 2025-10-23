-- Create incident table (singular) as expected by backend
CREATE TABLE IF NOT EXISTS incident (
  id BIGSERIAL PRIMARY KEY,
  reporter VARCHAR(255),
  latitude DOUBLE PRECISION,
  longitude DOUBLE PRECISION,
  description TEXT,
  reported_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  verified BOOLEAN DEFAULT FALSE,
  confidence DOUBLE PRECISION DEFAULT 0.0
);

-- Verify table creation
SELECT 'Incident table created successfully' as status;