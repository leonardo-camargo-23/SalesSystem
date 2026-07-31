package com.uptc.camargo.siaucho.model;

/**
 * Representa una línea de producto dentro de una venta.
 *
 * Esta clase conserva la información histórica del producto en el momento de la
 * venta, evitando que futuras modificaciones en el catálogo afecten el registro
 * de las ventas realizadas.
 */
public class SaleProductModel {

	// Código del producto vendido.
	private int productCode;

	// Nombre del producto en el momento de la venta.
	private String productName;

	// Precio unitario registrado al momento de la venta.
	private double unitPrice;

	// Cantidad de unidades vendidas.
	private int quantity;

	/**
	 * Construye una línea de venta utilizando información histórica del producto.
	 *
	 * @param productCode código del producto.
	 * @param productName nombre del producto.
	 * @param unitPrice   precio unitario registrado en la venta.
	 * @param quantity    cantidad vendida.
	 */
	public SaleProductModel(int productCode, String productName, double unitPrice, int quantity) {
		this.productCode = productCode;
		this.productName = productName;
		this.unitPrice = unitPrice;
		this.quantity = quantity;
	}

	/**
	 * Construye una línea de venta a partir de un producto del catálogo.
	 *
	 * Extrae la información necesaria del producto para conservar su estado en el
	 * momento de la venta, evitando depender de futuras modificaciones del
	 * catálogo.
	 *
	 * @param product  producto vendido.
	 * @param quantity cantidad vendida.
	 */
	public SaleProductModel(ProductModel product, int quantity) {
		this.productCode = product.getCode();
		this.productName = product.getName();
		this.unitPrice = product.getSalePrice();
		this.quantity = quantity;
	}

	/**
	 * Obtiene el código del producto.
	 *
	 * @return código del producto.
	 */
	public int getProductCode() {
		return productCode;
	}

	/**
	 * Establece el código del producto.
	 *
	 * @param productCode código del producto.
	 */
	public void setProductCode(int productCode) {
		this.productCode = productCode;
	}

	/**
	 * Obtiene el nombre del producto.
	 *
	 * @return nombre del producto.
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * Establece el nombre del producto.
	 *
	 * @param productName nombre del producto.
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * Obtiene el precio unitario del producto.
	 *
	 * @return precio unitario.
	 */
	public double getUnitPrice() {
		return unitPrice;
	}

	/**
	 * Establece el precio unitario del producto.
	 *
	 * @param unitPrice precio unitario.
	 */
	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	/**
	 * Obtiene la cantidad vendida.
	 *
	 * @return cantidad vendida.
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * Establece la cantidad vendida.
	 *
	 * @param quantity cantidad vendida.
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	/**
	 * Calcula el subtotal correspondiente a esta línea de venta.
	 *
	 * El subtotal se obtiene multiplicando el precio unitario por la cantidad
	 * vendida.
	 *
	 * @return subtotal de la línea de venta.
	 */
	public double getSubtotal() {
		return unitPrice * quantity;
	}

	/**
	 * Retorna una representación textual de la línea de venta.
	 *
	 * @return nombre del producto y cantidad vendida.
	 */
	@Override
	public String toString() {
		return productName + " x" + quantity;
	}

}