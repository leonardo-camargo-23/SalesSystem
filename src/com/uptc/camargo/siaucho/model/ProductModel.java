package com.uptc.camargo.siaucho.model;

import java.time.LocalDate;

public class ProductModel {

	// Código único del producto.
	private int code;

	// Nombre del producto.
	private String name;

	// Marca del producto.
	private String brand;

	// Identificador de la categoría a la que pertenece.
	private int category;

	// Estado actual del producto (Activo o Inactivo).
	private String status;

	// Precio de compra del producto.
	private double purchasePrice;

	// Precio de venta del producto.
	private double salePrice;

	// Fecha de ingreso al inventario.
	private LocalDate entryDate;

	// Cantidad disponible en inventario.
	private int currentStock;

	// Cantidad mínima permitida antes de considerarse bajo stock.
	private int minimumStock;

	// Ruta de la imagen del producto.
	private String imagePath;

	// Descripción detallada del producto.
	private String detailedDescription;

	/**
	 * Constructor vacío.
	 */
	public ProductModel() {

	}

	/**
	 * Constructor completo.
	 *
	 * @param code                código del producto.
	 * @param name                nombre del producto.
	 * @param brand               marca.
	 * @param category            identificador de la categoría.
	 * @param status              estado del producto.
	 * @param purchasePrice       precio de compra.
	 * @param salePrice           precio de venta.
	 * @param entryDate           fecha de ingreso.
	 * @param currentStock        stock actual.
	 * @param minimumStock        stock mínimo.
	 * @param imagePath           ruta de la imagen.
	 * @param detailedDescription descripción detallada.
	 */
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

	/**
	 * Indica si el producto se encuentra con bajo stock.
	 *
	 * Un producto se considera con bajo stock cuando la cantidad disponible es
	 * menor o igual al stock mínimo configurado.
	 *
	 * @return true si el producto tiene bajo stock.
	 */
	public boolean isLowStock() {
		return currentStock <= minimumStock;
	}

	// GETTERS Y SETTERS //

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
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

	@Override
	public String toString() {
		return name;
	}

}
