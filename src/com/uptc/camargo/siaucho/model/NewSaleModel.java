package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

/**
 * Representa una venta realizada en el sistema.
 *
 * Contiene la información general de la factura, los productos vendidos y los
 * valores económicos asociados a la venta.
 */
public class NewSaleModel {
	
	/**
	 * método de pago en efectivo
	 */
	public static final String PAYMENT_CASH = "Efectivo";

	/**
	 * método de pago por transferencia
	 */
	public static final String PAYMENT_TRANSFER = "Transferencia";

    // Número único de la factura.
    private String invoiceNumber;

    // Fecha en la que se realizó la venta.
    private String date;

    // Nombre del cliente.
    private String customer;

    // Nombre del vendedor responsable de la venta.
    private String seller;

    // Lista de productos incluidos en la venta.
    private ArrayList<SaleProductModel> products;

    // Valor antes de impuestos y descuentos.
    private double subtotal;

    // Valor del IVA aplicado a la venta.
    private double iva;

    // Valor total descontado.
    private double discount;

    // Valor final a pagar.
    private double total;
    
    // Método de pago utilizado en la venta.
    private String paymentMethod;

    // Valor recibido del cliente (solo efectivo).
    private double amountReceived;

    // Cambio entregado al cliente (solo efectivo).
    private double change;

    /**
     * Constructor por defecto. Inicializa la lista de productos vacía.
     */
    public NewSaleModel() {
        products = new ArrayList<>();
    }

    // Getters y Setters //

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public ArrayList<SaleProductModel> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<SaleProductModel> products) {
        this.products = products;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmountReceived() {
        return amountReceived;
    }

    public void setAmountReceived(double amountReceived) {
        this.amountReceived = amountReceived;
    }

    public double getChange() {
        return change;
    }

    public void setChange(double change) {
        this.change = change;
    }

    /**
     * Calcula el total de productos vendidos en la venta.
     *
     * Suma la cantidad de cada producto dentro de la lista de productos.
     *
     * @return total de unidades vendidas
     */
    public int getTotalProducts() {
        int totalProducts = 0;
        for (SaleProductModel item : products) {
            totalProducts += item.getQuantity();
        }
        return totalProducts;
    }

    /**
     * Agrega un producto a la venta.
     *
     * @param product  producto a agregar
     * @param quantity cantidad vendida
     */
    public void addProduct(ProductModel product, int quantity) {
        products.add(new SaleProductModel(product, quantity));
    }
    
    /**
     * Agrega un producto a la venta
     *
     * En lugar de guardar un ProductModel completo, se guardan los datos históricos
     * del producto en el momento de la venta.
     *
     * @param productId código del producto
     * @param name      nombre del producto en ese momento
     * @param unitPrice precio unitario en el momento de la venta
     * @param quantity  cantidad vendida
     */
    public void addProductHistory(int productId, String name, double unitPrice, int quantity) {
        // Crea una línea de venta con datos históricos
        SaleProductModel item = new SaleProductModel(productId, name, unitPrice, quantity);
        // Agrega el producto a la lista de la venta
        products.add(item);
    }

}
