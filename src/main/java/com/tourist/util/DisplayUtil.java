package com.tourist.util;

import com.tourist.model.TouristAttraction;
import java.util.List;

public class DisplayUtil {
    
    public static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("            TOURIST ATTRACTIONS MANAGEMENT");
        System.out.println("=".repeat(60));
        System.out.println("1. Danh sách địa điểm du lịch");
        System.out.println("2. Thêm mới địa điểm du lịch");
        System.out.println("3. Cập nhật địa điểm du lịch");
        System.out.println("4. Xóa địa điểm du lịch");
        System.out.println("5. Tìm kiếm địa điểm du lịch theo tên quốc gia");
        System.out.println("6. Thoát");
        System.out.println("=".repeat(60));
    }
    
    public static void displayTouristAttractions(List<TouristAttraction> attractions) {
        if (attractions == null || attractions.isEmpty()) {
            System.out.println("Không có dữ liệu điểm du lịch!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(120));
        System.out.println("DANH SÁCH ĐIỂM DU LỊCH");
        System.out.println("=".repeat(120));
        System.out.printf("%-5s %-25s %-20s %-15s %-30s %-15s %-10s%n", 
                         "ID", "Tên địa điểm", "Tỉnh thành", "Quốc gia", 
                         "Điểm tham quan", "Giá vé", "Đơn vị");
        System.out.println("-".repeat(120));
        
        for (TouristAttraction attraction : attractions) {
            System.out.printf("%-5d %-25s %-20s %-15s %-30s %-15.2f %-10s%n",
                             attraction.getPlaceId(),
                             attraction.getPlaceName(),
                             attraction.getProvinceName(),
                             attraction.getCountryName(),
                             attraction.getAttractions(),
                             attraction.getPrice(),
                             attraction.getUnitPrice());
        }
        
        System.out.println("=".repeat(120));
        System.out.println("Tổng số: " + attractions.size() + " điểm du lịch");
    }
    
    public static void displayTouristAttractionDetail(TouristAttraction attraction) {
        if (attraction == null) {
            System.out.println("Không tìm thấy điểm du lịch!");
            return;
        }
        
        System.out.println("\n" + attraction.getDetailedInfo());
    }
    
    public static void displaySuccessMessage(String message) {
        System.out.println("\n✓ " + message);
    }
    
    public static void displayErrorMessage(String message) {
        System.out.println("\n✗ " + message);
    }
}
