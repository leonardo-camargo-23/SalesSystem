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

import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.presenter.CategoryManagementPresenter;
import com.uptc.camargo.siaucho.view.components.ColorRenderer;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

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

		// Inicializa el panel principal de la ventana
		initPrincipalPanel();

		// Inicializa la barra superior con búsqueda y botón agregar
		initTopPanel();

		// Inicializa la tabla de categorías
		initTable();

		// Registra los eventos de la interfaz
		initEvents();

	}

	/**
	 * Configura las propiedades básicas de la ventana.
	 */
	private void initVentana() {
		setTitle("Gestión de categorías");
		setSize(1000, 700);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setLocationRelativeTo(null);
	}

	/**
	 * Inicializa el panel principal de la ventana.
	 *
	 * Este panel funciona como contenedor general de todos los componentes de la
	 * vista.
	 */
	private void initPrincipalPanel() {
		// Panel principal con distribución BorderLayout
		principalPanel = new JPanel(new BorderLayout(15, 15));
		// Margen interno del contenido
		principalPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
		// Agregar panel principal a la ventana
		add(principalPanel);
	}

	/**
	 * Inicializa el panel superior de la ventana.
	 *
	 * Contiene: - Campo de búsqueda. - Botón de búsqueda. - Botón para agregar
	 * categorías.
	 */
	private void initTopPanel() {

		// Panel superior con separación horizontal y vertical
		topPanel = new JPanel(new BorderLayout(10, 10));
		
		// ---------- CAMPO DE BÚSQUEDA ----------
		
		searchField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
		searchField.setPreferredSize(new Dimension(250, 46));

		// ---------- BOTÓN AGREGAR ----------

		addButton = new CustomButton("Agregar categoría", ManagerFonts.BODY, Font.BOLD);
		addButton.setIcon(Icons.add(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
		addButton.setIconTextGap(10);
		addButton.setPreferredSize(new Dimension(260, 46));

		// ---------- BOTÓN BUSCAR ----------

		searchButton = new CustomButton("", ManagerFonts.BODY, Font.BOLD);
		searchButton.setIcon(Icons.search(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
		searchButton.setPreferredSize(new Dimension(60, 46));

		// ---------- PANEL IZQUIERDO ----------

		leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

		leftPanel.add(searchField);
		leftPanel.add(searchButton);

		// ---------- ORGANIZACIÓN ----------

		topPanel.add(leftPanel, BorderLayout.WEST);
		topPanel.add(addButton, BorderLayout.EAST);

		// Añadir barra superior al panel principal
		principalPanel.add(topPanel, BorderLayout.NORTH);
	}

	/**
	 * Inicializa la tabla de categorías.
	 *
	 * Configura: 
	 * - Columnas visibles.
	 * - Modelo no editable. 
	 * - Fuentes. 
	 * - Altura de filas. 
	 * - Renderizador de colores. 
	 * - Tamaño de columnas. 
	 * - Scroll de la tabla.
	 */
	private void initTable() {

		// Columnas que se mostrarán en la tabla
		String[] columns = { "ID", "Nombre", "Descripción", "Estado", "Color" };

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
		categoryTable = new JTable(tableModel);
		// Altura de cada fila
		categoryTable.setRowHeight(60);

		// ---------- FUENTES ----------

		// Fuente del encabezado
		categoryTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
		// Fuente del contenido
		categoryTable.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));

		// ---------- RENDERIZADOR DE COLOR ----------

		// La columna Color muestra una representación visual
		// del color en lugar de texto
		categoryTable.getColumnModel().getColumn(4).setCellRenderer(new ColorRenderer());

		// Tamaño fijo de columna Color
		categoryTable.getColumnModel().getColumn(4).setMinWidth(80);
		categoryTable.getColumnModel().getColumn(4).setMaxWidth(80);
		categoryTable.getColumnModel().getColumn(4).setPreferredWidth(80);

		// ---------- ANCHO DE COLUMNAS ----------

		// ID
		categoryTable.getColumnModel().getColumn(0).setPreferredWidth(30);
		// Nombre
		categoryTable.getColumnModel().getColumn(1).setPreferredWidth(150);
		// Descripción
		categoryTable.getColumnModel().getColumn(2).setPreferredWidth(350);
		// Estado
		categoryTable.getColumnModel().getColumn(3).setPreferredWidth(60);

		// Crear scroll para permitir desplazamiento
		// cuando existan muchos registros
		scrollPane = new JScrollPane(categoryTable);

		// Agregar tabla al panel principal
		principalPanel.add(scrollPane, BorderLayout.CENTER);
	}

	/**
	 * Carga las categorías recibidas en la tabla.
	 *
	 * Primero elimina los datos actuales y posteriormente agrega cada categoría
	 * como una nueva fila.
	 *
	 * @param categories lista de categorías a mostrar
	 */
	public void loadTable(ArrayList<CategoryModel> categories) {
		// Obtener el modelo interno de la tabla
		DefaultTableModel model = (DefaultTableModel) categoryTable.getModel();
		// Limpiar filas existentes
		model.setRowCount(0);
		// Agregar categorías recibidas
		for (CategoryModel category : categories) {
			model.addRow(new Object[] { category.getId(), category.getName(), category.getDescription(),
					category.getStatus(), category.getColor() });
		}
	}

	/**
	 * Inicializa los eventos de la vista.
	 *
	 * Registra las acciones de botones y eventos realizados sobre la tabla.
	 */
	private void initEvents() {

		// ---------- BOTÓN AGREGAR ----------

		// Abre el formulario para crear una categoría
		addButton.addActionListener(e -> {
			if (presenter != null) {
				presenter.addCategoryView();
			}
		});

		// ---------- BOTÓN BUSCAR ----------

		// Ejecuta la búsqueda usando el texto ingresado
		searchButton.addActionListener(e -> {
			if (presenter != null) {
				presenter.searchCategory();
			}
		});

		// ---------- DOBLE CLIC EN TABLA ----------

		categoryTable.addMouseListener(new MouseAdapter() {
			/**
			 * Abre la edición cuando el usuario realiza doble clic sobre una categoría.
			 */
			@Override
			public void mouseClicked(MouseEvent e) {
				// Verifica doble clic
				if (e.getClickCount() == 2) {
					// Obtiene fila seleccionada
					int row = categoryTable.getSelectedRow();
					// Comprueba que exista una selección
					if (row != -1) {
						// Obtiene ID de la categoría
						int id = (int) categoryTable.getValueAt(row, 0);
						// Solicita edición al presenter
						if(presenter != null) {
						    presenter.editCategory(id);
						}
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
