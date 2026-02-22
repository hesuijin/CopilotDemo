-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS copilot_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE copilot_db;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    phone VARCHAR(20),
    status INT DEFAULT 1 COMMENT '1: Active, 0: Inactive, 2: Suspended',
    role VARCHAR(20) DEFAULT 'USER' COMMENT 'USER, ADMIN, MODERATOR',
    enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_status (status),
    INDEX idx_role (role),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='User table';

-- Create audit_logs table (optional, for demonstration)
CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    action VARCHAR(50) NOT NULL COMMENT 'CREATE, UPDATE, DELETE, LOGIN, LOGOUT',
    description TEXT,
    ip_address VARCHAR(45),
    user_agent TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user_id (user_id),
    INDEX idx_action (action),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Audit logs';

-- Insert default admin user (password: admin123)
INSERT IGNORE INTO users (username, email, password, full_name, role, status, enabled) VALUES
('admin', 'admin@example.com', '$2a$10$YourHashedPasswordHere', 'Administrator', 'ADMIN', 1, TRUE);

-- Insert sample users (password: user123)
INSERT IGNORE INTO users (username, email, password, full_name, phone, role, status, enabled) VALUES
('user1', 'user1@example.com', '$2a$10$YourHashedPasswordHere', 'John Doe', '+1234567890', 'USER', 1, TRUE),
('user2', 'user2@example.com', '$2a$10$YourHashedPasswordHere', 'Jane Smith', '+0987654321', 'USER', 1, TRUE),
('moderator1', 'moderator@example.com', '$2a$10$YourHashedPasswordHere', 'Moderator User', '+1122334455', 'MODERATOR', 1, TRUE);