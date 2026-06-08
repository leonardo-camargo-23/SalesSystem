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
     * Agrega un producto a la venta actual.
     *
     * @param productId código del producto
     * @param quantity  cantidad seleccionada
     */
    public void addProductToSale(int productId, int quantity) {
        ProductModel product = productManagementModel.getProductByCode(productId);
        model.addProduct(product, quantity);
        view.addProductRow(product.getName(), quantity, product.getSalePrice(), product.getSalePrice() * quantity);
        updateTotals();
    }

    /**
     * Recalcula los valores económicos de la venta: subtotal, IVA y total.
     *
     * Además actualiza tanto el modelo como la vista.
     */
    private void updateTotals() {
        double subtotal = 0;
        for (SaleProductModel item : model.getProducts()) {
            subtotal += item.getSubtotal();
        }
        double iva = subtotal * 0.19;
        double total = subtotal + iva;

        model.setSubtotal(subtotal);
        model.setIva(iva);
        model.setTotal(total);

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
     * @param customer nombre del cliente
     */
    public void generateSale(String customer) {
        model.setCustomer(customer);
        model.setInvoiceNumber(view.getInvoiceNumber());
        model.setSeller(view.getSeller());
        model.setDate(view.getDate());
        model.setDiscount(0);
        try {
            presenter.addSale(model);
            view.showMessage("Venta registrada correctamente");
            view.dispose();
        } catch (Exception e) {
            view.showMessage("Error al registrar la venta");
            e.printStackTrace();
        }
    }
    
}