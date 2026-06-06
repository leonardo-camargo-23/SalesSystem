package com.uptc.camargo.siaucho.view;

import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;

import com.uptc.camargo.siaucho.presenter.HomeDashboardPresenter;
import com.uptc.camargo.siaucho.view.components.CustomJMenu;
import com.uptc.camargo.siaucho.view.components.CustomJMenuItem;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class HomeDashboardView extends JFrame {
    
    HomeDashboardPresenter presenter;

    private JPanel principalPanel;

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
    }

    public void hideUsersMenu() {
        menuBar.remove(usersMenu);
        menuBar.revalidate();
        menuBar.repaint();
    }

}
