-- Clean existing data and reset database
USE campus_lost_found;

-- Delete all existing data
DELETE FROM items;
DELETE FROM users;
DELETE FROM categories;

-- Reset auto increment counters
ALTER TABLE items AUTO_INCREMENT = 1;
ALTER TABLE users AUTO_INCREMENT = 1;
ALTER TABLE categories AUTO_INCREMENT = 1;

-- Insert only categories (no sample data)
INSERT INTO categories (name, description) VALUES 
('Electronics', 'Mobile phones, laptops, headphones, chargers'),
('Personal Items', 'Wallets, bags, jewelry, watches'),
('Academic', 'Textbooks, notebooks, calculators, stationery'),
('Sports Equipment', 'Balls, rackets, gym clothes, water bottles'),
('Accessories', 'Glasses, keys, umbrellas, hats'),
('Documents', 'ID cards, licenses, certificates');

-- Insert only admin user (no sample users or items)
INSERT INTO users (name, email, password, role) VALUES 
('System Admin', 'admin@campus.edu', 'admin123', 'ADMIN');

-- Verify clean database
SELECT 'Categories:' as table_name;
SELECT * FROM categories;
SELECT 'Users:' as table_name;
SELECT * FROM users;
SELECT 'Items:' as table_name;
SELECT * FROM items;