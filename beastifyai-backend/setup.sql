CREATE DATABASE IF NOT EXISTS beastifyai;
USE beastifyai;

CREATE TABLE IF NOT EXISTS meals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(50) NOT NULL,
    calories INT NOT NULL,
    protein DECIMAL(10,2),
    carbs DECIMAL(10,2),
    fat DECIMAL(10,2),
    fiber DECIMAL(10,2),
    sugar DECIMAL(10,2),
    notes TEXT,
    date DATETIME DEFAULT CURRENT_TIMESTAMP
); 