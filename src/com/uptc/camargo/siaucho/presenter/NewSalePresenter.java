package com.uptc.camargo.siaucho.presenter;

import java.time.LocalDate;

import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.model.SaleProductModel;
import com.uptc.camargo.siaucho.session.Session;
import com.uptc.camargo.siaucho.view.AddProductDialog;
import com.uptc.camargo.siaucho.view.NewSaleView;

/**
 * Presenter encargado de coordinar la lógica de creación y registro de nuevas
 * ventas.
 *
 * Se comunica con: 
 * - La vista (NewSaleView) 
 * - El modelo de la venta (NewSaleModel) 
 * - El modelo de productos (ProductManagementModel) 
 * - El gestor XML de ventas (SaleXmlManager)
 */
public class NewSalePresenter {
    
    ManagementSalesPresenter presenter;
    
    // Modelo que contiene todos los productos del sistema.
    private ProductManagementModel productManagementModel;
    
    // Modelo de la venta actual.
    private NewSaleModel model;

    // Vista asociada a la venta.
    private NewSaleView view;

    /**
     * Constructor del presenter.
     *
     * @param productManagementModel modelo de productos
     * @param model                  modelo de la venta
     * @param view                   vista de la venta
     */
    public NewSalePresenter(ProductManagementModel productManagementModel, NewSaleModel model, NewSaleView view, ManagementSalesPresenter presenter) {
        this.productManagementModel = productManagementModel;
        this.model = model;
        this.view = view;
        this.presenter = presenter;
        initializeSale();
    }

    /**
     * Inicializa los datos básicos de la venta: fecha, número de factura y
     * vendedor.
     */
    private void initializeSale() {
        LocalDate currentDate = LocalDate.now();
        view.setDate(currentDate.toString());
        view.setInvoiceNumber(generateInvoiceNumber());
        view.setSeller(Session.getCurrentUser().getUserName());
    }

    /**
     * Genera el número de factura.
     *
     * @return número de factura generado
     */
    private String generateInvoiceNumber() {
        return presenter.generateInvoiceNumber();
    }

    /**
     * Carga todos los productos activos dentro del diálogo de selección.
     *
     * @param dialog ventana de selección de productos
     */
    public void loadProducts(AddProductDialog dialog) {
        for (ProductModel product : productManagementModel.getProducts()) {
            if ("Activo".equalsIgnoreCase(product.getStatus()) && product.getCurrentStock() > 0) {
                dialog.addProductRow(
                        product.getCode(),
                        product.getName(),
                        product.getSalePrice(),
                        product.getCurrentStock()
                );
            }
        }
    }

	/**
	 * agrega un producto a la venta actual
	 *
	 * @param productId código del producto
	 * @param quantity  cantidad seleccionada
	 */
	public void addProductToSale(int productId, int quantity) {
		ProductModel product = productManagementModel.getProductByCode(productId);
		if (product == null) {
			view.showMessage("Producto no encontrado");
			return;
		}
		int quantityAlreadyAdded = getQuantityInSale(productId);
		if (quantityAlreadyAdded + quantity > product.getCurrentStock()) {
			int available = product.getCurrentStock() - quantityAlreadyAdded;
			view.showMessage("Stock insuficiente. Solo quedan " + available + " unidades disponibles.");
			return;
		}
		model.addProduct(product, quantity);
		view.addProductRow(product.getName(), quantity, product.getSalePrice(), product.getSalePrice() * quantity);
		updateTotals();
		calculateChange();
	}
    
	/**
	 * obtiene la cantidad de unidades de un producto que ya fueron agregadas a la
	 * venta actual
	 *
	 * @param productId código del producto
	 * @return cantidad acumulada en la venta
	 */
	private int getQuantityInSale(int productId) {
		int total = 0;
		for (SaleProductModel item : model.getProducts()) {
			if (item.getProductCode() == productId) {
				total += item.getQuantity();
			}
		}
		return total;
	}

	/**
	 * Recalcula los valores económicos de la venta: subtotal, descuento, IVA y total.
	 *
	 * Además actualiza tanto el modelo como la vista.
	 */
	public void updateTotals() {
		double subtotal = 0;
		for (SaleProductModel item : model.getProducts()) {
			subtotal += item.getSubtotal();
		}
		// Descuento (por ahora viene del modelo o vista)
		double discount = view.getDiscount();
		// IVA (por ahora deshabilitado)
		double iva = 0;
		// Total final
		double total = subtotal - discount + iva;
		// Evitar valores negativos
		if (total < 0) {
			total = 0;
		}
		// Modelo
		model.setSubtotal(subtotal);
		model.setDiscount(discount);
		model.setIva(iva);
		model.setTotal(total);
		// Vista
		view.setSubtotal(subtotal);
		view.setIva(iva);
		view.setTotal(total);
	}

	/**
	 * Procesa y registra la venta actual.
	 *
	 * Completa la información faltante, guarda la venta en el XML y notifica el
	 * resultado al usuario.
	 *
	 * @param customer      nombre del cliente
	 * @param paymentMethod método de pago seleccionado
	 */
	public void generateSale(String customer, String paymentMethod) {
		model.setPaymentMethod(paymentMethod);
		double total = model.getTotal();
		if (paymentMethod.equals(NewSaleModel.PAYMENT_CASH)) {
			double amountReceived = view.getAmountReceived();
			if (amountReceived < total) {
				view.showMessage("El valor recibido es menor al total de la venta");
				return;
			}
			model.setAmountReceived(amountReceived);
			model.setChange(amountReceived - total);
		} else {
			// TRANSFERENCIA (o cualquier otro método no efectivo)
			model.setAmountReceived(total);
			model.setChange(0);
		}
		model.setCustomer(customer);
		model.setInvoiceNumber(view.getInvoiceNumber());
		model.setSeller(view.getSeller());
		model.setDate(view.getDate());
		try {
			presenter.addSale(model);
			view.showMessage("Venta registrada correctamente");
			view.dispose();
		} catch (Exception e) {
			view.showMessage("Error al registrar la venta");
			e.printStackTrace();
		}
	}
	
	/**
	 * calcula y actualiza el cambio mostrado
	 */
	public void calculateChange() {
		double amountReceived = view.getAmountReceived();
		double change = amountReceived - model.getTotal();
		view.setChange(Math.max(change, 0));
	}
    
}