-- Check all incidents in the database
SELECT id, reporter, description, latitude, longitude, reported_at, verified, confidence 
FROM incident 
ORDER BY reported_at DESC;