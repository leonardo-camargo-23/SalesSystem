package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Color;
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
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.presenter.CategoryManagementPresenter;
import com.uptc.camargo.siaucho.view.components.ColorRenderer;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CategoryManagementView extends JFrame {

    // Presentador encargado de gestionar la lógica de la vista
    // y la comunicación con el modelo.
    private CategoryManagementPresenter presenter;

    // PANELES PRINCIPALES DE LA INTERFAZ //

    // Panel principal que contiene todos los componentes de la ventana
    private JPanel principalPanel;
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

    // COMPONENTES DE GESTIÓN DE CATEGORÍAS //

    // Tabla que muestra las categorías registradas en el sistema
    private JTable categoryTable;
    private JScrollPane scrollPane;

    public CategoryManagementView() {

        // Configuración básica de la ventana
        initVentana();

        // PANEL PRINCIPAL //

        // Panel principal que contendrá todos los componentes de la vista
        principalPanel = new JPanel(new BorderLayout(15, 15));
        // Margen interno para separar el contenido de los bordes
        principalPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // PANEL SUPERIOR //

        // Panel que contiene la barra de búsqueda y el botón de agregar
        topPanel = new JPanel(new BorderLayout(10, 10));

        // CAMPO DE BÚSQUEDA //

        // Campo donde el usuario puede escribir el criterio de búsqueda
        searchField = new CustomTextField(
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        // Tamaño preferido del campo de búsqueda
        searchField.setPreferredSize(new Dimension(280, 40));

        // BOTÓN AGREGAR CATEGORÍA //

        Color iconColor = UIManager.getColor("Button.foreground");
        
        // Botón para registrar una nueva categoría
        addButton = new CustomButton(
                "Agregar categoría",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        addButton.setIcon(Icons.add(iconColor, ManagerFonts.BODY));
        addButton.setIconTextGap(10);
        addButton.setPreferredSize(new Dimension(280, 40));

        // BOTÓN DE BÚSQUEDA //

        // Botón que ejecuta la búsqueda de categorías
        searchButton = new CustomButton(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        searchButton.setIcon(Icons.search(iconColor, ManagerFonts.BODY));
        searchButton.setPreferredSize(new Dimension(70, 40));

        // PANEL IZQUIERDO DE BÚSQUEDA //
        
        // Panel que agrupa el campo de búsqueda y el botón buscar
        leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        // Agregar componentes de búsqueda
        leftPanel.add(searchField);
        leftPanel.add(searchButton);

        // ORGANIZACIÓN DEL PANEL SUPERIOR //

        // Barra de búsqueda a la izquierda
        topPanel.add(leftPanel, BorderLayout.WEST);
        // Botón agregar categoría a la derecha
        topPanel.add(addButton, BorderLayout.EAST);
        // Agregar panel superior al panel principal
        principalPanel.add(topPanel, BorderLayout.NORTH);

        // TABLA DE CATEGORÍAS //

        this.createTable();

        // EVENTOS //

        // Registrar listeners de la vista
        this.initListeners();

        // AGREGAR COMPONENTES A LA VISTA //

        // Agregar tabla al centro del panel principal
        principalPanel.add(scrollPane, BorderLayout.CENTER);

        // Agregar panel principal a la ventana
        add(principalPanel);      

    }

    public void initVentana() {
        setTitle("Gestión de categorías");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);
        setLocationRelativeTo(null);
    }
    
    public void createTable() {
        
        // Columnas que se mostrarán en la tabla
        String[] columns = {
                "ID",
                "Nombre",
                "Descripción",
                "Estado",
                "Color"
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
        categoryTable = new JTable(tableModel);
        // Altura de cada fila
        categoryTable.setRowHeight(60);

        // CONFIGURACIÓN DE FUENTES //

        // Fuente del encabezado de la tabla
        categoryTable.getTableHeader().setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );
        // Fuente del contenido de la tabla
        categoryTable.setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );

        // RENDERIZADOR DE COLOR //

        // La columna Color mostrará un panel coloreado en lugar de texto
        categoryTable.getColumnModel().getColumn(4).setCellRenderer(new ColorRenderer());
        // Configurar ancho fijo de la columna Color
        categoryTable.getColumnModel().getColumn(4).setMinWidth(80);
        categoryTable.getColumnModel().getColumn(4).setMaxWidth(80);
        categoryTable.getColumnModel().getColumn(4).setPreferredWidth(80);

        // ANCHO DE COLUMNAS //

        // ID
        categoryTable.getColumnModel().getColumn(0).setPreferredWidth(30);
        // Nombre
        categoryTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        // Descripción
        categoryTable.getColumnModel().getColumn(2).setPreferredWidth(350);
        // Estado
        categoryTable.getColumnModel().getColumn(3).setPreferredWidth(60);
        
        // Permite desplazarse cuando existen muchas categorías
        scrollPane = new JScrollPane(categoryTable);
    }
    
    /**
     * Carga las categorías en la tabla.
     *
     * Primero limpia todas las filas existentes y luego agrega
     * cada categoría recibida desde el modelo.
     *
     * @param categories lista de categorías a mostrar
     */
    public void loadTable(ArrayList<CategoryModel> categories) {
        // Obtener el modelo de la tabla
        DefaultTableModel model = (DefaultTableModel) categoryTable.getModel();
        // Eliminar todas las filas actuales
        model.setRowCount(0);
        // Agregar cada categoría como una nueva fila
        for (CategoryModel category : categories) {
            model.addRow(new Object[] {
                    category.getId(),
                    category.getName(),
                    category.getDescription(),
                    category.getStatus(),
                    category.getColor()
            });
        }
    }

    /**
     * Inicializa todos los eventos de la vista.
     *
     * Registra los listeners de botones y tabla para permitir
     * la interacción del usuario con el sistema.
     */
    public void initListeners() {
        // BOTÓN AGREGAR CATEGORÍA //
        // Solicita al presenter abrir el formulario de creación
        addButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.addCategoryView();
            }
        });

        // BOTÓN BUSCAR //
        // Solicita al presenter realizar una búsqueda utilizando el criterio ingresado por el usuario
        searchButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.searchCategory();
            }
        });
        
        // EVENTO DE DOBLE CLIC EN LA TABLA //
        categoryTable.addMouseListener(new MouseAdapter() {
            /**
             * Se ejecuta cuando el usuario hace clic sobre una fila.
             *
             * Si se detecta doble clic sobre una categoría,
             * se abre el formulario de edición.
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                // Verificar si fue doble clic
                if (e.getClickCount() == 2) {
                    // Obtener fila seleccionada
                    int row = categoryTable.getSelectedRow();
                    // Verificar que exista una fila válida
                    if (row != -1) {
                        // Obtener el ID de la categoría seleccionada
                        int id = (int) categoryTable.getValueAt(row, 0);
                        // Solicitar al presenter abrir la edición
                        presenter.editCategory(id);
                    }
                }
            }
        });
    }
    
    public String getSearchText() {
        return searchField.getText().trim();
    }
    
    public void setPresenter(CategoryManagementPresenter presenter) {
        this.presenter = presenter;
    }
    
}
