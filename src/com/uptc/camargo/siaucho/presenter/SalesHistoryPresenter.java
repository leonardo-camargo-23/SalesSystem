package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.SalesHistoryModel;
import com.uptc.camargo.siaucho.view.SalesHistoryView;

public class SalesHistoryPresenter {
    
    private SalesHistoryModel model;
    private SalesHistoryView view;
    private ManagementSalesPresenter presenter;
    
    public SalesHistoryPresenter(SalesHistoryModel model, SalesHistoryView view, ManagementSalesPresenter presenter) {
        this.model = model;
        this.view = view;
        this.presenter = presenter;
        this.loadSalesHistory();
    }
    
    /**
     * Carga el historial de ventas desde el ManagementSalesPresenter
     * y lo envía al modelo y la vista.
     */
    public void loadSalesHistory() {
        // Obtener ventas desde el management
        ArrayList<NewSaleModel> sales = presenter.getAllSales();
        // Guardar en el modelo
        model.setSales(sales);
        // Actualizar cálculos del modelo
        model.setTotalSales(model.calculateTotalSales());
        model.setSubtotal(model.calculateSubtotal());
        model.setTotalDiscounts(model.calculateTotalDiscounts());
        model.setGrandTotal(model.calculateGrandTotal());
        // Enviar datos a la vista (tabla)
        view.loadTable(sales);
        // Actualizar labels de resumen
        view.setTotalSales(model.getTotalSales());
        view.setSubtotal(model.getSubtotal());
        view.setDiscounts(model.getTotalDiscounts());
        view.setGrandTotal(model.getGrandTotal());
    }
    
    public void onSaleDoubleClick(int rowIndex) {
        // Obtiene la venta seleccionada en la tabla
        NewSaleModel sale = model.getSales().get(rowIndex);
        // Abre la vista de detalle de esa venta
        presenter.openSaleView(sale);
    }

}
