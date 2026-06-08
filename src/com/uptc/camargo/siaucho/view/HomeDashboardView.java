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
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.presenter.HomeDashboardPresenter;
import com.uptc.camargo.siaucho.view.components.CustomJMenu;
import com.uptc.camargo.siaucho.view.components.CustomJMenuItem;
import com.uptc.camargo.siaucho.view.theme.Colors;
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
        addPanels();

        add(principalPanel);

        // ===================== MENU BAR ===================== //
        
        menuBar = new JMenuBar();
        menuBar.setOpaque(true);
        menuBar.setBackground(Colors.COLOR_OLIVE_GREEN);
        menuBar.setPreferredSize(new Dimension(menuBar.getWidth(), 45));
        menuBar.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // ===================== MENUS ===================== //

        salesMenu = new CustomJMenu("🛒  Ventas",Font.BOLD,ManagerFonts.BODY);
        productsMenu = new CustomJMenu("📦  Productos",Font.BOLD,ManagerFonts.BODY);
        reportsMenu = new CustomJMenu("📊  Reportes",Font.BOLD,ManagerFonts.BODY);
        usersMenu = new CustomJMenu("👤  Usuarios",Font.BOLD,ManagerFonts.BODY);
        sessionMenu = new CustomJMenu("🔐  Sesion",Font.BOLD,ManagerFonts.BODY);
        settingsMenu = new CustomJMenu("⚙  Configuracion",Font.BOLD,ManagerFonts.BODY);
        helpMenu = new CustomJMenu("❓  Ayuda",Font.BOLD,ManagerFonts.BODY);

        // ===================== MENU ITEMS ===================== //

        // Ventas
        newSaleItem = new CustomJMenuItem("Nueva Venta",Font.BOLD,ManagerFonts.BODY);
        salesHistoryItem = new CustomJMenuItem("Historial de Ventas",Font.BOLD,ManagerFonts.BODY);

        // Reportes
        graphicalReportsItem = new CustomJMenuItem("Reportes Graficos",Font.BOLD,ManagerFonts.BODY);

        // Productos
        manageProductsItem = new CustomJMenuItem("Gestionar Productos",Font.BOLD,ManagerFonts.BODY);
        manageCategoriesItem = new CustomJMenuItem("Gestionar Categorias",Font.BOLD,ManagerFonts.BODY);

        // Usuarios
        manageUsersItem = new CustomJMenuItem("Gestionar Usuarios",Font.BOLD,ManagerFonts.BODY);

        // Sesión
        //changePasswordItem = new CustomJMenuItem("Cambiar Contraseña",Font.BOLD,ManagerFonts.BODY);
        logoutItem = new CustomJMenuItem("Cerrar Sesion",Font.BOLD,ManagerFonts.BODY);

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
    }

    public void initVentana() {
        setTitle("Menú Principal");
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
        principalPanel.setBackground(Colors.COLOR_CREAM);
    }
    
    private void initLowStockPanel() {

        lowStockPanel = new JPanel(new BorderLayout());
        lowStockPanel.setBackground(Colors.COLOR_CREAM);
        lowStockPanel.setPreferredSize(new Dimension(450, 450));

        TitledBorder border = BorderFactory.createTitledBorder(
                "⚠ Productos con bajo stock"
        );
        border.setTitleFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.TITLE)
        );
        border.setTitleColor(Colors.COLOR_INTENSE_RED);

        lowStockPanel.setBorder(border);

        lowStockTable = new JTable(
                new DefaultTableModel(
                        new Object[] {
                                "Codigo",
                                "Producto",
                                "Stock"
                        },
                        0
                )
        );

        // Fuente de las filas
        lowStockTable.setFont(
                ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY)
        );
        lowStockTable.setRowHeight(30);

        // Encabezado de la tabla
        lowStockTable.getTableHeader().setBackground(Colors.COLOR_OLIVE_GREEN);
        lowStockTable.getTableHeader().setForeground(Colors.COLOR_WHITE);
        lowStockTable.getTableHeader().setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );
        lowStockTable.getTableHeader().setOpaque(true);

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
        weeklySalesPanel.setBackground(Colors.COLOR_CREAM);
        weeklySalesPanel.setPreferredSize(new Dimension(450, 450));
        TitledBorder border = BorderFactory.createTitledBorder(
                "📈 Ventas de la ultima semana"
        );
        border.setTitleFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.TITLE)
        );
        border.setTitleColor(Colors.COLOR_OLIVE_GREEN);
        weeklySalesPanel.setBorder(border);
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
