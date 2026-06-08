package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

/**
 * Modelo de estado de la vista de historial de ventas.
 *
 * Guarda la información que se está mostrando en pantalla.
 */
public class SalesHistoryModel {

    // LISTA DE VENTAS MOSTRADAS //

    private ArrayList<NewSaleModel> sales;

    // RESUMEN //

    // Total de ventas realizadas
    private int totalSales;

    // Suma de subtotales
    private double subtotal;

    // Suma de descuentos
    private double totalDiscounts;

    // Suma de totales finales
    private double grandTotal;

    /**
     * Constructor
     */
    public SalesHistoryModel() {
        sales = new ArrayList<>();
    }

    /**
     * Calcula el total de ventas (cantidad de facturas).
     *
     * @return número de ventas registradas
     */
    public int calculateTotalSales() {
        return sales.size();
    }

    /**
     * Calcula la suma total de subtotales de todas las ventas.
     *
     * @return subtotal general
     */
    public double calculateSubtotal() {
        double total = 0;
        for (NewSaleModel sale : sales) {
            total += sale.getSubtotal();
        }
        return total;
    }

    /**
     * Calcula la suma total de descuentos de todas las ventas.
     *
     * @return total de descuentos
     */
    public double calculateTotalDiscounts() {
        double total = 0;
        for (NewSaleModel sale : sales) {
            total += sale.getDiscount();
        }
        return total;
    }

    /**
     * Calcula la suma total final de todas las ventas.
     *
     * @return total general
     */
    public double calculateGrandTotal() {
        double total = 0;
        for (NewSaleModel sale : sales) {
            total += sale.getTotal();
        }
        return total;
    }

    // GETTERS Y SETTERS //

    public ArrayList<NewSaleModel> getSales() {
        return sales;
    }

    public void setSales(ArrayList<NewSaleModel> sales) {
        this.sales = sales;
    }

    public int getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(int totalSales) {
        this.totalSales = totalSales;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getTotalDiscounts() {
        return totalDiscounts;
    }

    public void setTotalDiscounts(double totalDiscounts) {
        this.totalDiscounts = totalDiscounts;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(double grandTotal) {
        this.grandTotal = grandTotal;
    }

}
