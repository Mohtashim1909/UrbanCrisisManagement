-- Flyway migration: create users and incident tables for Postgres

CREATE TABLE IF NOT EXISTS users (
  id BIGSERIAL PRIMARY KEY,
  username VARCHAR(255) UNIQUE NOT NULL,
  password VARCHAR(512) NOT NULL,
  role VARCHAR(50) NOT NULL DEFAULT 'USER'
);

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
