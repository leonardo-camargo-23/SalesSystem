package com.uptc.camargo.siaucho.model;

import java.time.LocalDate;

public class ProductModel {

    // IDENTIFICACIÓN //
    private int code;
    private String name;
    private String brand;

    // CATEGORÍA Y ESTADO //
    private int category;
    private String status;

    // PRECIOS //
    private double purchasePrice;
    private double salePrice;

    // FECHA //
    private LocalDate entryDate;
    
    // STOCK //
    private int currentStock;
    private int minimumStock;
    
    // IMAGEN //
    private String imagePath;
    
    // DESCRIPCIÓN //
    private String detailedDescription;

    public ProductModel() {
        
    }

    public ProductModel(int code, String name, String brand, int category, String status, double purchasePrice,
            double salePrice, LocalDate entryDate, int currentStock, int minimumStock, String imagePath,
            String detailedDescription) {
        this.code = code;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.status = status;
        this.purchasePrice = purchasePrice;
        this.salePrice = salePrice;
        this.entryDate = entryDate;
        this.currentStock = currentStock;
        this.minimumStock = minimumStock;
        this.imagePath = imagePath;
        this.detailedDescription = detailedDescription;
    }
    
    public boolean isLowStock() {
        return currentStock <= minimumStock;
    }

    // GETTERS Y SETTERS //

    public int getCode() {
        return code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getCategory() {
        return category;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getDetailedDescription() {
        return detailedDescription;
    }

    public void setDetailedDescription(String detailedDescription) {
        this.detailedDescription = detailedDescription;
    }

}
