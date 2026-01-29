CREATE DATABASE IF NOT EXISTS uberx;
USE uberx;

-- Users table (riders and drivers)
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    phone VARCHAR(10) NOT NULL UNIQUE,
    type ENUM('RIDER','DRIVER') NOT NULL,
    vehicle_type VARCHAR(30),
    vehicle_model VARCHAR(30),
    vehicle_number VARCHAR(20),
    rating FLOAT DEFAULT 0,
    total_ratings INT DEFAULT 0
);

-- Vehicles
CREATE TABLE vehicles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(30) NOT NULL,
    model VARCHAR(30) NOT NULL,
    base_fare FLOAT NOT NULL,
    per_km_rate FLOAT NOT NULL
);

-- Rides
CREATE TABLE rides (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rider_id INT NOT NULL,
    driver_id INT,
    pickup VARCHAR(100) NOT NULL,
    drop_location VARCHAR(100) NOT NULL,
    distance FLOAT NOT NULL,
    fare FLOAT NOT NULL,
    status ENUM('PENDING','ONGOING','COMPLETED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(rider_id) REFERENCES users(id),
    FOREIGN KEY(driver_id) REFERENCES users(id)
);

-- OTP table
CREATE TABLE otp (
    phone VARCHAR(10) PRIMARY KEY,
    code VARCHAR(6) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
