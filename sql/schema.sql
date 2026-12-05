-- ECUYTAP test database schema
-- Run with: mysql -u root -p < sql/schema.sql
-- or open this file in MySQL Workbench and execute it.

CREATE DATABASE IF NOT EXISTS ecuytap_automation_db
  CHARACTER SET utf8mb4;

USE ecuytap_automation_db;

-- Users table
-- username is UNIQUE so that INSERT IGNORE in the tests does not create duplicates.
CREATE TABLE IF NOT EXISTS users (
  id INT NOT NULL AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL,
  email VARCHAR(100) NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) DEFAULT 'customer',
  PRIMARY KEY (id),
  UNIQUE KEY uq_users_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Products table
CREATE TABLE IF NOT EXISTS products (
  id INT NOT NULL AUTO_INCREMENT,
  product_name VARCHAR(100) NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  stock INT NOT NULL,
  category VARCHAR(50) DEFAULT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Sample product data (same products as the Sauce Demo site).
-- INSERT IGNORE keeps the script safe to run more than once.
INSERT IGNORE INTO products (id, product_name, price, stock, category) VALUES
  (1, 'Sauce Labs Backpack',     29.99, 10, 'Bags'),
  (2, 'Sauce Labs Bike Light',    9.99, 25, 'Lighting'),
  (3, 'Sauce Labs Bolt T-Shirt', 15.99, 15, 'Clothing'),
  (4, 'Sauce Labs Fleece Jacket', 49.99,  5, 'Clothing');

-- Note: the users table starts empty. The tests insert their own
-- test user ('otomasyon_kullanicisi') when they run.
