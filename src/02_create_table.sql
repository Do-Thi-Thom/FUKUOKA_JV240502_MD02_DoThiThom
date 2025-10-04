-- Sử dụng database
USE db_tourist_attractions;

-- Tạo bảng tourist_attraction
CREATE TABLE IF NOT EXISTS tourist_attraction (
    place_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Mã địa điểm',
    place_name VARCHAR(150) NOT NULL UNIQUE COMMENT 'Tên địa điểm',
    province_name VARCHAR(100) NOT NULL COMMENT 'Tên tỉnh thành',
    country_name VARCHAR(100) NOT NULL COMMENT 'Tên quốc gia',
    attractions VARCHAR(255) NOT NULL COMMENT 'Các điểm tham quan',
    price DOUBLE NOT NULL CHECK (price > 0) COMMENT 'Giá vé',
    unit_price VARCHAR(20) NOT NULL COMMENT 'Đơn vị giá'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tạo index cho các trường thường được tìm kiếm
CREATE INDEX idx_country_name ON tourist_attraction(country_name);
CREATE INDEX idx_province_name ON tourist_attraction(province_name);
CREATE INDEX idx_place_name ON tourist_attraction(place_name);