package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class ProductManagementModel {

	// Lista de productos cargados en memoria.
	private ArrayList<ProductModel> products;

	/**
	 * Inicializa el modelo de gestión de productos.
	 */
	public ProductManagementModel() {
		this.products = new ArrayList<>();
	}

	/**
	 * obtiene la lista de productos
	 *
	 * @return lista actual de productos
	 */
	public ArrayList<ProductModel> getProducts() {
		return products;
	}

	/**
	 * reemplaza la lista de productos
	 *
	 * @param products nueva lista de productos
	 */
	public void setProducts(ArrayList<ProductModel> products) {
		this.products = products;
	}

	/**
	 * busca un producto por su código
	 *
	 * @param code código del producto
	 * @return producto encontrado o null si no existe
	 */
	public ProductModel getProductByCode(int code) {
		for (ProductModel product : products) {
			if (product.getCode() == code) {
				return product;
			}
		}
		return null;
	}

	/**
	 * Obtiene los productos cuyo stock actual es menor o igual al stock mínimo.
	 *
	 * @return lista de productos con bajo stock.
	 */
	public ArrayList<ProductModel> calculateLowStockProducts() {
		ArrayList<ProductModel> lowStockProducts = new ArrayList<>();
		for (ProductModel product : products) {
			if (product.isLowStock()) {
				lowStockProducts.add(product);
			}
		}
		return lowStockProducts;
	}

	/**
	 * Verifica si ya existe un producto con el código indicado.
	 *
	 * @param code código a buscar.
	 * @return true si existe un producto con ese código.
	 */
	public boolean existsByCode(int code) {
		return getProductByCode(code) != null;
	}

	/**
	 * obtiene la cantidad de productos almacenados
	 *
	 * @return número de productos
	 */
	public int size() {
		return products.size();
	}

}
