package com.tourist.dao;

import com.tourist.config.DatabaseConfig;
import com.tourist.model.TouristAttraction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TouristAttractionDAO {
    
    public List<TouristAttraction> getAllTouristAttractions() throws SQLException {
        List<TouristAttraction> attractions = new ArrayList<>();
        
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL sp_get_all_tourist_attractions()}")) {
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                TouristAttraction attraction = new TouristAttraction(
                    rs.getInt("place_id"),
                    rs.getString("place_name"),
                    rs.getString("province_name"),
                    rs.getString("country_name"),
                    rs.getString("attractions"),
                    rs.getDouble("price"),
                    rs.getString("unit_price")
                );
                attractions.add(attraction);
            }
        }
        
        return attractions;
    }
    
    public boolean addTouristAttraction(TouristAttraction attraction) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL sp_add_tourist_attraction(?, ?, ?, ?, ?, ?)}")) {
            
            stmt.setString(1, attraction.getPlaceName());
            stmt.setString(2, attraction.getProvinceName());
            stmt.setString(3, attraction.getCountryName());
            stmt.setString(4, attraction.getAttractions());
            stmt.setDouble(5, attraction.getPrice());
            stmt.setString(6, attraction.getUnitPrice());
            
            boolean hasResultSet = stmt.execute();
            if (hasResultSet) {
                try (ResultSet rs = stmt.getResultSet()) {
                    if (rs.next()) {
                        String message = rs.getString("message");
                        return message != null && message.contains("thành công");
                    }
                }
            }
            return false;
        }
    }
    
    public TouristAttraction getTouristAttractionById(int placeId) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL sp_get_tourist_attraction_by_id(?)}")) {
            
            stmt.setInt(1, placeId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new TouristAttraction(
                    rs.getInt("place_id"),
                    rs.getString("place_name"),
                    rs.getString("province_name"),
                    rs.getString("country_name"),
                    rs.getString("attractions"),
                    rs.getDouble("price"),
                    rs.getString("unit_price")
                );
            }
        }
        
        return null;
    }
    
    public boolean updateTouristAttraction(TouristAttraction attraction) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL sp_update_tourist_attraction(?, ?, ?, ?, ?, ?, ?)}")) {
            
            stmt.setInt(1, attraction.getPlaceId());
            stmt.setString(2, attraction.getPlaceName());
            stmt.setString(3, attraction.getProvinceName());
            stmt.setString(4, attraction.getCountryName());
            stmt.setString(5, attraction.getAttractions());
            stmt.setDouble(6, attraction.getPrice());
            stmt.setString(7, attraction.getUnitPrice());
            
            boolean hasResultSet = stmt.execute();
            if (hasResultSet) {
                try (ResultSet rs = stmt.getResultSet()) {
                    if (rs.next()) {
                        String message = rs.getString("message");
                        return message != null && message.contains("thành công");
                    }
                }
            }
            return false;
        }
    }
    
    public boolean deleteTouristAttraction(int placeId) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL sp_delete_tourist_attraction(?)}")) {
            
            stmt.setInt(1, placeId);
            
            boolean hasResultSet = stmt.execute();
            if (hasResultSet) {
                try (ResultSet rs = stmt.getResultSet()) {
                    if (rs.next()) {
                        String message = rs.getString("message");
                        return message != null && message.contains("thành công");
                    }
                }
            }
            return false;
        }
    }
    
    public List<TouristAttraction> searchByCountryName(String countryName) throws SQLException {
        List<TouristAttraction> attractions = new ArrayList<>();
        
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL sp_search_tourist_attractions_by_country(?)}")) {
            
            stmt.setString(1, countryName);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                TouristAttraction attraction = new TouristAttraction(
                    rs.getInt("place_id"),
                    rs.getString("place_name"),
                    rs.getString("province_name"),
                    rs.getString("country_name"),
                    rs.getString("attractions"),
                    rs.getDouble("price"),
                    rs.getString("unit_price")
                );
                attractions.add(attraction);
            }
        }
        
        return attractions;
    }
}
