package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

/**
 * Modelo encargado de administrar las ventas cargadas en memoria.
 *
 * Mantiene la colección de ventas disponible durante la ejecución de la
 * aplicación y proporciona operaciones básicas para consultarlas y
 * administrarlas.
 */
public class ManagementSalesModel {

	/**
	 * Lista de ventas cargadas en memoria.
	 */
	private ArrayList<NewSaleModel> sales;

	/**
	 * Crea un nuevo modelo de gestión de ventas.
	 *
	 * Inicializa la lista de ventas vacía.
	 */
	public ManagementSalesModel() {
		sales = new ArrayList<>();
	}

	/**
	 * Agrega una venta a la colección.
	 *
	 * @param sale venta que se desea agregar.
	 */
	public void addSale(NewSaleModel sale) {
		sales.add(sale);
	}

	/**
	 * Obtiene todas las ventas cargadas en memoria.
	 *
	 * @return lista de ventas.
	 */
	public ArrayList<NewSaleModel> getSales() {
		return sales;
	}

	/**
	 * Reemplaza completamente la colección de ventas.
	 *
	 * Se utiliza principalmente después de cargar la información desde la base de
	 * datos.
	 *
	 * @param sales nueva lista de ventas.
	 */
	public void setSales(ArrayList<NewSaleModel> sales) {
		this.sales = sales;
	}

	/**
	 * Obtiene la cantidad total de ventas cargadas.
	 *
	 * @return número de ventas registradas.
	 */
	public int getTotalSales() {
		return sales.size();
	}

}