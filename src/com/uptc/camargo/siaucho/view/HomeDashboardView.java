package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.presenter.HomeDashboardPresenter;
import com.uptc.camargo.siaucho.view.components.CustomJMenu;
import com.uptc.camargo.siaucho.view.components.CustomJMenuItem;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class HomeDashboardView extends JFrame {

	// Presenter encargado de coordinar la lógica del Dashboard.
	private HomeDashboardPresenter presenter;

	// PANEL PRINCIPAL //

	// Panel contenedor donde se organizan los componentes principales.
	private JPanel principalPanel;

	// PANEL DE PRODUCTOS CON BAJO STOCK //

	// Panel que muestra los productos cuyo inventario está por debajo del mínimo.
	private JPanel lowStockPanel;

	// Tabla donde se muestran los productos con bajo stock.
	private JTable lowStockTable;

	// Contenedor con desplazamiento para la tabla de bajo stock.
	private JScrollPane lowStockScrollPane;

	// BARRA DE MENÚ //

	// Barra de menú principal de la aplicación.
	private JMenuBar menuBar;

	// MENÚS PRINCIPALES //

	// Menú correspondiente a las ventas.
	private CustomJMenu salesMenu;

	// Menú correspondiente a la gestión de productos.
	private CustomJMenu productsMenu;

	// Menú correspondiente a los reportes.
	private CustomJMenu reportsMenu;

	// Menú correspondiente a la gestión de usuarios.
	private CustomJMenu usersMenu;

	// Menú correspondiente a la sesión del usuario.
	private CustomJMenu sessionMenu;

	// Menú correspondiente a la configuración.
	private CustomJMenu settingsMenu;

	// Menú correspondiente a la ayuda del sistema.
	private CustomJMenu helpMenu;

	// OPCIONES DEL MENÚ DE VENTAS //

	// Permite registrar una nueva venta.
	private CustomJMenuItem newSaleItem;

	// Permite consultar el historial de ventas.
	private CustomJMenuItem salesHistoryItem;

	// OPCIONES DEL MENÚ DE REPORTES //

	// Permite acceder a los reportes gráficos.
	private CustomJMenuItem financialReports;

	// OPCIONES DEL MENÚ DE PRODUCTOS //

	// Permite administrar los productos.
	private CustomJMenuItem manageProductsItem;

	// Permite administrar las categorías.
	private CustomJMenuItem manageCategoriesItem;

	// OPCIONES DEL MENÚ DE USUARIOS //

	// Permite administrar los usuarios del sistema.
	private CustomJMenuItem manageUsersItem;

	// OPCIONES DEL MENÚ DE SESIÓN //

	// Permite cerrar la sesión actual.
	private CustomJMenuItem logoutItem;

	// OPCIONES DEL MENÚ DE CONFIGURACIÓN //

	// Permite abrir la ventana de preferencias.
	private CustomJMenuItem preferencesItem;

	// OPCIONES DEL MENÚ DE AYUDA //

	// Permite abrir la ventana "Acerca de".
	private CustomJMenuItem aboutItem;

	public HomeDashboardView() {
		// Inicializa la configuración general de la ventana.
		initWindow();

		// Inicializa los paneles principales.
		initPrincipalPanel();
		initLowStockPanel();
		initLayout();
		initPanels();

		// Inicializa la barra de menú.
		initMenuBar();
		initMenus();
		initMenuItems();
		buildMenuBar();

		// Registra todos los eventos de la ventana.
		initEvents();
	}

	/**
	 * Inicializa la barra de menú principal.
	 *
	 * Crea el contenedor donde se agregarán todos los menús del sistema.
	 */
	private void initMenuBar() {
		menuBar = new JMenuBar();
	}

	/**
	 * Inicializa los menús principales del sistema.
	 *
	 * Crea cada uno de los menús de la barra superior y configura sus iconos y
	 * apariencia.
	 */
	private void initMenus() {
		Color menuColor;

		// VENTAS //

		salesMenu = new CustomJMenu("Ventas", Font.BOLD, ManagerFonts.SUBTITLE);
		menuColor = salesMenu.getForeground();
		salesMenu.setIcon(Icons.sales(menuColor, ManagerFonts.SUBTITLE));
		salesMenu.setIconTextGap(10);

		// PRODUCTOS //

		productsMenu = new CustomJMenu("Productos", Font.BOLD, ManagerFonts.SUBTITLE);
		productsMenu.setIcon(Icons.products(menuColor, ManagerFonts.SUBTITLE));
		productsMenu.setIconTextGap(10);

		// REPORTES //

		reportsMenu = new CustomJMenu("Reportes", Font.BOLD, ManagerFonts.SUBTITLE);
		reportsMenu.setIcon(Icons.reports(menuColor, ManagerFonts.SUBTITLE));
		reportsMenu.setIconTextGap(10);

		// USUARIOS //

		usersMenu = new CustomJMenu("Usuarios", Font.BOLD, ManagerFonts.SUBTITLE);
		usersMenu.setIcon(Icons.users(menuColor, ManagerFonts.SUBTITLE));
		usersMenu.setIconTextGap(10);

		// SESIÓN //

		sessionMenu = new CustomJMenu("Sesión", Font.BOLD, ManagerFonts.SUBTITLE);
		sessionMenu.setIcon(Icons.session(menuColor, ManagerFonts.SUBTITLE));
		sessionMenu.setIconTextGap(10);

		// CONFIGURACIÓN //

		settingsMenu = new CustomJMenu("Configuración", Font.BOLD, ManagerFonts.SUBTITLE);
		settingsMenu.setIcon(Icons.settings(menuColor, ManagerFonts.SUBTITLE));
		settingsMenu.setIconTextGap(10);

		// AYUDA //

		helpMenu = new CustomJMenu("Ayuda", Font.BOLD, ManagerFonts.SUBTITLE);
		helpMenu.setIcon(Icons.help(menuColor, ManagerFonts.SUBTITLE));
		helpMenu.setIconTextGap(10);
	}

	/**
	 * Inicializa todas las opciones de los menús.
	 *
	 * Crea cada elemento del menú que permitirá acceder a las diferentes
	 * funcionalidades del sistema.
	 */
	private void initMenuItems() {
	    
		// VENTAS //

		newSaleItem = new CustomJMenuItem("Nueva venta", Font.BOLD, ManagerFonts.BODY);

		// REPORTES //

		financialReports = new CustomJMenuItem("Reportes financieros", Font.BOLD, ManagerFonts.BODY);
	    salesHistoryItem = new CustomJMenuItem("Historial de ventas", Font.BOLD, ManagerFonts.BODY);

		// PRODUCTOS //

		manageProductsItem = new CustomJMenuItem("Gestión de productos", Font.BOLD, ManagerFonts.BODY);
		manageCategoriesItem = new CustomJMenuItem("Gestión de categorías", Font.BOLD, ManagerFonts.BODY);

		// USUARIOS //

		manageUsersItem = new CustomJMenuItem("Gestión de usuarios", Font.BOLD, ManagerFonts.BODY);

		// SESIÓN //

		logoutItem = new CustomJMenuItem("Cerrar sesión", Font.BOLD, ManagerFonts.BODY);

		// CONFIGURACIÓN //

		preferencesItem = new CustomJMenuItem("Preferencias", Font.BOLD, ManagerFonts.BODY);

		// AYUDA //

		aboutItem = new CustomJMenuItem("Acerca de", Font.BOLD, ManagerFonts.BODY);
	}

	/**
	 * Construye la barra de menú.
	 *
	 * Organiza las opciones dentro de cada menú y agrega todos los menús a la barra
	 * principal de la aplicación.
	 */
	private void buildMenuBar() {
		// VENTAS //

		salesMenu.add(newSaleItem);

		// PRODUCTOS //

		productsMenu.add(manageProductsItem);
		productsMenu.addSeparator();
		productsMenu.add(manageCategoriesItem);

		// REPORTES //

		reportsMenu.add(financialReports);
	    productsMenu.addSeparator();
	    reportsMenu.add(salesHistoryItem);

		// USUARIOS //

		usersMenu.add(manageUsersItem);

		// SESIÓN //

		sessionMenu.add(logoutItem);

		// CONFIGURACIÓN //

		settingsMenu.add(preferencesItem);

		// AYUDA //

		helpMenu.add(aboutItem);

		// BARRA DE MENÚ //

		menuBar.add(salesMenu);
		menuBar.add(Box.createHorizontalStrut(5));

		menuBar.add(productsMenu);
		menuBar.add(Box.createHorizontalStrut(5));

		menuBar.add(reportsMenu);
		menuBar.add(Box.createHorizontalStrut(5));

		menuBar.add(usersMenu);
		menuBar.add(Box.createHorizontalStrut(5));

		menuBar.add(sessionMenu);
		menuBar.add(Box.createHorizontalStrut(5));

		menuBar.add(settingsMenu);
		menuBar.add(Box.createHorizontalStrut(5));

		menuBar.add(helpMenu);

		setJMenuBar(menuBar);
	}

	/**
	 * Inicializa la configuración general de la ventana.
	 *
	 * Configura las propiedades principales del Dashboard, estableciendo el tamaño
	 * inicial de la ventana según la resolución de la pantalla y mostrándola
	 * maximizada.
	 */
	public void initWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
		// Tamaño inicial de la ventana (95 % de la pantalla).
		setSize((int) (screen.width * 0.95), (int) (screen.height * 0.95));
		setLocationRelativeTo(null);
		// Inicia la aplicación maximizada.
		setExtendedState(JFrame.MAXIMIZED_BOTH);
	}

	/**
	 * Establece el presenter encargado de controlar la vista.
	 *
	 * @param presenter presenter principal del Dashboard.
	 */
	public void setPresenter(HomeDashboardPresenter presenter) {
		this.presenter = presenter;
	}

	/**
	 * Registra los eventos de los componentes del menú.
	 *
	 * Asocia cada opción del menú con la acción correspondiente del presenter.
	 */
	public void initEvents() {
		// Menú Ayuda.
		aboutItem.addActionListener(e -> presenter.openAbout());

		// Menú Productos.
		manageCategoriesItem.addActionListener(e -> presenter.openCategoryManagement());
		manageProductsItem.addActionListener(e -> presenter.openProductManagement());

		// Menú Configuración.
		preferencesItem.addActionListener(e -> presenter.openPreferences());

		// Menú Usuarios.
		manageUsersItem.addActionListener(e -> presenter.openUsersManagement());

		// Menú Sesión.
		logoutItem.addActionListener(e -> presenter.logout());

		// Menú Ventas.
		newSaleItem.addActionListener(e -> presenter.openNewSale());
		salesHistoryItem.addActionListener(e -> presenter.openHistorySale());
	}

	/**
	 * Oculta el menú de administración de usuarios.
	 *
	 * Se utiliza para restringir el acceso a usuarios que no poseen permisos de
	 * administrador.
	 */
	public void hideUsersMenu() {
		menuBar.remove(usersMenu);
		menuBar.revalidate();
		menuBar.repaint();
	}

	/**
	 * Inicializa el panel principal del Dashboard.
	 *
	 * Este panel actúa como contenedor de todos los módulos visibles de la ventana.
	 */
	private void initPrincipalPanel() {
		principalPanel = new JPanel(new GridBagLayout());
	}

	/**
	 * Inicializa el panel de productos con bajo stock.
	 *
	 * Crea el panel encargado de mostrar los productos cuyo inventario se encuentra
	 * por debajo del stock mínimo, configurando su apariencia y la tabla donde se
	 * mostrarán los datos.
	 */
	private void initLowStockPanel() {
		// PANEL //
		
		lowStockPanel = new JPanel(new BorderLayout());
		lowStockPanel.setPreferredSize(new Dimension(500, 500));

		// BORDE //

		TitledBorder border = BorderFactory.createTitledBorder("⚠ Productos con bajo stock");
		border.setTitleFont(ManagerFonts.build(Font.BOLD, ManagerFonts.SUBTITLE));
		border.setTitleColor(Colors.COLOR_INTENSE_RED);

		lowStockPanel.setBorder(border);

		// TABLA //

		lowStockTable = new JTable(new DefaultTableModel(new Object[] { "Código", "Producto", "Stock" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});

		// FUENTE DE LAS FILAS //

		lowStockTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));
		lowStockTable.setRowHeight(30);

		// FUENTE DEL ENCABEZADO //

		lowStockTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));

		// RENDERIZADO //

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
		for (int i = 0; i < lowStockTable.getColumnCount(); i++) {
			lowStockTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}

		// ANCHOS DE LAS COLUMNAS //

		lowStockTable.getColumnModel().getColumn(0).setPreferredWidth(70);
		lowStockTable.getColumnModel().getColumn(1).setPreferredWidth(250);
		lowStockTable.getColumnModel().getColumn(2).setPreferredWidth(70);

		// SCROLL //

		lowStockScrollPane = new JScrollPane(lowStockTable);

		lowStockPanel.add(lowStockScrollPane, BorderLayout.CENTER);
	}

	/**
	 * Carga los productos con bajo stock en la tabla.
	 *
	 * Reemplaza el contenido actual de la tabla por la lista recibida, mostrando
	 * únicamente el código, nombre y stock disponible de cada producto.
	 *
	 * @param products productos que serán mostrados.
	 */
	public void loadLowStockTable(ArrayList<ProductModel> products) {
		DefaultTableModel model = (DefaultTableModel) lowStockTable.getModel();
		model.setRowCount(0);
		for (ProductModel product : products) {
			model.addRow(new Object[] { product.getCode(), product.getName(), product.getCurrentStock() });
		}
	}

	/**
	 * Inicializa la estructura principal de la ventana.
	 *
	 * Crea un panel contenedor con BorderLayout que actúa como envoltorio del panel
	 * principal, agregando márgenes para separar el contenido de los bordes de la
	 * ventana.
	 */
	private void initLayout() {
		// PANEL CONTENEDOR //
		JPanel wrapper = new JPanel(new BorderLayout());
		wrapper.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

		// Agrega el panel principal al centro del contenedor.
		wrapper.add(principalPanel, BorderLayout.CENTER);

		// Agrega el contenedor a la ventana.
		add(wrapper);
	}

	/**
	 * Agrega los paneles principales al Dashboard.
	 *
	 * Organiza los diferentes módulos del Dashboard dentro del panel principal
	 * utilizando GridBagLayout.
	 */
	private void initPanels() {
		GridBagConstraints rules = new GridBagConstraints();

		// PANEL DE PRODUCTOS CON BAJO STOCK //

		rules.gridx = 0;
		rules.gridy = 0;
		rules.weightx = 0.5;
		rules.weighty = 1.0;
		rules.anchor = GridBagConstraints.CENTER;
		rules.fill = GridBagConstraints.NONE;
		rules.insets = new Insets(20, 20, 20, 20);

		principalPanel.add(lowStockPanel, rules);
	}

}
