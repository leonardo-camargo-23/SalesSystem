package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class ProductManagementModel {

    // lista de productos en memoria //
    private ArrayList<ProductModel> products;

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
     * agrega un producto a la lista
     *
     * @param product producto a agregar
     */
    public void addProduct(ProductModel product) {
        products.add(product);
    }

    /**
     * elimina un producto de la lista
     *
     * @param product producto a eliminar
     * @return true si se eliminó correctamente, false si no existía
     */
    public boolean removeProduct(ProductModel product) {
        return products.remove(product);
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
     * Obtiene una lista con todos los productos que se encuentran en estado de
     * stock bajo según el criterio definido en cada producto.
     *
     * @return lista de productos con existencias bajas
     */
    public ArrayList<ProductModel> calculateLowStockProducts() {
        // Lista donde se almacenarán los productos con stock bajo
        ArrayList<ProductModel> productsLowStock = new ArrayList<>();
        // Recorre todos los productos registrados
        for (ProductModel product : products) {
            // Verifica si el producto tiene existencias bajas
            if (product.isLowStock()) {
                // Agrega el producto a la lista de resultados
                productsLowStock.add(product);
            }
        }
        // Retorna la lista de productos con stock bajo
        return productsLowStock;
    }

    /**
     * obtiene la cantidad de productos almacenados
     *
     * @return número de productos
     */
    public int size() {
        return products.size();
    }
    
    /**
     * obtiene el siguiente código disponible
     * para un nuevo producto
     *
     * busca el mayor código registrado en la lista
     * y retorna ese valor incrementado en una unidad
     *
     * @return siguiente código disponible
     */
	public int generateNextCode() {
		int maxCode = 0;
		for (ProductModel product : products) {
			if (product.getCode() > maxCode) {
				maxCode = product.getCode();
			}
		}
		return maxCode + 1;
	}

    /**
     * elimina todos los productos de la lista
     */
    public void clear() {
        products.clear();
    }

}
