package com.uptc.camargo.siaucho.presenter;

import java.sql.SQLException;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.dao.SaleDAO;
import com.uptc.camargo.siaucho.model.ManagementSalesModel;
import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.model.SaleProductModel;
import com.uptc.camargo.siaucho.view.NewSaleView;

/**
 * Presenter encargado de coordinar la administración de las ventas del sistema.
 *
 * Actúa como intermediario entre la vista, el modelo de ventas y la base de
 * datos. Además, mantiene sincronizado el inventario de productos cuando se
 * registra una nueva venta.
 */
public class ManagementSalesPresenter {

	/**
	 * Modelo que administra las ventas cargadas en memoria.
	 */
	private ManagementSalesModel model;

	/**
	 * Modelo que contiene el inventario de productos.
	 */
	private ProductManagementModel productManagementModel;

	/**
	 * Presenter encargado de la gestión de productos.
	 *
	 * Se utiliza para actualizar el inventario después de registrar una venta.
	 */
	private ProductManagementPresenter presenter;

	/**
	 * Objeto encargado de la persistencia de las ventas.
	 */
	private SaleDAO saleDAO;

	/**
	 * Crea un nuevo presenter para la administración de ventas.
	 *
	 * Inicializa el acceso a la base de datos y carga todas las ventas registradas
	 * en memoria.
	 *
	 * @param model                  modelo de ventas
	 * @param productManagementModel modelo de productos
	 * @param presenter              presenter de productos
	 */
	public ManagementSalesPresenter(ManagementSalesModel model, ProductManagementModel productManagementModel,
			ProductManagementPresenter presenter) {

		// Guardar referencias
		this.model = model;
		this.productManagementModel = productManagementModel;
		this.presenter = presenter;

		// Inicializar acceso a la base de datos
		saleDAO = new SaleDAO();

		// Cargar todas las ventas registradas
		loadSales();
	}

	/**
	 * Obtiene el siguiente número de factura disponible.
	 *
	 * El consecutivo se calcula consultando la última venta registrada en la base
	 * de datos.
	 *
	 * @return siguiente número de factura disponible
	 */
	public String generateInvoiceNumber() {
	    try {
	        return saleDAO.generateInvoiceNumber();
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return "FAC-000001";
	    }
	}

	/**
	 * Registra una nueva venta en el sistema.
	 *
	 * La operación realiza las siguientes acciones:
	 * <ul>
	 * <li>Guarda la venta junto con sus detalles en la base de datos.</li>
	 * <li>Actualiza el inventario durante el proceso de almacenamiento.</li>
	 * <li>Recarga los productos en memoria para mantener sincronizadas las
	 * vistas.</li>
	 * <li>Recarga las ventas registradas.</li>
	 * </ul>
	 *
	 * @param sale venta que será registrada.
	 */
	public void addSale(NewSaleModel sale) {
		try {
			// Registrar la venta y actualizar el inventario
			saleDAO.insert(sale);

			// Sincronizar el inventario cargado en memoria
			presenter.loadProducts();

			// Recargar las ventas almacenadas
			loadSales();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Carga todas las ventas registradas en la base de datos.
	 *
	 * Las ventas recuperadas son almacenadas en el modelo para que puedan ser
	 * utilizadas por las diferentes vistas del sistema.
	 *
	 * @return lista de ventas cargadas
	 */
	public ArrayList<NewSaleModel> loadSales() {
		try {
			// Obtener todas las ventas almacenadas
			model.setSales(saleDAO.findAll());
		} catch (SQLException e) {
			e.printStackTrace();
			// En caso de error se inicializa una lista vacía
			model.setSales(new ArrayList<>());
		}
		return model.getSales();
	}

	/**
	 * Obtiene todas las ventas cargadas en memoria.
	 *
	 * @return lista de ventas registradas
	 */
	public ArrayList<NewSaleModel> getAllSales() {
		return model.getSales();
	}
	
	/**
	 * Abre la vista de detalle de una venta en modo de solo lectura.
	 *
	 * Muestra toda la información histórica de una venta previamente registrada,
	 * incluyendo los datos generales, los productos vendidos, los totales y el
	 * método de pago. La información mostrada corresponde a la almacenada en la
	 * base de datos, por lo que no depende del estado actual del inventario.
	 *
	 * @param sale venta que se mostrará en la interfaz.
	 */
	public void openSaleView(NewSaleModel sale) {

		// =========================================================
		// CREACIÓN DE LA VISTA
		// =========================================================

		// Crea la ventana que mostrará el detalle de la venta
		NewSaleView view = new NewSaleView();

		// Indica que la vista se encuentra cargando información para evitar la
		// ejecución de eventos durante la inicialización.
		view.setLoading(true);

		// =========================================================
		// INFORMACIÓN GENERAL DE LA VENTA
		// =========================================================

		// Carga los datos principales de la factura.
		view.setInvoiceNumber(sale.getInvoiceNumber());
		view.setDate(sale.getDate().toString());
		view.setSeller(sale.getSeller());
		view.setCustumerField(sale.getCustomer());

		// =========================================================
		// PRODUCTOS VENDIDOS
		// =========================================================

		// Agrega cada producto registrado en la venta.
		for (SaleProductModel item : sale.getProducts()) {
			view.addProductRow(item.getProductName(), item.getQuantity(), item.getUnitPrice(), item.getSubtotal());
		}

		// =========================================================
		// RESUMEN ECONÓMICO
		// =========================================================

		// Carga los valores económicos de la venta.
		view.setSubtotal(sale.getSubtotal());
		view.setIva(sale.getIva());
		view.setDiscount(sale.getDiscount());
		view.setTotal(sale.getTotal());

		// =========================================================
		// MÉTODO DE PAGO
		// =========================================================

		// Muestra el método de pago y la información correspondiente.
		view.setPaymentMethod(sale.getPaymentMethod().toString());
		view.setAmountReceived(sale.getAmountReceived());
		view.setChange(sale.getChange());

		// =========================================================
		// MODO DE VISUALIZACIÓN
		// =========================================================

		// Deshabilita la edición de los controles para mostrar la venta
		// únicamente como consulta.
		view.setViewOnlyMode();

		// Finaliza la carga de datos de la interfaz.
		view.setLoading(false);

		// Muestra la ventana al usuario.
		view.setVisible(true);
	}
	
}
