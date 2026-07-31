package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.SalesHistoryModel;
import com.uptc.camargo.siaucho.view.SalesHistoryView;

/**
 * Presenter encargado de coordinar la comunicación entre el modelo y la vista
 * del historial de ventas.
 *
 * Su responsabilidad consiste en obtener las ventas registradas, actualizar el
 * modelo y enviar la información necesaria a la vista para su visualización.
 */
public class SalesHistoryPresenter {

	/**
	 * Modelo que almacena las ventas del historial.
	 */
	private SalesHistoryModel model;

	/**
	 * Vista encargada de mostrar el historial de ventas.
	 */
	private SalesHistoryView view;

	/**
	 * Presenter responsable de administrar las ventas del sistema.
	 */
	private ManagementSalesPresenter presenter;

	/**
	 * Crea un nuevo presenter para el historial de ventas.
	 *
	 * @param model     modelo del historial.
	 * @param view      vista del historial.
	 * @param presenter presenter encargado de administrar las ventas.
	 */
	public SalesHistoryPresenter(SalesHistoryModel model, SalesHistoryView view, ManagementSalesPresenter presenter) {
		this.model = model;
		this.view = view;
		this.presenter = presenter;
		loadSalesHistory();
	}

	/**
	 * Carga el historial de ventas.
	 *
	 * Obtiene todas las ventas registradas desde el módulo de ventas, las almacena
	 * en el modelo y posteriormente actualiza la información mostrada en la vista.
	 */
	public void loadSalesHistory() {

		// Obtener todas las ventas registradas.
		ArrayList<NewSaleModel> sales = presenter.getAllSales();

		// Actualizar el modelo.
		model.setSales(sales);

		// Cargar las ventas en la tabla.
		view.loadTable(sales);

		// Actualizar el resumen del historial.
		view.setTotalSales(model.getTotalSales());
		view.setSubtotal(model.getSubtotal());
		view.setDiscounts(model.getTotalDiscounts());
		view.setGrandTotal(model.getGrandTotal());
	}

	/**
	 * Abre el detalle de la venta seleccionada.
	 *
	 * Este método es invocado cuando el usuario hace doble clic sobre una fila del
	 * historial de ventas.
	 *
	 * @param rowIndex índice de la fila seleccionada.
	 */
	public void onSaleDoubleClick(int rowIndex) {

		// Obtener la venta seleccionada.
		NewSaleModel sale = model.getSales().get(rowIndex);

		// Mostrar el detalle de la venta.
		presenter.openSaleView(sale);
	}

}
