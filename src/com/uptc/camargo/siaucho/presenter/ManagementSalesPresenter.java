package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.ManagementSalesModel;
import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.model.SaleProductModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.SaleXmlManager;
import com.uptc.camargo.siaucho.view.NewSaleView;

public class ManagementSalesPresenter {
    
    // Modelo que contiene todos los productos del sistema.
    private ProductManagementModel productManagementModel; 
    private ProductManagementPresenter presenter;
    private ManagementSalesModel model;
    private SaleXmlManager manager;

    public ManagementSalesPresenter(ManagementSalesModel model, ProductManagementModel productManagementModel, ProductManagementPresenter presenter) {
        this.productManagementModel = productManagementModel;
        this.presenter = presenter;
        this.model = model;
        manager = new SaleXmlManager();
        this.loadSalesFromXml();
    }
    
    /**
     * Genera el número de factura basado en la última venta registrada.
     *
     * @return nuevo número de factura
     */
    public String generateInvoiceNumber() {
        return model.generateNextInvoiceNumber();
    }
    
    /**
     * Agrega una venta al modelo y actualiza inventario.
     *
     * @param sale venta a registrar
     */
    public void addSale(NewSaleModel sale) {
        // Actualizar stock de productos
        updateProductsStock(sale);
        // Registrar venta
        model.addSale(sale);
        // Guardar ventas
        try {
            manager.saveFile(model.getSales());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Descuenta del inventario la cantidad de productos vendidos en una venta
     * procesada.
     *
     * Recorre todos los productos de la venta, busca cada uno en el inventario
     * general usando su código y actualiza el stock restando la cantidad vendida.
     *
     * @param sale venta ya procesada cuyos productos serán descontados del
     *             inventario
     */
    private void updateProductsStock(NewSaleModel sale) {
        // Recorre cada producto vendido en la venta
        for (SaleProductModel item : sale.getProducts()) {
            // Busca el producto en el inventario usando su código
            ProductModel product = productManagementModel.getProductByCode(item.getProductCode());
            // Si el producto existe en inventario, se actualiza el stock
            if (product != null) {
                // Resta la cantidad vendida al stock actual
                product.setCurrentStock(product.getCurrentStock() - item.getQuantity());
                // Guarda los cambios en el inventario
                presenter.saveChanges(product);
            }
        }
    }
   
    /**
     * Carga todas las ventas desde el XML hacia el modelo.
     *
     * @return lista de ventas cargadas
     */
    public ArrayList<NewSaleModel> loadSalesFromXml() {
        ArrayList<NewSaleModel> sales = new ArrayList<>();
        try {
            sales = manager.readFile();
        } catch (Exception e) {
            e.printStackTrace();
            sales = new ArrayList<>();
        }
        if (sales != null) {
            model.setSales(sales);
        } else {
            model.setSales(new ArrayList<>());
        }
        return model.getSales();
    }
    
    public ArrayList<NewSaleModel> getAllSales() {
        // Retorna la lista completa de ventas almacenadas en el modelo
        return model.getSales();
    }
    
    /**
     * Abre la vista de detalle de una venta en modo solo lectura.
     *
     * Muestra la información histórica de la venta sin depender del inventario, ya
     * que los productos almacenan (nombre, precio, cantidad).
     *
     * @param sale venta que se mostrará en la interfaz
     */
    public void openSaleView(NewSaleModel sale) {
        // Crea la vista de detalle de la venta
        NewSaleView view = new NewSaleView();
        view.setLoading(true);
        // Carga información general de la factura
        view.setInvoiceNumber(sale.getInvoiceNumber());
        view.setDate(sale.getDate());
        view.setSeller(sale.getSeller());
        view.setCustumerField(sale.getCustomer());
        // Agrega cada producto a la tabla de la vista
        for (SaleProductModel item : sale.getProducts()) {
            view.addProductRow(item.getProductName(), // nombre guardado
                    item.getQuantity(),               // cantidad vendida
                    item.getUnitPrice(),              // precio en el momento de la venta
                    item.getSubtotal()                // subtotal calculado
            );
        }
        // Carga los totales de la venta
        view.setSubtotal(sale.getSubtotal());
        view.setIva(sale.getIva());
        view.setDiscount(sale.getDiscount());
        view.setTotal(sale.getTotal());
        
        // =========================
        // MÉTODO DE PAGO
        // =========================
        String paymentMethod = sale.getPaymentMethod();
        view.setPaymentMethod(paymentMethod);
        view.setAmountReceived(sale.getAmountReceived());
        view.setChange(sale.getChange());
        
        // Bloquea la edición (modo solo lectura)
        view.setViewOnlyMode();

        // Muestra la ventana
        view.setVisible(true);
    }
   
}