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

	// MÓDULO DE PRODUCTOS //

	// Vista de gestión de productos.
	private ProductManagementView productView;

	// Modelo de gestión de productos.
	private ProductManagementModel productModel;

	// Presenter encargado del módulo de productos.
	private ProductManagementPresenter productPresenter;

	// MÓDULO DE CATEGORÍAS //

	// Vista de gestión de categorías.
	private CategoryManagementView categoryView;

	// Modelo de gestión de categorías.
	private CategoryManagementModel categoryModel;

	// Presenter encargado del módulo de categorías.
	private CategoryManagementPresenter categoryPresenter;

	// MÓDULO DE USUARIOS //

	// Presenter encargado del módulo de usuarios.
	private UserManagementPresenter userManagementPresenter;

	// MÓDULO DE VENTAS //

	// Presenter encargado de la gestión de ventas.
	private ManagementSalesPresenter salesManagementPresenter;

	// DASHBOARD //

	// Modelo principal del dashboard.
	private HomeDashboardModel model;

	// Vista principal del dashboard.
	private HomeDashboardView view;

	/**
	 * Constructor vacío.
	 */
	public HomeDashboardPresenter() {

	}

	/**
	 * Inicializa el presenter principal del Dashboard.
	 *
	 * Configura los módulos principales del sistema, carga la información inicial
	 * del tablero y aplica las restricciones de acceso según el usuario que ha
	 * iniciado sesión.
	 *
	 * @param model modelo del dashboard.
	 * @param view  vista principal del dashboard.
	 */
	public HomeDashboardPresenter(HomeDashboardModel model, HomeDashboardView view) {
		this.model = model;
		this.view = view;

		// Inicializa los módulos principales.
		initCategoryManagement();
		initProductManagement();
		initManagementSales();

		// Carga los productos con bajo stock.
		loadLowStockProducts();

		// Configura los permisos del usuario.
		configurePermissions();
	}
	
	/**
	 * Inicializa el módulo de gestión de categorías.
	 *
	 * Crea el modelo, la vista y el presenter del módulo, establece la comunicación
	 * entre ellos y carga la lista inicial de categorías.
	 */
	public void initCategoryManagement() {
		categoryModel = new CategoryManagementModel();
		categoryView = new CategoryManagementView();

		categoryPresenter = new CategoryManagementPresenter(categoryModel, categoryView);

		categoryView.setPresenter(categoryPresenter);

		// Carga las categorías almacenadas en la base de datos.
		categoryPresenter.loadCategories();
	}
	
	/**
	 * Inicializa el módulo de gestión de productos.
	 *
	 * Crea el modelo, la vista y el presenter del módulo, establece la comunicación
	 * entre ellos y carga la lista inicial de productos.
	 */
	public void initProductManagement() {
		productModel = new ProductManagementModel();
		productView = new ProductManagementView();

		productPresenter = new ProductManagementPresenter(productModel, productView, categoryModel);

		productView.setPresenter(productPresenter);

		// Carga los productos almacenados en la base de datos.
		productPresenter.loadProducts();
	}
	
	/**
	 * Inicializa el módulo de gestión de ventas.
	 *
	 * Crea el modelo y el presenter encargados de administrar todas las operaciones
	 * relacionadas con las ventas.
	 */
	public void initManagementSales() {
		ManagementSalesModel model = new ManagementSalesModel();
		ManagementSalesPresenter presenter = new ManagementSalesPresenter(model, productModel, productPresenter);
		this.salesManagementPresenter = presenter;
	}
	
	/**
	 * Configura los permisos del usuario autenticado.
	 *
	 * Oculta las opciones del sistema que no pueden ser utilizadas por usuarios que
	 * no tengan el rol de administrador.
	 */
	private void configurePermissions() {
		if (!Session.isAdministrator()) {
			view.hideUsersMenu();
		}
	}
	
	/**
	 * Carga los productos con bajo stock en el Dashboard.
	 *
	 * Obtiene la lista de productos cuyo inventario se encuentra por debajo del
	 * stock mínimo y la envía a la vista para actualizar la tabla correspondiente.
	 */
	public void loadLowStockProducts() {
		model.setLowStockProducts(productModel.calculateLowStockProducts());

		view.loadLowStockTable(model.getLowStockProducts());
	}
	
	/**
	 * Abre la ventana de gestión de categorías.
	 */
	public void openCategoryManagement() {
		categoryView.setVisible(true);
	}
	
	/**
	 * Abre la ventana de gestión de productos.
	 */
	public void openProductManagement() {
		productView.setVisible(true);
	}
	
	/**
	 * Abre la ventana de gestión de usuarios.
	 */
	public void openUsersManagement() {
		userManagementPresenter.showView();
	}
	
	/**
	 * Abre la ventana para registrar una nueva venta.
	 *
	 * Inicializa el modelo, la vista y el presenter del formulario de ventas antes
	 * de mostrar la ventana.
	 */
	public void openNewSale() {
		NewSaleModel model = new NewSaleModel();
		NewSaleView view = new NewSaleView();

		NewSalePresenter presenter = new NewSalePresenter(productModel, model, view, salesManagementPresenter);

		view.setPresenter(presenter);
		view.setVisible(true);
	}
	
	/**
	 * Abre la ventana del historial de ventas.
	 *
	 * Inicializa el modelo, la vista y el presenter del historial antes de mostrar
	 * la ventana.
	 */
	public void openHistorySale() {
		SalesHistoryModel model = new SalesHistoryModel();
		SalesHistoryView view = new SalesHistoryView();

		SalesHistoryPresenter presenter = new SalesHistoryPresenter(model, view, salesManagementPresenter);

		view.setPresenter(presenter);
		view.setVisible(true);
	}
	
	/**
	 * Abre la ventana de preferencias del sistema.
	 *
	 * Inicializa los componentes del módulo de configuración y muestra la ventana
	 * al usuario.
	 */
	public void openPreferences() {
		PreferencesModel model = new PreferencesModel();
		PreferencesView view = new PreferencesView();
		PreferencesPresenter presenter = new PreferencesPresenter(model, view);

		view.setPresenter(presenter);
		view.setVisible(true);
	}
	
	/**
	 * Abre la ventana de información del sistema.
	 *
	 * Crea el modelo, la vista y el presenter del módulo "Acerca de", estableciendo
	 * la comunicación entre ellos antes de mostrar la ventana.
	 */
	public void openAbout() {
		AboutModel model = new AboutModel();
		AboutView view = new AboutView();
		AboutPresenter presenter = new AboutPresenter(model, view);

		presenter.openView();
	}

	/**
	 * Cierra la sesión del usuario actual.
	 *
	 * Elimina la información de la sesión, cierra el Dashboard y vuelve a mostrar
	 * la ventana de inicio de sesión.
	 */
	public void logout() {
	    // Elimina el usuario autenticado.
	    Session.clear();

	    // Cierra el Dashboard actual.
	    view.dispose();

	    // Muestra nuevamente la ventana de inicio de sesión.
	    Main.initLogin();
	}

	/**
	 * Establece el presenter encargado del módulo de usuarios.
	 *
	 * @param presenter presenter de gestión de usuarios.
	 */
	public void setManagementPresenter(UserManagementPresenter presenter) {
		this.userManagementPresenter = presenter;
	}

}