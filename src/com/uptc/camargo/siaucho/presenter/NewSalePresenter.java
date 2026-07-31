package com.uptc.camargo.siaucho.presenter;

import java.time.LocalDate;

import com.uptc.camargo.siaucho.enums.PaymentMethod;
import com.uptc.camargo.siaucho.enums.ProductStatus;
import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.model.SaleProductModel;
import com.uptc.camargo.siaucho.session.Session;
import com.uptc.camargo.siaucho.view.AddProductDialog;
import com.uptc.camargo.siaucho.view.NewSaleView;

/**
 * Presenter encargado de coordinar el proceso de creación y registro de una
 * nueva venta.
 *
 * Actúa como intermediario entre la vista, el modelo de la venta, el inventario
 * de productos y el presenter encargado de administrar las ventas registradas.
 *
 * Sus principales responsabilidades son:
 * <ul>
 * <li>Inicializar la información básica de una nueva venta.</li>
 * <li>Cargar los productos disponibles para la venta.</li>
 * <li>Agregar productos a la factura.</li>
 * <li>Calcular los valores económicos de la venta.</li>
 * <li>Registrar la venta en el sistema.</li>
 * </ul>
 */
public class NewSalePresenter {

	/**
	 * Presenter encargado de administrar las ventas registradas.
	 */
	private ManagementSalesPresenter presenter;

	/**
	 * Modelo que administra el inventario de productos.
	 */
	private ProductManagementModel productManagementModel;

	/**
	 * Modelo que representa la venta actual.
	 */
	private NewSaleModel model;

	/**
	 * Vista asociada al formulario de nueva venta.
	 */
	private NewSaleView view;

	/**
	 * Crea un nuevo presenter para el registro de ventas.
	 *
	 * Inicializa las referencias necesarias y configura la información básica de la
	 * venta antes de que el usuario empiece a agregar productos.
	 *
	 * @param productManagementModel modelo que administra el inventario.
	 * @param model                  modelo de la venta actual.
	 * @param view                   vista asociada al formulario.
	 * @param presenter              presenter encargado de administrar las ventas.
	 */
	public NewSalePresenter(ProductManagementModel productManagementModel, NewSaleModel model, NewSaleView view,
			ManagementSalesPresenter presenter) {

		// Guardar referencias
		this.productManagementModel = productManagementModel;
		this.model = model;
		this.view = view;
		this.presenter = presenter;

		// Inicializar la información de la venta
		initializeSale();
	}

	/**
	 * Inicializa la información básica de una nueva venta.
	 *
	 * Establece automáticamente:
	 * <ul>
	 * <li>La fecha actual.</li>
	 * <li>El siguiente número de factura disponible.</li>
	 * <li>El usuario autenticado como vendedor.</li>
	 * </ul>
	 */
	private void initializeSale() {

		LocalDate currentDate = LocalDate.now();

		view.setDate(currentDate.toString());
		view.setInvoiceNumber(generateInvoiceNumber());
		view.setSeller(Session.getCurrentUser().getUserName());
	}

	/**
	 * Obtiene el siguiente número de factura disponible.
	 *
	 * @return número de factura generado.
	 */
	private String generateInvoiceNumber() {
		return presenter.generateInvoiceNumber();
	}

	/**
	 * Carga todos los productos disponibles para la venta.
	 *
	 * Solo se muestran aquellos productos que:
	 * <ul>
	 * <li>Se encuentran activos.</li>
	 * <li>Tienen al menos una unidad disponible en inventario.</li>
	 * </ul>
	 *
	 * Cada producto es agregado al diálogo de selección para que el usuario pueda
	 * incorporarlo a la venta.
	 *
	 * @param dialog diálogo utilizado para seleccionar productos.
	 */
	public void loadProducts(AddProductDialog dialog) {
		// Recorrer todos los productos del inventario
		for (ProductModel product : productManagementModel.getProducts()) {
			// Mostrar únicamente productos activos y con existencias
			if (product.getStatus().equals(ProductStatus.ACTIVE.getValue()) && product.getCurrentStock() > 0) {
				dialog.addProductRow(product.getCode(), product.getName(), product.getSalePrice(),
						product.getCurrentStock());
			}
		}
	}

	/**
	 * Agrega un producto a la venta actual.
	 *
	 * Antes de incorporarlo se valida que:
	 * <ul>
	 * <li>El producto exista.</li>
	 * <li>La cantidad solicitada no supere el inventario disponible.</li>
	 * </ul>
	 *
	 * Si todas las validaciones son correctas, el producto se agrega al modelo de
	 * la venta, se actualiza la tabla de la vista y se recalculan los valores
	 * económicos.
	 *
	 * @param productId código del producto.
	 * @param quantity  cantidad que será agregada.
	 */
	public void addProductToSale(int productId, int quantity) {
		// Buscar el producto dentro del inventario
		ProductModel product = productManagementModel.getProductByCode(productId);
		// Verificar que exista
		if (product == null) {
			view.showMessage("Producto no encontrado.");
			return;
		}
		// Calcular cuántas unidades del producto ya fueron agregadas
		int quantityAlreadyAdded = getQuantityInSale(productId);
		// Validar disponibilidad
		if (quantityAlreadyAdded + quantity > product.getCurrentStock()) {
			int available = product.getCurrentStock() - quantityAlreadyAdded;
			view.showMessage("Stock insuficiente. Solo quedan " + available + " unidades disponibles.");
			return;
		}
		// Agregar el producto al modelo de la venta
		model.addProduct(product, quantity);
		// Mostrar el producto en la tabla
		view.addProductRow(product.getName(), quantity, product.getSalePrice(), product.getSalePrice() * quantity);
		// Actualizar los valores de la venta
		updateTotals();
		// Recalcular el cambio
		calculateChange();
	}

	/**
	 * Obtiene la cantidad total de unidades de un producto que ya fueron agregadas
	 * a la venta actual.
	 *
	 * Este método permite validar que la suma de las cantidades agregadas no supere
	 * el inventario disponible.
	 *
	 * @param productId código del producto.
	 * @return cantidad acumulada del producto dentro de la venta.
	 */
	private int getQuantityInSale(int productId) {
		int total = 0;
		// Recorrer todos los productos incluidos en la venta
		for (SaleProductModel item : model.getProducts()) {
			// Acumular únicamente las unidades del producto solicitado
			if (item.getProductCode() == productId) {
				total += item.getQuantity();
			}
		}
		return total;
	}
	
	/**
	 * Recalcula los valores económicos de la venta.
	 *
	 * Calcula el subtotal sumando los subtotales de cada producto agregado a la
	 * venta. Posteriormente aplica el descuento, calcula el IVA y obtiene el total
	 * final de la factura.
	 *
	 * Una vez realizados los cálculos, tanto el modelo como la vista son
	 * actualizados para mantener la información sincronizada.
	 */
	public void updateTotals() {
		double subtotal = 0;
		// Calcular el subtotal de la venta
		for (SaleProductModel item : model.getProducts()) {
			subtotal += item.getSubtotal();
		}
		// Obtener el descuento aplicado
		double discount = view.getDiscount();
		// IVA (pendiente de implementación)
		double iva = 0;
		// Calcular el total
		double total = subtotal - discount + iva;
		// Evitar valores negativos
		if (total < 0) {
			total = 0;
		}

		model.setSubtotal(subtotal);
		model.setDiscount(discount);
		model.setIva(iva);
		model.setTotal(total);

		view.setSubtotal(subtotal);
		view.setDiscount(discount);
		view.setIva(iva);
		view.setTotal(total);
	}

	/**
	 * Procesa y registra la venta actual.
	 *
	 * Completa la información del modelo utilizando los datos ingresados por el
	 * usuario, valida el método de pago y finalmente delega el registro de la venta
	 * al presenter encargado de administrarlas.
	 *
	 * @param customer      nombre del cliente.
	 * @param paymentMethod método de pago seleccionado.
	 */
	public void generateSale(String customer, PaymentMethod paymentMethod) {

		// Guardar el método de pago seleccionado
		model.setPaymentMethod(paymentMethod);
		double total = model.getTotal();
		
		// =========================================================
		// VALIDAR PAGO EN EFECTIVO
		// =========================================================

		if (paymentMethod == PaymentMethod.CASH) {
			double amountReceived = view.getAmountReceived();
			if (amountReceived < total) {
				view.showMessage("El valor recibido es menor al total de la venta.");
				return;
			}
			model.setAmountReceived(amountReceived);
			model.setChange(amountReceived - total);
		} else {
			// En otros métodos de pago no existe cambio
			model.setAmountReceived(total);
			model.setChange(0);
		}
		
		// =========================================================
		// COMPLETAR INFORMACIÓN DE LA VENTA
		// =========================================================

		model.setCustomer(customer);
		model.setInvoiceNumber(view.getInvoiceNumber());
		model.setSeller(view.getSeller());
		model.setDate(LocalDate.parse(view.getDate()));

		// =========================================================
		// REGISTRAR LA VENTA
		// =========================================================

		try {
			presenter.addSale(model);
			view.showMessage("Venta registrada correctamente.");
			view.dispose();
		} catch (Exception e) {
			view.showMessage("Error al registrar la venta.");
			e.printStackTrace();
		}
	}

	/**
	 * Calcula el cambio que debe entregarse al cliente.
	 *
	 * Si el valor recibido es inferior al total de la venta, se muestra cero para
	 * evitar valores negativos en la interfaz.
	 */
	public void calculateChange() {
		double amountReceived = view.getAmountReceived();
		double change = amountReceived - model.getTotal();
		view.setChange(Math.max(change, 0));
	}
	
}