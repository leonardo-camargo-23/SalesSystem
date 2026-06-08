package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class HomeDashboardModel {

    // Lista de productos con bajo stock
    private ArrayList<ProductModel> lowStockProducts;

    public HomeDashboardModel() {
        lowStockProducts = new ArrayList<>();
    }

    public ArrayList<ProductModel> getLowStockProducts() {
        return lowStockProducts;
    }

    public void setLowStockProducts(ArrayList<ProductModel> lowStockProducts) {
        this.lowStockProducts = lowStockProducts;
    }

}
