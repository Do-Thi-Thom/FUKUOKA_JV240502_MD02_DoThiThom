package com.tourist.service;

import com.tourist.dao.TouristAttractionDAO;
import com.tourist.model.TouristAttraction;
import java.sql.SQLException;
import java.util.List;

public class TouristAttractionService {
    
    private TouristAttractionDAO dao;
    
    public TouristAttractionService() {
        this.dao = new TouristAttractionDAO();
    }
    
    public List<TouristAttraction> getAllTouristAttractions() {
        try {
            return dao.getAllTouristAttractions();
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách điểm du lịch: " + e.getMessage());
            return null;
        }
    }
    
    public boolean addTouristAttraction(TouristAttraction attraction) {
        try {
            return dao.addTouristAttraction(attraction);
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm điểm du lịch: " + e.getMessage());
            return false;
        }
    }
    
    public TouristAttraction getTouristAttractionById(int placeId) {
        try {
            return dao.getTouristAttractionById(placeId);
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy điểm du lịch: " + e.getMessage());
            return null;
        }
    }
    
    public boolean updateTouristAttraction(TouristAttraction attraction) {
        try {
            return dao.updateTouristAttraction(attraction);
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật điểm du lịch: " + e.getMessage());
            return false;
        }
    }
    
    public boolean deleteTouristAttraction(int placeId) {
        try {
            return dao.deleteTouristAttraction(placeId);
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa điểm du lịch: " + e.getMessage());
            return false;
        }
    }
    
    public List<TouristAttraction> searchByCountryName(String countryName) {
        try {
            return dao.searchByCountryName(countryName);
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm điểm du lịch: " + e.getMessage());
            return null;
        }
    }
}
