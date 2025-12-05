CREATE DATABASE user_service CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
use user_service;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE,
    primary_mobile VARCHAR(20) NOT NULL UNIQUE,
    secondary_mobile VARCHAR(20),
    aadhaar VARCHAR(20) NOT NULL UNIQUE,
    pan VARCHAR(20) NOT NULL UNIQUE,
    date_of_birth DATE,
    place_of_birth VARCHAR(255),
    current_address TEXT,
    permanent_address TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;