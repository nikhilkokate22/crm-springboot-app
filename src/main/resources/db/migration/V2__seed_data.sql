-- V2__seed_data.sql
-- Seed data for development and testing

-- Insert demo users
INSERT INTO users (username, password, role, enabled, created_at, updated_at) VALUES
('demo_user', '$2a$10$N9qo8uLOickgx2ZMRZoMyeiKZibqHn4yFdN6JE3zX6QvxuXEPdIWu', 'ROLE_USER', true, NOW(), NOW()),
('sales_manager', '$2a$10$N9qo8uLOickgx2ZMRZoMyeiKZibqHn4yFdN6JE3zX6QvxuXEPdIWu', 'ROLE_USER', true, NOW(), NOW()),
('customer_support', '$2a$10$N9qo8uLOickgx2ZMRZoMyeiKZibqHn4yFdN6JE3zX6QvxuXEPdIWu', 'ROLE_USER', true, NOW(), NOW());

-- Insert demo customers
INSERT INTO customers (name, email, phone, company, status, created_at, updated_at) VALUES
('Acme Corporation', 'contact@acme.com', '1-800-ACME-001', 'Acme Corp', 'Active', NOW(), NOW()),
('TechStart Innovations', 'info@techstart.com', '1-800-TECH-001', 'TechStart Inc', 'Active', NOW(), NOW()),
('Global Solutions Ltd', 'sales@globalsol.com', '1-800-GLOB-001', 'Global Solutions', 'Active', NOW(), NOW()),
('CloudFirst Systems', 'hello@cloudfirst.com', '1-800-CLOUD-01', 'CloudFirst', 'Inactive', NOW(), NOW()),
('DataDriven Analytics', 'contact@datadri.com', '1-800-DATA-001', 'DataDriven Inc', 'Active', NOW(), NOW());

-- Insert demo leads
INSERT INTO leads (name, email, status, customer_id, created_at, updated_at) VALUES
('John Smith', 'john.smith@example.com', 'New', NULL, NOW(), NOW()),
('Sarah Johnson', 'sarah.johnson@example.com', 'Contacted', 1, NOW(), NOW()),
('Michael Chen', 'michael.chen@example.com', 'New', NULL, NOW(), NOW()),
('Emily Rodriguez', 'emily.rodriguez@example.com', 'Contacted', 2, NOW(), NOW()),
('David Williams', 'david.williams@example.com', 'Converted', 3, NOW(), NOW()),
('Jessica Lee', 'jessica.lee@example.com', 'New', NULL, NOW(), NOW()),
('Robert Taylor', 'robert.taylor@example.com', 'Contacted', 5, NOW(), NOW()),
('Amanda Martinez', 'amanda.martinez@example.com', 'New', NULL, NOW(), NOW()),
('Christopher Davis', 'chris.davis@example.com', 'Converted', 1, NOW(), NOW()),
('Michelle Brown', 'michelle.brown@example.com', 'Contacted', 4, NOW(), NOW());
