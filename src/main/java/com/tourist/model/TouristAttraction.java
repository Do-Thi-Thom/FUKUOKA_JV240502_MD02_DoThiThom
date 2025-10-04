package com.tourist.model;

public class TouristAttraction {
    
    private int placeId;
    private String placeName;
    private String provinceName;
    private String countryName;
    private String attractions;
    private double price;
    private String unitPrice;
    
    public TouristAttraction() {
    }
    
    public TouristAttraction(int placeId, String placeName, String provinceName, 
                           String countryName, String attractions, double price, String unitPrice) {
        this.placeId = placeId;
        this.placeName = placeName;
        this.provinceName = provinceName;
        this.countryName = countryName;
        this.attractions = attractions;
        this.price = price;
        this.unitPrice = unitPrice;
    }
    
    public TouristAttraction(String placeName, String provinceName, 
                           String countryName, String attractions, double price, String unitPrice) {
        this.placeName = placeName;
        this.provinceName = provinceName;
        this.countryName = countryName;
        this.attractions = attractions;
        this.price = price;
        this.unitPrice = unitPrice;
    }
    
    public int getPlaceId() {
        return placeId;
    }
    
    public void setPlaceId(int placeId) {
        this.placeId = placeId;
    }
    
    public String getPlaceName() {
        return placeName;
    }
    
    public void setPlaceName(String placeName) {
        this.placeName = placeName;
    }
    
    public String getProvinceName() {
        return provinceName;
    }
    
    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }
    
    public String getCountryName() {
        return countryName;
    }
    
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
    
    public String getAttractions() {
        return attractions;
    }
    
    public void setAttractions(String attractions) {
        this.attractions = attractions;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getUnitPrice() {
        return unitPrice;
    }
    
    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }
    
    @Override
    public String toString() {
        return String.format(
            "ID: %d | Tên: %s | Tỉnh: %s | Quốc gia: %s | Điểm tham quan: %s | Giá: %.2f %s",
            placeId, placeName, provinceName, countryName, attractions, price, unitPrice
        );
    }
    
    public String getDetailedInfo() {
        return String.format(
            "═══════════════════════════════════════════════════════════════\n" +
            "ID Địa điểm: %d\n" +
            "Tên địa điểm: %s\n" +
            "Tỉnh thành: %s\n" +
            "Quốc gia: %s\n" +
            "Các điểm tham quan: %s\n" +
            "Giá vé: %.2f %s\n" +
            "═══════════════════════════════════════════════════════════════",
            placeId, placeName, provinceName, countryName, attractions, price, unitPrice
        );
    }
}
