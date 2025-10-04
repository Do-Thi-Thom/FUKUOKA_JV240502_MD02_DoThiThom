-- Sử dụng database
USE db_tourist_attractions;

-- 1. Procedure lấy danh sách các điểm du lịch
DELIMITER //
CREATE PROCEDURE sp_get_all_tourist_attractions()
BEGIN
    SELECT 
        place_id,
        place_name,
        province_name,
        country_name,
        attractions,
        price,
        unit_price
    FROM tourist_attraction
    ORDER BY place_name;
END //
DELIMITER ;

-- 2. Procedure thêm mới một điểm du lịch
DELIMITER //
CREATE PROCEDURE sp_add_tourist_attraction(
    IN p_place_name VARCHAR(150),
    IN p_province_name VARCHAR(100),
    IN p_country_name VARCHAR(100),
    IN p_attractions VARCHAR(255),
    IN p_price DOUBLE,
    IN p_unit_price VARCHAR(20)
)
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;
    
    START TRANSACTION;
    
    INSERT INTO tourist_attraction (
        place_name,
        province_name,
        country_name,
        attractions,
        price,
        unit_price
    ) VALUES (
        p_place_name,
        p_province_name,
        p_country_name,
        p_attractions,
        p_price,
        p_unit_price
    );
    
    COMMIT;
    
    SELECT 'Điểm du lịch đã được thêm thành công!' AS message;
END //
DELIMITER ;

-- 3. Procedure lấy thông tin điểm du lịch theo place_id
DELIMITER //
CREATE PROCEDURE sp_get_tourist_attraction_by_id(
    IN p_place_id INT
)
BEGIN
    SELECT 
        place_id,
        place_name,
        province_name,
        country_name,
        attractions,
        price,
        unit_price
    FROM tourist_attraction
    WHERE place_id = p_place_id;
END //
DELIMITER ;

-- 4. Procedure cập nhật thông tin điểm du lịch
DELIMITER //
CREATE PROCEDURE sp_update_tourist_attraction(
    IN p_place_id INT,
    IN p_place_name VARCHAR(150),
    IN p_province_name VARCHAR(100),
    IN p_country_name VARCHAR(100),
    IN p_attractions VARCHAR(255),
    IN p_price DOUBLE,
    IN p_unit_price VARCHAR(20)
)
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;
    
    START TRANSACTION;
    
    UPDATE tourist_attraction 
    SET 
        place_name = p_place_name,
        province_name = p_province_name,
        country_name = p_country_name,
        attractions = p_attractions,
        price = p_price,
        unit_price = p_unit_price
    WHERE place_id = p_place_id;
    
    IF ROW_COUNT() = 0 THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Không tìm thấy điểm du lịch với ID này!';
    END IF;
    
    COMMIT;
    
    SELECT 'Thông tin điểm du lịch đã được cập nhật thành công!' AS message;
END //
DELIMITER ;

-- 5. Procedure xóa điểm du lịch
DELIMITER //
CREATE PROCEDURE sp_delete_tourist_attraction(
    IN p_place_id INT
)
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;
    
    START TRANSACTION;
    
    DELETE FROM tourist_attraction 
    WHERE place_id = p_place_id;
    
    IF ROW_COUNT() = 0 THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Không tìm thấy điểm du lịch với ID này!';
    END IF;
    
    COMMIT;
    
    SELECT 'Điểm du lịch đã được xóa thành công!' AS message;
END //
DELIMITER ;

-- 6. Procedure tìm kiếm điểm du lịch theo country_name (tìm gần đúng)
DELIMITER //
CREATE PROCEDURE sp_search_tourist_attractions_by_country(
    IN p_country_name VARCHAR(100)
)
BEGIN
    SELECT 
        place_id,
        place_name,
        province_name,
        country_name,
        attractions,
        price,
        unit_price
    FROM tourist_attraction
    WHERE country_name LIKE CONCAT('%', p_country_name, '%')
    ORDER BY place_name;
END //
DELIMITER ;