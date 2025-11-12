-- Create lottery_results table
CREATE TABLE IF NOT EXISTS lottery_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lottery_name VARCHAR(50) NOT NULL,
    draw_date VARCHAR(50) NOT NULL,
    numbers LONGTEXT NOT NULL,
    bonus_number VARCHAR(10),
    venue VARCHAR(100),
    first_prize VARCHAR(50),
    created_at BIGINT NOT NULL,
    updated_at BIGINT NOT NULL,
    INDEX idx_lottery_name (lottery_name),
    INDEX idx_draw_date (draw_date)
);

-- Sample data
INSERT INTO lottery_results (lottery_name, draw_date, numbers, bonus_number, venue, first_prize, created_at, updated_at)
VALUES 
('Jayoda', '2025-11-12', '12,35,48,61,74,89', '15', 'Main Draw', '$2,500,000', NOW(), NOW()),
('Jovisetha', '2025-11-11', '23,41,56,67,82,91', '28', 'Evening Draw', '$1,800,000', NOW(), NOW());
