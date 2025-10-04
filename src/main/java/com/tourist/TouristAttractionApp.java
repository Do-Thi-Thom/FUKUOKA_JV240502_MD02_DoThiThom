package com.tourist;

import com.tourist.config.DatabaseConfig;
import com.tourist.model.TouristAttraction;
import com.tourist.service.TouristAttractionService;
import com.tourist.util.DisplayUtil;
import com.tourist.util.InputValidator;
import java.util.List;

public class TouristAttractionApp {
    
    private TouristAttractionService service;
    
    public TouristAttractionApp() {
        this.service = new TouristAttractionService();
    }
    
    public static void main(String[] args) {
        TouristAttractionApp app = new TouristAttractionApp();
        app.run();
    }
    
    public void run() {
        if (!DatabaseConfig.testConnection()) {
            System.out.println("Không thể kết nối database. Vui lòng kiểm tra cấu hình!");
            return;
        }
        
        System.out.println("Chào mừng đến với hệ thống quản lý điểm du lịch!");
        
        boolean running = true;
        while (running) {
            try {
                DisplayUtil.displayMainMenu();
                int choice = InputValidator.readInt("Nhập lựa chọn của bạn (1-6): ");
                
                switch (choice) {
                    case 1:
                        displayAllTouristAttractions();
                        break;
                    case 2:
                        addNewTouristAttraction();
                        break;
                    case 3:
                        updateTouristAttraction();
                        break;
                    case 4:
                        deleteTouristAttraction();
                        break;
                    case 5:
                        searchByCountryName();
                        break;
                    case 6:
                        running = exitApplication();
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1-6.");
                }
                
                if (running) {
                    InputValidator.readString("\nNhấn Enter để tiếp tục...");
                }
                
            } catch (Exception e) {
                DisplayUtil.displayErrorMessage("Lỗi: " + e.getMessage());
            }
        }
        
        cleanup();
    }
    
    private void displayAllTouristAttractions() {
        System.out.println("\nĐang tải danh sách điểm du lịch...");
        
        List<TouristAttraction> attractions = service.getAllTouristAttractions();
        
        if (attractions != null) {
            DisplayUtil.displayTouristAttractions(attractions);
        } else {
            DisplayUtil.displayErrorMessage("Không thể tải danh sách điểm du lịch!");
        }
    }
    
    private void addNewTouristAttraction() {
        System.out.println("\n=== THÊM MỚI ĐIỂM DU LỊCH ===");
        
        String placeName;
        do {
            placeName = InputValidator.readString("Nhập tên địa điểm: ");
        } while (!InputValidator.validateNotEmpty(placeName, "Tên địa điểm"));
        
        String provinceName;
        do {
            provinceName = InputValidator.readString("Nhập tên tỉnh thành: ");
        } while (!InputValidator.validateNotEmpty(provinceName, "Tên tỉnh thành"));
        
        String countryName;
        do {
            countryName = InputValidator.readString("Nhập tên quốc gia: ");
        } while (!InputValidator.validateNotEmpty(countryName, "Tên quốc gia"));
        
        String attractions;
        do {
            attractions = InputValidator.readString("Nhập các điểm tham quan: ");
        } while (!InputValidator.validateNotEmpty(attractions, "Các điểm tham quan"));
        
        double price;
        do {
            price = InputValidator.readDouble("Nhập giá vé: ");
        } while (!InputValidator.validatePositivePrice(price));
        
        String unitPrice;
        do {
            unitPrice = InputValidator.readString("Nhập đơn vị giá: ");
        } while (!InputValidator.validateNotEmpty(unitPrice, "Đơn vị giá"));
        
        TouristAttraction attraction = new TouristAttraction(
            placeName, provinceName, countryName, attractions, price, unitPrice
        );
        
        if (service.addTouristAttraction(attraction)) {
            DisplayUtil.displaySuccessMessage("Thêm điểm du lịch thành công!");
        } else {
            DisplayUtil.displayErrorMessage("Thêm điểm du lịch thất bại!");
        }
    }
    
    private void updateTouristAttraction() {
        System.out.println("\n=== CẬP NHẬT ĐIỂM DU LỊCH ===");
        
        int placeId = InputValidator.readInt("Nhập ID điểm du lịch cần cập nhật: ");
        
        TouristAttraction existingAttraction = service.getTouristAttractionById(placeId);
        if (existingAttraction == null) {
            DisplayUtil.displayErrorMessage("Không tìm thấy điểm du lịch với ID: " + placeId);
            return;
        }
        
        System.out.println("\nThông tin hiện tại:");
        DisplayUtil.displayTouristAttractionDetail(existingAttraction);
        
        System.out.println("\nNhập thông tin mới (Enter để giữ nguyên):");
        
        String placeName;
        do {
            placeName = InputValidator.readString("Tên địa điểm [" + existingAttraction.getPlaceName() + "]: ");
            if (placeName.trim().isEmpty()) {
                placeName = existingAttraction.getPlaceName();
                break;
            }
        } while (!InputValidator.validateNotEmpty(placeName, "Tên địa điểm"));
        
        String provinceName;
        do {
            provinceName = InputValidator.readString("Tên tỉnh thành [" + existingAttraction.getProvinceName() + "]: ");
            if (provinceName.trim().isEmpty()) {
                provinceName = existingAttraction.getProvinceName();
                break;
            }
        } while (!InputValidator.validateNotEmpty(provinceName, "Tên tỉnh thành"));
        
        String countryName;
        do {
            countryName = InputValidator.readString("Tên quốc gia [" + existingAttraction.getCountryName() + "]: ");
            if (countryName.trim().isEmpty()) {
                countryName = existingAttraction.getCountryName();
                break;
            }
        } while (!InputValidator.validateNotEmpty(countryName, "Tên quốc gia"));
        
        String attractions;
        do {
            attractions = InputValidator.readString("Các điểm tham quan [" + existingAttraction.getAttractions() + "]: ");
            if (attractions.trim().isEmpty()) {
                attractions = existingAttraction.getAttractions();
                break;
            }
        } while (!InputValidator.validateNotEmpty(attractions, "Các điểm tham quan"));
        
        String priceStr = InputValidator.readString("Giá vé [" + existingAttraction.getPrice() + "]: ");
        double price = existingAttraction.getPrice();
        if (!priceStr.trim().isEmpty()) {
            boolean validPrice = false;
            do {
                try {
                    price = Double.parseDouble(priceStr);
                    if (InputValidator.validatePositivePrice(price)) {
                        validPrice = true;
                    } else {
                        priceStr = InputValidator.readString("Nhập lại giá vé [" + existingAttraction.getPrice() + "]: ");
                    }
                } catch (NumberFormatException e) {
                    DisplayUtil.displayErrorMessage("Giá vé không hợp lệ!");
                    priceStr = InputValidator.readString("Nhập lại giá vé [" + existingAttraction.getPrice() + "]: ");
                }
            } while (!validPrice);
        }
        
        String unitPrice;
        do {
            unitPrice = InputValidator.readString("Đơn vị giá [" + existingAttraction.getUnitPrice() + "]: ");
            if (unitPrice.trim().isEmpty()) {
                unitPrice = existingAttraction.getUnitPrice();
                break;
            }
        } while (!InputValidator.validateNotEmpty(unitPrice, "Đơn vị giá"));
        
        TouristAttraction updatedAttraction = new TouristAttraction(
            placeId, placeName, provinceName, countryName, attractions, price, unitPrice
        );
        
        if (service.updateTouristAttraction(updatedAttraction)) {
            DisplayUtil.displaySuccessMessage("Cập nhật điểm du lịch thành công!");
        } else {
            DisplayUtil.displayErrorMessage("Cập nhật điểm du lịch thất bại!");
        }
    }
    
    private void deleteTouristAttraction() {
        System.out.println("\n=== XÓA ĐIỂM DU LỊCH ===");
        
        int placeId = InputValidator.readInt("Nhập ID điểm du lịch cần xóa: ");
        
        TouristAttraction attraction = service.getTouristAttractionById(placeId);
        if (attraction == null) {
            DisplayUtil.displayErrorMessage("Không tìm thấy điểm du lịch với ID: " + placeId);
            return;
        }
        
        System.out.println("\nThông tin điểm du lịch sẽ bị xóa:");
        DisplayUtil.displayTouristAttractionDetail(attraction);
        
        if (InputValidator.confirmAction("Bạn có chắc chắn muốn xóa điểm du lịch này?")) {
            if (service.deleteTouristAttraction(placeId)) {
                DisplayUtil.displaySuccessMessage("Xóa điểm du lịch thành công!");
            } else {
                DisplayUtil.displayErrorMessage("Xóa điểm du lịch thất bại!");
            }
        } else {
            System.out.println("Hủy bỏ thao tác xóa.");
        }
    }
    
    private void searchByCountryName() {
        System.out.println("\n=== TÌM KIẾM THEO TÊN QUỐC GIA ===");
        
        String countryName = InputValidator.readString("Nhập tên quốc gia cần tìm: ");
        
        System.out.println("\nĐang tìm kiếm...");
        List<TouristAttraction> attractions = service.searchByCountryName(countryName);
        
        if (attractions != null) {
            if (attractions.isEmpty()) {
                System.out.println("Không tìm thấy điểm du lịch nào với tên quốc gia: " + countryName);
            } else {
                System.out.println("Kết quả tìm kiếm cho: " + countryName);
                DisplayUtil.displayTouristAttractions(attractions);
            }
        } else {
            DisplayUtil.displayErrorMessage("Lỗi khi tìm kiếm!");
        }
    }
    
    private boolean exitApplication() {
        System.out.println("\n=== THOÁT ỨNG DỤNG ===");
        
        if (InputValidator.confirmAction("Bạn có chắc chắn muốn thoát?")) {
            System.out.println("Cảm ơn bạn đã sử dụng hệ thống quản lý điểm du lịch!");
            return false;
        } else {
            System.out.println("Tiếp tục sử dụng ứng dụng...");
            return true;
        }
    }
    
    private void cleanup() {
        try {
            DatabaseConfig.closeConnection();
            InputValidator.closeScanner();
        } catch (Exception e) {
            System.err.println("Lỗi khi dọn dẹp: " + e.getMessage());
        }
    }
}
