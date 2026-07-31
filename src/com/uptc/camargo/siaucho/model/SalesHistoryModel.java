package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

/**
 * Modelo del historial de ventas.
 *
 * Esta clase almacena las ventas que se encuentran cargadas en el historial y
 * proporciona métodos para obtener información de resumen calculada a partir de
 * dichas ventas.
 *
 * Los valores de resumen no se almacenan como atributos, sino que se calculan
 * dinámicamente cada vez que son solicitados. De esta forma se evita mantener
 * información duplicada y se garantiza que los datos siempre estén
 * sincronizados con la lista de ventas.
 */
public class SalesHistoryModel {

	/**
	 * Lista de ventas mostradas en el historial.
	 */
	private ArrayList<NewSaleModel> sales;

	/**
	 * Crea un nuevo modelo de historial de ventas.
	 */
	public SalesHistoryModel() {
		sales = new ArrayList<>();
	}

	/**
	 * Obtiene la cantidad total de ventas registradas.
	 *
	 * Cada venta representa una factura almacenada en el historial.
	 *
	 * @return número total de ventas.
	 */
	public int getTotalSales() {
		return sales.size();
	}

	/**
	 * Calcula el subtotal acumulado de todas las ventas.
	 *
	 * El subtotal corresponde a la suma de los subtotales individuales antes de
	 * aplicar descuentos.
	 *
	 * @return subtotal general.
	 */
	public double getSubtotal() {
		double total = 0;
		for (NewSaleModel sale : sales) {
			total += sale.getSubtotal();
		}
		return total;
	}

	/**
	 * Calcula el total de descuentos aplicados en todas las ventas.
	 *
	 * @return suma de todos los descuentos registrados.
	 */
	public double getTotalDiscounts() {
		double total = 0;
		for (NewSaleModel sale : sales) {
			total += sale.getDiscount();
		}
		return total;
	}

	/**
	 * Calcula el valor total vendido.
	 *
	 * Corresponde a la suma de los totales finales de todas las ventas registradas
	 * en el historial.
	 *
	 * @return total general vendido.
	 */
	public double getGrandTotal() {
		double total = 0;
		for (NewSaleModel sale : sales) {
			total += sale.getTotal();
		}
		return total;
	}

	/**
	 * Obtiene la lista de ventas cargadas en el historial.
	 *
	 * @return lista de ventas.
	 */
	public ArrayList<NewSaleModel> getSales() {
		return sales;
	}

	/**
	 * Reemplaza la lista de ventas del historial.
	 *
	 * Normalmente este método es utilizado cuando se recargan todas las ventas
	 * desde la base de datos.
	 *
	 * @param sales nueva lista de ventas.
	 */
	public void setSales(ArrayList<NewSaleModel> sales) {
		this.sales = sales;
	}

}