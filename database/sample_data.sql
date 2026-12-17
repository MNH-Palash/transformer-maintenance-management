USE transformer_maintenance;

INSERT INTO transformers
(asset_code, location, capacity_kva, manufacturer, installation_date, status)
VALUES
('TR-DEMO-001', 'Demonstration Feeder A', 200.00, 'Sample Manufacturer', '2022-04-15', 'ACTIVE'),
('TR-DEMO-002', 'Demonstration Feeder B', 315.00, 'Sample Manufacturer', '2021-09-10', 'UNDER_MAINTENANCE');

INSERT INTO maintenance_records
(transformer_id, maintenance_date, maintenance_type, description, performed_by, next_due_date)
VALUES
(1, '2025-01-10', 'Routine inspection', 'Demonstration record only.', 'Demo Technician', '2025-07-10');

INSERT INTO load_readings
(transformer_id, reading_date, load_kw, voltage_v, notes)
VALUES
(1, '2025-01-10', 125.50, 415.00, 'Illustrative sample reading.');
