-- Database Setup Script for Product Management System
-- Execute this script in MySQL to set up the database

-- Create Database
CREATE DATABASE IF NOT EXISTS fsadexam;
USE fsadexam;

-- Drop existing table if present (for fresh setup)
DROP TABLE IF EXISTS product;

-- Create Product Table
CREATE TABLE product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    date DATE,
    status VARCHAR(50) NOT NULL
);

-- Insert sample data (optional)
INSERT INTO product (name, description, date, status) VALUES
('Sample Product 1', 'Description for product 1', '2026-03-10', 'Active'),
('Sample Product 2', 'Description for product 2', '2026-02-10', 'Inactive');

-- Verify table creation
SELECT * FROM product;
