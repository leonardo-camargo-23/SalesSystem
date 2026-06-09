package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.HomeDashboardModel;
import com.uptc.camargo.siaucho.model.ManagementSalesModel;
import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.PreferencesModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.SalesHistoryModel;
import com.uptc.camargo.siaucho.runner.Main;
import com.uptc.camargo.siaucho.session.Session;
import com.uptc.camargo.siaucho.view.AboutView;
import com.uptc.camargo.siaucho.view.CategoryManagementView;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.NewSaleView;
import com.uptc.camargo.siaucho.view.PreferencesView;
import com.uptc.camargo.siaucho.view.ProductManagementView;
import com.uptc.camargo.siaucho.view.SalesHistoryView;

public class HomeDashboardPresenter {

    private ProductManagementView productView;
    private ProductManagementModel productModel;
    private ProductManagementPresenter productPresenter;

    private CategoryManagementView categoryView;
    private CategoryManagementModel categoryModel;
    private CategoryManagementPresenter categoryPresenter;

    private UserManagementPresenter presenter;
    private ManagementSalesPresenter salesPresenter;

    private HomeDashboardModel model;
    private HomeDashboardView view;

    public HomeDashboardPresenter() {
        // Constructor vacío
    }

    public HomeDashboardPresenter(HomeDashboardModel model, HomeDashboardView view) {
        this.model = model;
        this.view = view;

        // Inicializa los módulos principales del sistema
        this.initCategoryManagement();
        this.initProductManagement();
        this.initManagementSales();

        // Carga productos con bajo stock al iniciar
        this.loadLowStockProducts();

        // Configura permisos según el usuario logueado
        this.configurePermissions();
    }

    public void openAbout() {
        // Abre la ventana de información del sistema
        AboutView view = new AboutView();
        AboutModel model = new AboutModel();
        AboutPresenter presenter = new AboutPresenter(model, view);
        presenter.openView();
    }

    public void openPreferences() {
        // Abre la ventana de configuración
        PreferencesModel model = new PreferencesModel();
        PreferencesView view = new PreferencesView();
        PreferencesPresenter presenter = new PreferencesPresenter(model, view);
        view.setPresenter(presenter);
        view.setVisible(true);
    }

    public void initProductManagement() {
        // Inicializa el módulo de productos
        productModel = new ProductManagementModel();
        productView = new ProductManagementView();
        productPresenter = new ProductManagementPresenter(productModel, productView, categoryModel);

        productView.setPresenter(productPresenter);
        productPresenter.loadProducts();
    }

    public void initCategoryManagement() {
        // Inicializa el módulo de categorías
        categoryModel = new CategoryManagementModel();
        categoryView = new CategoryManagementView();
        categoryPresenter = new CategoryManagementPresenter(categoryModel, categoryView);

        categoryView.setPresenter(categoryPresenter);
        categoryPresenter.loadCategories();
    }

    private void configurePermissions() {
        // Oculta opciones del menú según el rol del usuario
        if (!Session.getCurrentUser().getRole().equals("Administracion")) {
            view.hideUsersMenu();
        }
    }

    public void logout() {
        // Cierra sesión y vuelve al login
        Session.clear();
        view.dispose();
        Main.initLogin();
    }

    public void openProductManagement() {
        // Abre ventana de gestión de productos
        productView.setVisible(true);
    }

    public void openCategoryManagement() {
        // Abre ventana de gestión de categorías
        categoryView.setVisible(true);
    }

    public void openUsersManagement() {
        // Abre gestión de usuarios
        presenter.showView();
    }

    public void setManagementPresenter(UserManagementPresenter presenter) {
        this.presenter = presenter;
    }

    public void initManagementSales() {
        // Inicializa el módulo de ventas (gestión general)
        ManagementSalesModel managModel = new ManagementSalesModel();
        ManagementSalesPresenter managPresenter = new ManagementSalesPresenter(managModel, productModel,
                productPresenter);

        this.salesPresenter = managPresenter;
    }

    public void openNewSale() {
        // Abre la ventana para crear una nueva venta
        NewSaleModel model = new NewSaleModel();
        NewSaleView view = new NewSaleView();
        NewSalePresenter presenter = new NewSalePresenter(productModel, model, view, salesPresenter);

        view.setPresenter(presenter);
        view.setVisible(true);
    }

    public void openHistorySale() {
        // Abre el historial de ventas
        SalesHistoryModel model = new SalesHistoryModel();
        SalesHistoryView view = new SalesHistoryView();
        SalesHistoryPresenter presenter = new SalesHistoryPresenter(model, view, salesPresenter);

        view.setPresenter(presenter);
        view.setVisible(true);
    }

    /**
     * Carga los productos con bajo stock en la vista.
     */
    public void loadLowStockProducts() {

        // Obtiene productos con stock bajo desde el modelo
        model.setLowStockProducts(productModel.calculateLowStockProducts());

        // Los envía a la vista para mostrarlos en la tabla
        view.loadLowStockTable(model.getLowStockProducts());
    }
    
}