--migration callback
CREATE TABLE IF NOT EXISTS migration_log(
    id SERIAL PRIMARY KEY,
    message VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO migration_log(message) VALUES('Migration Started');