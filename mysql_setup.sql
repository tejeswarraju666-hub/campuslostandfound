-- Step 1: Create and use database
CREATE DATABASE IF NOT EXISTS campus_lost_found;
USE campus_lost_found;

-- Step 2: Create categories table
CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description TEXT
);

-- Step 3: Create users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Step 4: Create items table
CREATE TABLE items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    category_id BIGINT,
    status ENUM('LOST', 'FOUND', 'CLAIMED') NOT NULL,
    photo_url VARCHAR(500),
    location VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    lost_by_user_id BIGINT,
    found_by_user_id BIGINT,
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (lost_by_user_id) REFERENCES users(id),
    FOREIGN KEY (found_by_user_id) REFERENCES users(id)
);

-- Step 5: Insert sample categories
INSERT INTO categories (name, description) VALUES 
('Electronics', 'Mobile phones, laptops, headphones, chargers'),
('Personal Items', 'Wallets, bags, jewelry, watches'),
('Academic', 'Textbooks, notebooks, calculators, stationery'),
('Sports Equipment', 'Balls, rackets, gym clothes, water bottles'),
('Accessories', 'Glasses, keys, umbrellas, hats'),
('Documents', 'ID cards, licenses, certificates');

-- Step 6: Insert admin user only
INSERT INTO users (name, email, password, role) VALUES 
('System Admin', 'admin@campus.edu', 'admin123', 'ADMIN');

-- Step 7: No sample items - clean database

-- Step 8: Verify tables created
SHOW TABLES;
SELECT * FROM categories;
SELECT * FROM users;
SELECT * FROM items;