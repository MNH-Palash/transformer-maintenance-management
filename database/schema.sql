CREATE DATABASE IF NOT EXISTS transformer_maintenance
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE transformer_maintenance;

CREATE TABLE IF NOT EXISTS transformers (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  asset_code VARCHAR(40) NOT NULL UNIQUE,
  location VARCHAR(160) NOT NULL,
  capacity_kva DECIMAL(10,2) NOT NULL,
  manufacturer VARCHAR(100),
  installation_date DATE,
  status ENUM('ACTIVE','UNDER_MAINTENANCE','RETIRED') NOT NULL DEFAULT 'ACTIVE',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS maintenance_records (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  transformer_id BIGINT NOT NULL,
  maintenance_date DATE NOT NULL,
  maintenance_type VARCHAR(100) NOT NULL,
  description TEXT NOT NULL,
  performed_by VARCHAR(120),
  next_due_date DATE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_maintenance_transformer
    FOREIGN KEY (transformer_id) REFERENCES transformers(id)
    ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS load_readings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  transformer_id BIGINT NOT NULL,
  reading_date DATE NOT NULL,
  load_kw DECIMAL(10,2) NOT NULL,
  voltage_v DECIMAL(10,2),
  notes VARCHAR(500),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_reading_transformer
    FOREIGN KEY (transformer_id) REFERENCES transformers(id)
    ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE INDEX idx_maintenance_due ON maintenance_records(next_due_date);
CREATE INDEX idx_reading_date ON load_readings(reading_date);
