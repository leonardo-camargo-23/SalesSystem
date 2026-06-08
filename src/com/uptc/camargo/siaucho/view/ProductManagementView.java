package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.presenter.CategoryManagementPresenter;
import com.uptc.camargo.siaucho.presenter.ProductManagementPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class ProductManagementView extends JFrame {

    // Panel principal de la ventana
    private JPanel mainPanel;

    // Componente que contiene las pestañas
    private JTabbedPane tabbedPane;

    // Pestaña de productos (tabla, búsqueda y acciones)
    private JPanel productsPanel;
    // Panel superior donde se ubican las acciones principales
    private JPanel topPanel;
    // Panel auxiliar utilizado para organizar componentes
    // dentro de la sección superior
    private JPanel leftPanel;
    // COMPONENTES DE BÚSQUEDA //
    // Campo de texto para ingresar criterios de búsqueda
    private CustomTextField searchField;
    // Botón encargado de ejecutar la búsqueda
    private CustomButton searchButton;
    // Botón para agregar una nueva categoría
    private CustomButton addButton;
    // Tabla que muestra los productos registradas en el sistema
    private JTable productTable;
    private JScrollPane scrollPane;
    
    // Pestaña de información general del producto
    private JPanel generalInfoPanel;
    // Código
    private CustomLabel codeLabel;
    private CustomLabel codeValueLabel;
    // Nombre
    private CustomLabel nameLabel;
    private CustomLabel nameValueLabel;
    // Categoría
    private CustomLabel categoryLabel;
    private CustomLabel categoryValueLabel;
    // Marca
    private CustomLabel brandLabel;
    private CustomLabel brandValueLabel;
    // Estado
    private CustomLabel statusLabel;
    private CustomLabel statusValueLabel;
    // Fecha
    private CustomLabel entryDateLabel;
    private CustomLabel entryDateValueLabel;

    // Pestaña de inventario (precios y stock)
    private JPanel inventoryPanel;
    // Precio de compra
    private CustomLabel purchasePriceLabel;
    private CustomLabel purchasePriceValueLabel;
    // Precio de venta
    private CustomLabel salePriceLabel;
    private CustomLabel salePriceValueLabel;
    // Stock actual
    private CustomLabel currentStockLabel;
    private CustomLabel currentStockValueLabel;
    // Stock mínimo
    private CustomLabel minimumStockLabel;
    private CustomLabel minimumStockValueLabel;
    
    // Pestaña de descripción HTML del producto
    private JPanel descriptionPanel;
    // Etiqueta
    private CustomLabel descriptionLabel;
    // Área de descripción
    private JTextArea descriptionArea;;
    private JScrollPane descriptionScrollPane;
    
    // Pestaña de imagen y apariencia del producto
    private JPanel imagePanel;
    private JLabel imageLabel;
    private Image originalImage;
    private String imagePath;
 
    private ProductManagementPresenter presenter;

    public ProductManagementView() {
        this.initVentana();
        this.initMainPanel();
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        createTable();
        initProductsPanel();
        this.initGeneralInfoPanel();
        this.initInventoryPanel();
        this.initDescriptionPanel();
        this.image();
        
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        this.initListeners();
           
        this.add(mainPanel);
    }

    public void initVentana() {
        setTitle("Gestion de Productos");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);
        setLocationRelativeTo(null);
    }

    /**
     * Inicializa el panel principal de la ventana.
     *
     * Este panel actuará como contenedor principal de toda la la interfaz,
     * incluyendo el JTabbedPane y las diferentes pestañas del módulo de productos.
     */
    public void initMainPanel() {
        // PANEL PRINCIPAL //

        mainPanel = new JPanel();
        // Layout principal de la ventana
        mainPanel.setLayout(new BorderLayout());
    }
    
    public void createTable() {
        // Columnas que se mostrarán en la tabla
        String[] columns = {
                "Codigo",
                "Nombre",
                "Categoria",
                "Marca",
                "Stock",
                "Estado"
        };
        // Modelo de tabla no editable
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            /**
             * Impide que las celdas puedan editarse directamente.
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        // Crear tabla usando el modelo definido
        productTable = new JTable(tableModel);
        // Altura de cada fila
        productTable.setRowHeight(40);

        // CONFIGURACIÓN DE FUENTES

        // Fuente del encabezado
        productTable.getTableHeader().setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );
        // Fuente del contenido
        productTable.setFont(
                ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY)
        );

        // ANCHO DE COLUMNAS

        // Código
        productTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        // Nombre
        productTable.getColumnModel().getColumn(1).setPreferredWidth(250);
        // Categoría
        productTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        // Marca
        productTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        // Stock
        productTable.getColumnModel().getColumn(4).setPreferredWidth(80);
        // Estado
        productTable.getColumnModel().getColumn(5).setPreferredWidth(80);
        // Permite desplazarse cuando existen muchos productos
        scrollPane = new JScrollPane(productTable);
    }
    
    /**
     * Carga los productos en la tabla.
     *
     * Primero limpia todas las filas existentes y luego agrega
     * cada producto recibido desde el modelo.
     *
     * @param products lista de productos a mostrar
     */
    public void loadTable(ArrayList<ProductModel> products) {
        // Obtener el modelo de la tabla
        DefaultTableModel model = (DefaultTableModel) productTable.getModel();
        // Eliminar todas las filas actuales
        model.setRowCount(0);
        // Agregar cada producto como una nueva fila
        for (ProductModel product : products) {
            model.addRow(new Object[] {
                    product.getCode(),
                    product.getName(),
                    presenter.getCategoryName(product.getCategory()),
                    product.getBrand(),
                    product.getCurrentStock(),
                    product.getStatus()
            });
        }
    }
    
    public void initProductsPanel() {
        // PANEL DE PRODUCTOS //

        productsPanel = new JPanel(new BorderLayout(15, 15));
        productsPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        productsPanel.setBackground(Colors.COLOR_CREAM);

        // PANEL SUPERIOR //

        topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(Colors.COLOR_CREAM);

        // CAMPO DE BÚSQUEDA

        searchField = new CustomTextField(
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        searchField.setPreferredSize(new Dimension(250, 40));

        // BOTÓN AGREGAR PRODUCTO

        addButton = new CustomButton(
                "+ Agregar producto",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        addButton.setPreferredSize(new Dimension(200, 40));

        // BOTÓN BUSCAR

        searchButton = new CustomButton(
                "🔍",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        searchButton.setPreferredSize(new Dimension(50, 40));

        // PANEL IZQUIERDO

        leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setBackground(Colors.COLOR_CREAM);
        leftPanel.add(searchField);
        leftPanel.add(searchButton);

        // ORGANIZAR PANEL SUPERIOR

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(addButton, BorderLayout.EAST);
        productsPanel.add(topPanel, BorderLayout.NORTH);

        // TABLA

        productsPanel.add(scrollPane, BorderLayout.CENTER);

        // PESTAÑA

        tabbedPane.addTab("Productos", productsPanel);
    }
    
    public void initListeners() {
        // BOTÓN AGREGAR CATEGORÍA //
        // Solicita al presenter abrir el formulario de creación
        addButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.addProductView();
            }
        });

        // BOTÓN BUSCAR //
        // Solicita al presenter realizar una búsqueda utilizando el criterio ingresado por el usuario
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
                // Un clic
                if (e.getClickCount() == 1) {
                    loadProductInfo(presenter.showProduct(id));
                }
                // Doble clic
                if (e.getClickCount() == 2) {
                    presenter.editProduct(id);
                }
            }
        });
    }

    public String getSearchText() {
        return searchField.getText().trim();
    }
    
    /**
     * Inicializa la pestaña de información general.
     *
     * Esta pestaña muestra los datos básicos del producto
     * seleccionado en la tabla principal.
     */
    public void initGeneralInfoPanel() {

        // PANEL PRINCIPAL
        
        generalInfoPanel = new JPanel(new GridBagLayout());
        generalInfoPanel.setBackground(Colors.COLOR_CREAM);
        generalInfoPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        GridBagConstraints rules;

        // CODIGO //
        codeLabel = new CustomLabel(
                "Codigo:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(codeLabel, rules);
        
        codeValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(codeValueLabel, rules);

        // NOMBRE //
        nameLabel = new CustomLabel(
                "Nombre:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(nameLabel, rules);
        
        nameValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(nameValueLabel, rules);

        // CATEGORÍA //

        categoryLabel = new CustomLabel(
                "Categoria:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(categoryLabel, rules);

        categoryValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(categoryValueLabel, rules);

        // MARCA //

        brandLabel = new CustomLabel(
                "Marca:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(brandLabel, rules);
        
        brandValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(brandValueLabel, rules);

        // ESTADO //

        statusLabel = new CustomLabel(
                "Estado:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 5;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(statusLabel, rules);
        
        statusValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 5;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(statusValueLabel, rules);

        // FECHA DE INGRESO //

        entryDateLabel = new CustomLabel(
                "Fecha de ingreso:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 6;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(entryDateLabel, rules);

        entryDateValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 6;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        generalInfoPanel.add(entryDateValueLabel, rules);
        
        // Código
        codeValueLabel.setBackground(Colors.COLOR_WHITE);
        codeValueLabel.setOpaque(true);
        codeValueLabel.setPreferredSize(new Dimension(250, 35));

        // Nombre
        nameValueLabel.setBackground(Colors.COLOR_WHITE);
        nameValueLabel.setOpaque(true);
        nameValueLabel.setPreferredSize(new Dimension(250, 35));

        // Categoría
        categoryValueLabel.setBackground(Colors.COLOR_WHITE);
        categoryValueLabel.setOpaque(true);
        categoryValueLabel.setPreferredSize(new Dimension(250, 35));

        // Marca
        brandValueLabel.setBackground(Colors.COLOR_WHITE);
        brandValueLabel.setOpaque(true);
        brandValueLabel.setPreferredSize(new Dimension(250, 35));

        // Estado
        statusValueLabel.setBackground(Colors.COLOR_WHITE);
        statusValueLabel.setOpaque(true);
        statusValueLabel.setPreferredSize(new Dimension(250, 35));

        // Fecha de ingreso
        entryDateValueLabel.setBackground(Colors.COLOR_WHITE);
        entryDateValueLabel.setOpaque(true);
        entryDateValueLabel.setPreferredSize(new Dimension(250, 35));

        // Código
        codeValueLabel.setBorder(BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY));

        // Nombre
        nameValueLabel.setBorder(BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY));

        // Categoría
        categoryValueLabel.setBorder(BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY));

        // Marca
        brandValueLabel.setBorder(BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY));

        // Estado
        statusValueLabel.setBorder(BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY));

        // Fecha de ingreso
        entryDateValueLabel.setBorder(BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY));
        
        // AGREGAR PESTAÑA //

        tabbedPane.addTab(
                "Informacion General",
                generalInfoPanel
        );
    }
    
    public void initInventoryPanel() {

        // PANEL PRINCIPAL

        inventoryPanel = new JPanel(new GridBagLayout());
        inventoryPanel.setBackground(Colors.COLOR_CREAM);
        inventoryPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        GridBagConstraints rules;

        // PRECIO DE COMPRA //

        purchasePriceLabel = new CustomLabel(
                "Precio compra:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(purchasePriceLabel, rules);

        purchasePriceValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(purchasePriceValueLabel, rules);

        // PRECIO DE VENTA //

        salePriceLabel = new CustomLabel(
                "Precio venta:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(salePriceLabel, rules);

        salePriceValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(salePriceValueLabel, rules);

        // STOCK ACTUAL //

        currentStockLabel = new CustomLabel(
                "Stock actual:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(currentStockLabel, rules);

        currentStockValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(currentStockValueLabel, rules);

        // STOCK MÍNIMO //

        minimumStockLabel = new CustomLabel(
                "Stock minimo:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(minimumStockLabel, rules);

        minimumStockValueLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        inventoryPanel.add(minimumStockValueLabel, rules);

        // ESTILO VALUE LABELS //

        purchasePriceValueLabel.setBackground(Colors.COLOR_WHITE);
        purchasePriceValueLabel.setOpaque(true);
        purchasePriceValueLabel.setPreferredSize(new Dimension(250, 35));

        salePriceValueLabel.setBackground(Colors.COLOR_WHITE);
        salePriceValueLabel.setOpaque(true);
        salePriceValueLabel.setPreferredSize(new Dimension(250, 35));

        currentStockValueLabel.setBackground(Colors.COLOR_WHITE);
        currentStockValueLabel.setOpaque(true);
        currentStockValueLabel.setPreferredSize(new Dimension(250, 35));

        minimumStockValueLabel.setBackground(Colors.COLOR_WHITE);
        minimumStockValueLabel.setOpaque(true);
        minimumStockValueLabel.setPreferredSize(new Dimension(250, 35));

        // BORDES //

        purchasePriceValueLabel.setBorder(
                BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY)
        );

        salePriceValueLabel.setBorder(
                BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY)
        );

        currentStockValueLabel.setBorder(
                BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY)
        );

        minimumStockValueLabel.setBorder(
                BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY)
        );

        // AGREGAR PESTAÑA //

        tabbedPane.addTab(
                "Inventario",
                inventoryPanel
        );
    }
    
    public void initDescriptionPanel() {

        // PANEL PRINCIPAL

        descriptionPanel = new JPanel(new GridBagLayout());
        descriptionPanel.setBackground(Colors.COLOR_CREAM);
        descriptionPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        GridBagConstraints rules;

        // TÍTULO DESCRIPCIÓN

        descriptionLabel = new CustomLabel(
                "Descripcion:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);

        descriptionPanel.add(descriptionLabel, rules);

        // ÁREA DE DESCRIPCIÓN

        descriptionArea = new JTextArea();

        descriptionArea.setEditable(false);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        descriptionArea.setFont(
                ManagerFonts.build(
                        Font.PLAIN,
                        ManagerFonts.BODY
                )
        );
        descriptionArea.setBackground(Colors.COLOR_WHITE);
        descriptionArea.setForeground(Colors.COLOR_CHARCOAL_GRAY);
        descriptionArea.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // SCROLL //

        descriptionScrollPane = new JScrollPane(descriptionArea);
        descriptionScrollPane.setBorder(
                BorderFactory.createLineBorder(
                        Colors.COLOR_CHARCOAL_GRAY
                )
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.anchor = GridBagConstraints.CENTER;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);

        descriptionPanel.add(descriptionScrollPane, rules);

        // AGREGAR PESTAÑA

        tabbedPane.addTab("Descripcion", descriptionPanel
        );
    }
    
    public void image() {
        imagePanel = new JPanel(new GridBagLayout());
        imagePanel.setBackground(Colors.COLOR_CREAM);
        imagePanel.setBorder(new EmptyBorder(50, 150, 50, 150));
        // ===================== IMAGEN ===================== //
        GridBagConstraints rules = new GridBagConstraints();
        // JLabel que actuará como contenedor de la imagen
        imageLabel = new JLabel();
        // Inicialmente se usa una imagen por defecto
        ImageIcon icon = new ImageIcon(getClass().getResource("/sistemImages/ImageDefect.jpg"));
        originalImage = icon.getImage();
        
         // Tamaño inicial sugerido

        imageLabel.setPreferredSize(new Dimension(100, 150));
        // Borde visual para ver claramente el área del JLabel
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 5;
        rules.gridheight = 5;
        rules.weightx = 0.5;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 10, 10);
        // Se agrega el JLabel al panel principal con sus restricciones
        imagePanel.add(imageLabel, rules);

        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);

        // ================= RESPONSIVE ================= //
        /*
         * Este listener detecta cuando el JLabel cambia de tamaño. (por ejemplo: cuando
         * se redimensiona la ventana) Cada vez que eso ocurre: 
         * 1. Se obtiene el nuevo ancho y alto 
         * 2. Se escala la imagen a ese tamaño 
         * 3. Se asigna como icono
         */
        imageLabel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (originalImage == null)
                    return;
                int w = imageLabel.getWidth();
                int h = imageLabel.getHeight();

                if (w > 0 && h > 0) {
                    // Se escala la imagen al tamaño actual del JLabel
                    Image scaled = originalImage.getScaledInstance(w, h, Image.SCALE_SMOOTH);
                    // Se actualiza el icono con la nueva imagen escalada
                    imageLabel.setIcon(new ImageIcon(scaled));
                }
            }
        });
        tabbedPane.addTab("Imagen", imagePanel);
    }
    
    // ESTABLECE LA IMAGEN DEL PRODUCTO EN LA VISTA //

    public void setProductImage(String path) {
        // Si no hay imagen o viene vacía, se usa una imagen por defecto
        if (path == null || path.isEmpty()) {
            ImageIcon icon = new ImageIcon(getClass().getResource("/sistemImages/ImageDefect.jpg"));
            originalImage = icon.getImage();
            // Se guarda la ruta por defecto
            imagePath = "/sistemImages/ImageDefect.jpg";
        } else {
            // CASO 1: IMAGEN DENTRO DE RECURSOS DEL PROYECTO //
            // (ruta que empieza con "/")
            if (path.startsWith("/")) {
                ImageIcon icon = new ImageIcon(getClass().getResource(path));
                originalImage = icon.getImage();
            }
            // CASO 2: IMAGEN GUARDADA EN RUTA FÍSICA (APP-DATA) //
            else {
                ImageIcon icon = new ImageIcon(path);
                originalImage = icon.getImage();
            }
            // Se guarda la ruta actual de la imagen
            imagePath = path;
        }
        // AJUSTE DE LA IMAGEN AL TAMAÑO DEL LABEL //
        int w = imageLabel.getWidth();
        int h = imageLabel.getHeight();
        // Solo se escala si el label ya tiene tamaño válido
        if (w > 0 && h > 0) {
            Image scaled = originalImage.getScaledInstance(w, h, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
        }
    }
    
    /**
     * Muestra toda la información de un producto en las pestañas.
     *
     * @param product producto seleccionado
     */
    public void loadProductInfo(ProductModel product) {
        if (product == null) {
            return;
        }

        // INFORMACIÓN GENERAL //

        codeValueLabel.setText(String.valueOf(product.getCode()));
        nameValueLabel.setText(product.getName());
        categoryValueLabel.setText(presenter.getCategoryName(product.getCategory()));
        brandValueLabel.setText(product.getBrand());
        statusValueLabel.setText(product.getStatus());
        if (product.getEntryDate() != null) {
            entryDateValueLabel.setText(product.getEntryDate().toString());
        } else {
            entryDateValueLabel.setText("");
        }

        // INVENTARIO //

        purchasePriceValueLabel.setText(
                String.valueOf(product.getPurchasePrice())
        );
        salePriceValueLabel.setText(
                String.valueOf(product.getSalePrice())
        );
        currentStockValueLabel.setText(
                String.valueOf(product.getCurrentStock())
        );
        minimumStockValueLabel.setText(
                String.valueOf(product.getMinimumStock())
        );

        // DESCRIPCIÓN //

        descriptionArea.setText(
                product.getDetailedDescription()
        );

        // IMAGEN //

        setProductImage(product.getImagePath());

        codeValueLabel.setBackground(new Color(230, 230, 230));
        codeValueLabel.setForeground(Color.DARK_GRAY);
        codeValueLabel.setOpaque(true);

        nameValueLabel.setBackground(new Color(230, 230, 230));
        nameValueLabel.setForeground(Color.DARK_GRAY);
        nameValueLabel.setOpaque(true);

        categoryValueLabel.setBackground(new Color(230, 230, 230));
        categoryValueLabel.setForeground(Color.DARK_GRAY);
        categoryValueLabel.setOpaque(true);

        brandValueLabel.setBackground(new Color(230, 230, 230));
        brandValueLabel.setForeground(Color.DARK_GRAY);
        brandValueLabel.setOpaque(true);

        statusValueLabel.setBackground(new Color(230, 230, 230));
        statusValueLabel.setForeground(Color.DARK_GRAY);
        statusValueLabel.setOpaque(true);

        entryDateValueLabel.setBackground(new Color(230, 230, 230));
        entryDateValueLabel.setForeground(Color.DARK_GRAY);
        entryDateValueLabel.setOpaque(true);

        // INVENTARIO //

        purchasePriceValueLabel.setBackground(new Color(230, 230, 230));
        purchasePriceValueLabel.setForeground(Color.DARK_GRAY);
        purchasePriceValueLabel.setOpaque(true);

        salePriceValueLabel.setBackground(new Color(230, 230, 230));
        salePriceValueLabel.setForeground(Color.DARK_GRAY);
        salePriceValueLabel.setOpaque(true);

        currentStockValueLabel.setBackground(new Color(230, 230, 230));
        currentStockValueLabel.setForeground(Color.DARK_GRAY);
        currentStockValueLabel.setOpaque(true);

        minimumStockValueLabel.setBackground(new Color(230, 230, 230));
        minimumStockValueLabel.setForeground(Color.DARK_GRAY);
        minimumStockValueLabel.setOpaque(true);

        // DESCRIPCIÓN //

        descriptionArea.setBackground(new Color(230, 230, 230));
        descriptionArea.setForeground(Color.DARK_GRAY);
        descriptionArea.setOpaque(true);
    }
    
    public void setPresenter(ProductManagementPresenter presenter) {
        this.presenter = presenter;
    }

}
