package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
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
    
    HomeDashboardPresenter presenter;

    private JPanel principalPanel;
    
    // Panel izquierdo: productos con bajo stock
    private JPanel lowStockPanel;
    private JTable lowStockTable;
    private JScrollPane lowStockScrollPane;

    // Panel derecho: ventas recientes
    private JPanel weeklySalesPanel;

    // Menu bar principal de la aplicación
    private JMenuBar menuBar;

    // Menús principales del sistema

    private CustomJMenu salesMenu;    // Ventas
    private CustomJMenu productsMenu; // Productos
    private CustomJMenu reportsMenu;  // Reportes
    private CustomJMenu usersMenu;    // Usuarios
    private CustomJMenu sessionMenu;  // Sesión
    private CustomJMenu settingsMenu; // Configuración
    private CustomJMenu helpMenu;     // Ayuda

    // ===================== MENU ITEMS ===================== //

    // Sales (Ventas)
    private CustomJMenuItem newSaleItem;           // nuevaVenta
    private CustomJMenuItem salesHistoryItem;      // historial de ventas

    // Reports (Reportes)
    private CustomJMenuItem graphicalReportsItem;  // reportes graficos

    // Products (Productos)
    private CustomJMenuItem manageProductsItem;    // gestionar productos
    private CustomJMenuItem manageCategoriesItem;  // gestionar categorias

    // Users (Usuarios)
    private CustomJMenuItem manageUsersItem;       // gestionar usuarios

    // Session (Sesión)
    private CustomJMenuItem changePasswordItem;    // cambiar contraseña
    private CustomJMenuItem logoutItem;            // cerrar sesion

    // Settings (Configuración)
    private CustomJMenuItem preferencesItem;       // preferencias

    // Help (Ayuda)
    private CustomJMenuItem aboutItem;             // acerca de

    public HomeDashboardView() {

        // Configuración básica de la ventana
        initVentana();
        initPrincipalPanel();
        initLowStockPanel();
        initWeeklySalesPanel();
        initLayout(); 
        addPanels();

        // ===================== MENU BAR ===================== //
        
        menuBar = new JMenuBar();

        // ===================== MENUS ===================== //

        salesMenu = new CustomJMenu("Ventas", Font.BOLD, ManagerFonts.SUBTITLE);
        Color menuColor = salesMenu.getForeground();
        salesMenu.setIcon(Icons.sales(menuColor, ManagerFonts.SUBTITLE));
        salesMenu.setIconTextGap(10);

        productsMenu = new CustomJMenu("Productos", Font.BOLD, ManagerFonts.SUBTITLE);
        productsMenu.setIcon(Icons.products(menuColor, ManagerFonts.SUBTITLE));
        productsMenu.setIconTextGap(10);

        reportsMenu = new CustomJMenu("Reportes", Font.BOLD, ManagerFonts.SUBTITLE);
        reportsMenu.setIcon(Icons.reports(menuColor, ManagerFonts.SUBTITLE));
        reportsMenu.setIconTextGap(10);

        usersMenu = new CustomJMenu("Usuarios", Font.BOLD, ManagerFonts.SUBTITLE);
        usersMenu.setIcon(Icons.users(menuColor, ManagerFonts.SUBTITLE));
        usersMenu.setIconTextGap(10);

        sessionMenu = new CustomJMenu("Sesión", Font.BOLD, ManagerFonts.SUBTITLE);
        sessionMenu.setIcon(Icons.session(menuColor, ManagerFonts.SUBTITLE));
        sessionMenu.setIconTextGap(10);

        settingsMenu = new CustomJMenu("Configuración", Font.BOLD, ManagerFonts.SUBTITLE);
        settingsMenu.setIcon(Icons.settings(menuColor, ManagerFonts.SUBTITLE));
        settingsMenu.setIconTextGap(10);

        helpMenu = new CustomJMenu("Ayuda", Font.BOLD, ManagerFonts.SUBTITLE);
        helpMenu.setIcon(Icons.help(menuColor, ManagerFonts.SUBTITLE));
        helpMenu.setIconTextGap(10);

        // ===================== MENU ITEMS ===================== //

        // Ventas
        newSaleItem = new CustomJMenuItem("Nueva venta",Font.BOLD,ManagerFonts.BODY);
        salesHistoryItem = new CustomJMenuItem("Historial de ventas",Font.BOLD,ManagerFonts.BODY);

        // Reportes
        graphicalReportsItem = new CustomJMenuItem("Reportes gráficos",Font.BOLD,ManagerFonts.BODY);

        // Productos
        manageProductsItem = new CustomJMenuItem("Gestión de productos",Font.BOLD,ManagerFonts.BODY);
        manageCategoriesItem = new CustomJMenuItem("Gestión de categorías",Font.BOLD,ManagerFonts.BODY);

        // Usuarios
        manageUsersItem = new CustomJMenuItem("Gestión de usuarios",Font.BOLD,ManagerFonts.BODY);

        // Sesión
        //changePasswordItem = new CustomJMenuItem("Cambiar Contraseña",Font.BOLD,ManagerFonts.BODY);
        logoutItem = new CustomJMenuItem("Cerrar sesión",Font.BOLD,ManagerFonts.BODY);

        // Configuración
        preferencesItem = new CustomJMenuItem("Preferencias",Font.BOLD,ManagerFonts.BODY);

        // Ayuda
        aboutItem = new CustomJMenuItem("Acerca de",Font.BOLD,ManagerFonts.BODY);

        // ===================== ARMAR MENÚ CON SEPARADORES ===================== //

        // Ventas
        salesMenu.add(newSaleItem);
        salesMenu.addSeparator();
        salesMenu.add(salesHistoryItem);

        // Productos
        productsMenu.add(manageProductsItem);
        productsMenu.addSeparator();
        productsMenu.add(manageCategoriesItem);

        // Reportes
        reportsMenu.add(graphicalReportsItem);

        // Usuarios
        usersMenu.add(manageUsersItem);

        // Sesión
        //sessionMenu.add(changePasswordItem);
        //sessionMenu.addSeparator();
        sessionMenu.add(logoutItem);

        // Configuración
        settingsMenu.add(preferencesItem);

        // Ayuda
        helpMenu.add(aboutItem);

        // ===================== MENU BAR ===================== //
        menuBar.add(salesMenu);
        menuBar.add(Box.createHorizontalStrut(50));

        menuBar.add(productsMenu);
        menuBar.add(Box.createHorizontalStrut(50));

        menuBar.add(reportsMenu);
        menuBar.add(Box.createHorizontalStrut(50)); 

        menuBar.add(usersMenu);
        menuBar.add(Box.createHorizontalStrut(50));

        menuBar.add(sessionMenu);
        menuBar.add(Box.createHorizontalStrut(50));

        menuBar.add(settingsMenu);
        menuBar.add(Box.createHorizontalStrut(50));

        menuBar.add(helpMenu);
        menuBar.add(Box.createHorizontalStrut(50));
        
        this.actionListeners();
        
        // ===================== ASIGNAR A LA VENTANA ===================== //
        setJMenuBar(menuBar);
        
        add(principalPanel);
    }

    public void initVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);  
        setLocationRelativeTo(null);
    }
    
    public void setPresenter(HomeDashboardPresenter presenter) {
        this.presenter = presenter;
    }
    
    public void actionListeners() {
        aboutItem.addActionListener(e -> presenter.openAbout());
        manageCategoriesItem.addActionListener(e -> presenter.openCategoryManagement());
        preferencesItem.addActionListener(e -> presenter.openPreferences());
        manageProductsItem.addActionListener(e -> presenter.openProductManagement());
        manageUsersItem.addActionListener(e -> presenter.openUsersManagement());
        logoutItem.addActionListener(e -> presenter.logout());
        newSaleItem.addActionListener(e -> presenter.openNewSale());
        salesHistoryItem.addActionListener(e -> presenter.openHistorySale());
    }

    public void hideUsersMenu() {
        menuBar.remove(usersMenu);
        menuBar.revalidate();
        menuBar.repaint();
    }
    
    private void initPrincipalPanel() {
        principalPanel = new JPanel(new GridBagLayout());
    }
    
    private void initLowStockPanel() {

        lowStockPanel = new JPanel(new BorderLayout());
        lowStockPanel.setPreferredSize(new Dimension(500, 500));

        TitledBorder border = BorderFactory.createTitledBorder(
                "⚠ Productos con bajo stock"
        );
        border.setTitleFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.SUBTITLE)
        );
        border.setTitleColor(Colors.COLOR_INTENSE_RED);

        lowStockPanel.setBorder(border);

		lowStockTable = new JTable(new DefaultTableModel(new Object[] { "Código", "Producto", "Stock" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // BLOQUEA EDICIÓN COMPLETA
			}
		});

        // Fuente de las filas
        lowStockTable.setFont(
                ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY)
        );
        lowStockTable.setRowHeight(30);

        // Encabezado de la tabla
        lowStockTable.getTableHeader().setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );

        // Centrar contenido de las celdas
        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < lowStockTable.getColumnCount(); i++) {
            lowStockTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }
        lowStockTable.getColumnModel().getColumn(0).setPreferredWidth(70);  // Código
        lowStockTable.getColumnModel().getColumn(1).setPreferredWidth(250); // Producto
        lowStockTable.getColumnModel().getColumn(2).setPreferredWidth(70);  // Stock

        lowStockScrollPane = new JScrollPane(lowStockTable);

        lowStockPanel.add(lowStockScrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Carga los productos con bajo stock en la tabla.
     *
     * @param products productos a mostrar
     */
    public void loadLowStockTable(ArrayList<ProductModel> products) {
        DefaultTableModel model = (DefaultTableModel) lowStockTable.getModel();
        model.setRowCount(0);
        for (ProductModel product : products) {
            model.addRow(new Object[] { product.getCode(), product.getName(), product.getCurrentStock() });
        }
    }
    
    private void initWeeklySalesPanel() {
        weeklySalesPanel = new JPanel(new BorderLayout());
        weeklySalesPanel.setPreferredSize(new Dimension(500, 500));
        TitledBorder border = BorderFactory.createTitledBorder(
                "📈 Ventas de la última semana"
        );
        border.setTitleFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.SUBTITLE)
        );
        weeklySalesPanel.setBorder(border);
    }
    
    private void initLayout() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        wrapper.add(principalPanel, BorderLayout.CENTER);

        add(wrapper);
    }
    
    private void addPanels() {

        GridBagConstraints rules;

        // Panel de productos con bajo stock
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.weightx = 0.5;
        rules.weighty = 1.0;
        rules.anchor = GridBagConstraints.CENTER;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(20, 20, 20, 20);

        principalPanel.add(lowStockPanel, rules);

        // Panel de ventas de la última semana
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.weightx = 0.5;
        rules.weighty = 1.0;
        rules.anchor = GridBagConstraints.CENTER;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(20, 20, 20, 20);

        principalPanel.add(weeklySalesPanel, rules);
    }
    
}
