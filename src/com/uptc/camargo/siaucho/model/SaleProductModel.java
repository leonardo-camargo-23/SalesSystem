package com.uptc.camargo.siaucho.model;

/**
 * Representa una línea de producto dentro de una venta.
 *
 * Esta clase guarda la información del producto en el momento de la venta.
 *
 * Se usa para calcular subtotales y mostrar los detalles de cada ítem vendido.
 */
public class SaleProductModel {

    // Código del producto 
    private int productCode;

    // Nombre del producto en el momento de la venta 
    private String productName;

    // Precio de venta en el momento de la compra 
    private double unitPrice;

    // Cantidad vendida
    private int quantity;

    public SaleProductModel(int productCode, String productName, double unitPrice, int quantity) {
        this.productCode = productCode;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    /**
     * Constructor que crea una línea de venta basada en un producto.
     *
     * @param product  producto vendido en ese momento
     * @param quantity cantidad vendida
     */
    public SaleProductModel(ProductModel product, int quantity) {
        // Se guardan datos históricos del producto
        this.productCode = product.getCode();
        this.productName = product.getName();
        this.unitPrice = product.getSalePrice();
        this.quantity = quantity;
    }

    /**
     * Obtiene el código del producto.
     */
    public int getProductCode() {
        return productCode;
    }

    /**
     * Obtiene el nombre del producto.
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Obtiene el precio unitario en el momento de la venta.
     */
    public double getUnitPrice() {
        return unitPrice;
    }

    /**
     * Obtiene la cantidad vendida.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Modifica la cantidad vendida.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Calcula el subtotal de esta línea de venta.
     *
     * @return unitPrice × quantity
     */
    public double getSubtotal() {
        return unitPrice * quantity;
    }
    
}