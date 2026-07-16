package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.presenter.ProductManagementPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

public class ProductManagementView extends JFrame {

    // Panel principal de la ventana
    private JPanel mainPanel;

    // Panel de productos (tabla, búsqueda y acciones)
    private JPanel productsPanel;

    // Panel superior donde se ubican las acciones principales
    private JPanel topPanel;

    // Panel auxiliar para organizar la búsqueda
    private JPanel leftPanel;

    // COMPONENTES DE BÚSQUEDA //

    private CustomTextField searchField;
    private CustomButton searchButton;
    private CustomButton addButton;

    // TABLA //

    private JTable productTable;
    private JScrollPane scrollPane;

    private ProductManagementPresenter presenter;

    public ProductManagementView() {

        initVentana();
        initMainPanel();
        createTable();
        initProductsPanel();
        initListeners();

        add(mainPanel);
    }

    public void initVentana() {
        setTitle("Gestión de Productos");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    /**
     * Inicializa el panel principal de la ventana.
     */
    public void initMainPanel() {
        mainPanel = new JPanel(new BorderLayout());
    }

    /**
     * Crea la tabla de productos.
     */
    public void createTable() {
        String[] columns = { "Código", "Nombre", "Categoría", "Marca", "Stock", "Estado" };
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        productTable = new JTable(tableModel);
        productTable.setRowHeight(40);

        productTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        productTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));

        productTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        productTable.getColumnModel().getColumn(1).setPreferredWidth(250);
        productTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        productTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        productTable.getColumnModel().getColumn(4).setPreferredWidth(80);
        productTable.getColumnModel().getColumn(5).setPreferredWidth(80);

        scrollPane = new JScrollPane(productTable);
    }

    /**
     * Carga los productos en la tabla.
     */
    public void loadTable(ArrayList<ProductModel> products) {
        DefaultTableModel model = (DefaultTableModel) productTable.getModel();
        model.setRowCount(0);
        for (ProductModel product : products) {
            model.addRow(new Object[] { product.getCode(), product.getName(),
                    presenter.getCategoryName(product.getCategory()), product.getBrand(), product.getCurrentStock(),
                    product.getStatus() });
        }
    }

    /**
     * Inicializa la interfaz del módulo de productos.
     */
    public void initProductsPanel() {
        productsPanel = new JPanel(new BorderLayout(15, 10));
        productsPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // PANEL SUPERIOR

        topPanel = new JPanel(new BorderLayout(10, 10));

        // CAMPO DE BÚSQUEDA

        searchField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE,
                Font.PLAIN);
        searchField.setPreferredSize(new Dimension(250, 50));

        // BOTÓN AGREGAR

        addButton = new CustomButton("Agregar producto", ManagerFonts.BODY, Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        addButton.setIcon(Icons.add(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        addButton.setIconTextGap(10);
        addButton.setPreferredSize(new Dimension(250, 50));

        // BOTÓN BUSCAR

        searchButton = new CustomButton("", ManagerFonts.BODY, Colors.COLOR_WHITE, Colors.COLOR_OLIVE_GREEN,
                Font.BOLD);
        searchButton.setIcon(Icons.search(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        searchButton.setIconTextGap(10);
        searchButton.setPreferredSize(new Dimension(60, 50));

        // PANEL IZQUIERDO

        leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftPanel.add(searchField);
        leftPanel.add(searchButton);

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(addButton, BorderLayout.EAST);

        productsPanel.add(topPanel, BorderLayout.NORTH);
        productsPanel.add(scrollPane, BorderLayout.CENTER);

        // Agregar directamente al panel principal

        mainPanel.add(productsPanel, BorderLayout.CENTER);
    }

    /**
     * Inicializa los eventos de la interfaz.
     */
    public void initListeners() {

        addButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.addProductView();
            }
        });
        searchButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.searchProduct();
            }
        });
        productTable.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                int row = productTable.getSelectedRow();
                if (row == -1) {
                    return;
                }
                int id = (int) productTable.getValueAt(row, 0);
                if (e.getClickCount() == 2) {
                    presenter.editProduct(id);
                }
            }
        });
    }

    public String getSearchText() {
        return searchField.getText().trim();
    }

    public void setPresenter(ProductManagementPresenter presenter) {
        this.presenter = presenter;
    }
    
}