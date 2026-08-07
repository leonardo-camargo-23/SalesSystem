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
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

/**
 * Ventana principal para la gestión de productos.
 *
 * Permite visualizar todos los productos registrados en el sistema, realizar
 * búsquedas y abrir los formularios para agregar o editar productos.
 */
public class ProductManagementView extends JFrame {

    // Presenter encargado de la lógica del módulo.
    private ProductManagementPresenter presenter;

    // PANELES PRINCIPALES //

    // Panel principal que contiene todos los componentes de la ventana.
    private JPanel mainPanel;
    // Panel superior donde se ubican la búsqueda y el botón Agregar.
    private JPanel topPanel;
    // Panel auxiliar utilizado para organizar componentes
    // dentro de la sección superior.
    private JPanel leftPanel;

    // COMPONENTES DE BÚSQUEDA //

    // Campo donde el usuario escribe el texto a buscar.
    private CustomTextField searchField;
    // Botón para ejecutar la búsqueda.
    private CustomButton searchButton;
    // Botón para abrir el formulario de creación.
    private CustomButton addButton;

    // TABLA //

    // Tabla que muestra los productos registrados.
    private JTable productTable;
    // Contenedor con desplazamiento para la tabla.
    private JScrollPane scrollPane;

    /**
     * Construye la ventana de gestión de productos.
     *
     * Inicializa todos los componentes gráficos y registra los eventos necesarios
     * para la interacción con el usuario.
     */
    public ProductManagementView() {

        // Configuración básica de la ventana
        initWindow();

        // Inicializa el panel principal de la ventana
        initMainPanel();

        // Inicializa la barra superior con búsqueda y botón agregar
        initTopPanel();

        // Inicializa la tabla de productos
        initTable();

        // Registra los eventos de la interfaz
        initListeners();

    }

    /**
     * Configura las propiedades generales de la ventana.
     */
    private void initWindow() {
        setTitle("Gestión de Productos");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    /**
     * Inicializa el panel principal de la ventana.
     *
     * Este panel funciona como contenedor general de todos los componentes de la
     * vista.
     */
    private void initMainPanel() {
        // Panel principal con distribución BorderLayout
        mainPanel = new JPanel(new BorderLayout(15, 15));
        // Margen interno del contenido
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        // Agregar panel principal a la ventana
        add(mainPanel);
    }

    /**
     * Inicializa el panel superior de la ventana.
     *
     * Contiene: - Campo de búsqueda. - Botón de búsqueda. - Botón para agregar
     * productos.
     */
    private void initTopPanel() {

        // Panel superior con separación horizontal y vertical
        topPanel = new JPanel(new BorderLayout(10, 10));

        // ---------- CAMPO DE BÚSQUEDA ----------

        searchField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        searchField.setPreferredSize(new Dimension(260, 44));

        // ---------- BOTÓN AGREGAR ----------

        addButton = new CustomButton("Agregar producto", ManagerFonts.BODY, Font.BOLD);
        addButton.setIcon(Icons.add(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        addButton.setIconTextGap(10);
        addButton.setPreferredSize(new Dimension(270, 44));

        // ---------- BOTÓN BUSCAR ----------

        searchButton = new CustomButton("", ManagerFonts.BODY, Font.BOLD);
        searchButton.setIcon(Icons.search(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        searchButton.setPreferredSize(new Dimension(60, 44));

        // ---------- PANEL IZQUIERDO ----------

        leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

        leftPanel.add(searchField);
        leftPanel.add(searchButton);

        // ---------- ORGANIZACIÓN ----------

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(addButton, BorderLayout.EAST);

        // Añadir barra superior al panel principal
        mainPanel.add(topPanel, BorderLayout.NORTH);
    }

    /**
     * Inicializa la tabla utilizada para visualizar los productos.
     *
     * Configura:
     * - Columnas visibles.
     * - Modelo no editable.
     * - Fuentes.
     * - Altura de filas.
     * - Ancho de columnas.
     * - Scroll de la tabla.
     */
    private void initTable() {

        // Columnas que se mostrarán en la tabla
        String[] columns = { "Código", "Nombre", "Categoría", "Marca", "Stock", "Estado" };

        // Modelo de tabla no editable
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {

            /**
             * Evita que el usuario pueda modificar directamente el contenido de las celdas.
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

        // ---------- FUENTES ----------

        // Fuente del encabezado
        productTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        // Fuente del contenido
        productTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));

        // ---------- ANCHO DE COLUMNAS ----------

        productTable.getColumnModel().getColumn(0).setPreferredWidth(80); // Código
        productTable.getColumnModel().getColumn(1).setPreferredWidth(250); // Nombre
        productTable.getColumnModel().getColumn(2).setPreferredWidth(150); // Categoría
        productTable.getColumnModel().getColumn(3).setPreferredWidth(150); // Marca
        productTable.getColumnModel().getColumn(4).setPreferredWidth(80); // Stock
        productTable.getColumnModel().getColumn(5).setPreferredWidth(80); // Estado

        // Crear scroll para permitir desplazamiento
        // cuando existan muchos registros
        scrollPane = new JScrollPane(productTable);

        // Agregar tabla al panel principal
        mainPanel.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Carga una lista de productos dentro de la tabla.
     *
     * Antes de agregar los nuevos registros se elimina cualquier información
     * existente para evitar duplicados.
     *
     * @param products productos que se mostrarán.
     */
    public void loadTable(ArrayList<ProductModel> products) {

        // Obtener el modelo interno de la tabla
        DefaultTableModel model = (DefaultTableModel) productTable.getModel();
        // Limpiar filas existentes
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

    /**
     * Registra todos los eventos de la interfaz.
     *
     * Asocia las acciones de botones y eventos realizados sobre la tabla.
     */
    private void initListeners() {

        // ---------- BOTÓN AGREGAR ----------

        // Abre el formulario para crear un producto
        addButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.addProductView();
            }
        });

        // ---------- BOTÓN BUSCAR ----------

        // Ejecuta la búsqueda usando el texto ingresado
        searchButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.searchProduct();
            }
        });

        // ---------- DOBLE CLIC EN TABLA ----------

        productTable.addMouseListener(new MouseAdapter() {
            /**
             * Abre la edición cuando el usuario realiza doble clic sobre un producto.
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                // Verifica doble clic
                if (e.getClickCount() == 2) {
                    // Obtiene fila seleccionada
                    int row = productTable.getSelectedRow();
                    // Comprueba que exista una selección
                    if (row != -1) {
                        // Obtiene código del producto
                        int code = (int) productTable.getValueAt(row, 0);
                        // Solicita edición al presenter
                        if (presenter != null) {
                            presenter.editProduct(code);
                        }
                    }
                }
            }
        });
    }

    /**
     * Obtiene el texto ingresado por el usuario para realizar una búsqueda.
     *
     * @return texto de búsqueda sin espacios al inicio ni al final.
     */
    public String getSearchText() {
        return searchField.getText().trim();
    }

    /**
     * Asocia el presenter encargado de controlar la lógica del módulo.
     *
     * @param presenter presenter del módulo de productos.
     */
    public void setPresenter(ProductManagementPresenter presenter) {
        this.presenter = presenter;
    }

}