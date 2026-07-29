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

	// Panel principal de la ventana.
	private JPanel mainPanel;

	// Panel donde se ubican la tabla y los controles del módulo.
	private JPanel productsPanel;

	// Panel superior que contiene la búsqueda y el botón Agregar.
	private JPanel topPanel;

	// Panel auxiliar para organizar el área de búsqueda.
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

	// Presenter encargado de la lógica del módulo.
	private ProductManagementPresenter presenter;

	/**
	 * Construye la ventana de gestión de productos.
	 *
	 * Inicializa todos los componentes gráficos y registra los eventos necesarios
	 * para la interacción con el usuario.
	 */
	public ProductManagementView() {

		initWindow();
		initMainPanel();
		initTable();
		initProductsPanel();
		initListeners();

		add(mainPanel);
	}

	/**
	 * Configura las propiedades generales de la ventana.
	 */
	private void initWindow() {
		setTitle("Gestión de Productos");
		setSize(1200, 700);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setLocationRelativeTo(null);
	}

	/**
	 * Inicializa el panel principal de la ventana.
	 */
	private void initMainPanel() {
		mainPanel = new JPanel(new BorderLayout());
	}

	/**
	 * Inicializa la tabla utilizada para visualizar los productos.
	 *
	 * También configura el ancho de las columnas y el estilo visual.
	 */
	private void initTable() {

		// Columnas visibles de la tabla.
		String[] columns = {
				"Código",
				"Nombre",
				"Categoría",
				"Marca",
				"Stock",
				"Estado"
		};

		// Modelo de la tabla.
		//
		// Se deshabilita la edición directa para que todas las
		// modificaciones se realicen desde el formulario.
		DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		productTable = new JTable(tableModel);

		// Configuración visual.
		productTable.setRowHeight(40);
		productTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
		productTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));

		// Configuración del ancho de las columnas.
		productTable.getColumnModel().getColumn(0).setPreferredWidth(80);
		productTable.getColumnModel().getColumn(1).setPreferredWidth(250);
		productTable.getColumnModel().getColumn(2).setPreferredWidth(150);
		productTable.getColumnModel().getColumn(3).setPreferredWidth(150);
		productTable.getColumnModel().getColumn(4).setPreferredWidth(80);
		productTable.getColumnModel().getColumn(5).setPreferredWidth(80);

		scrollPane = new JScrollPane(productTable);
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

		DefaultTableModel model = (DefaultTableModel) productTable.getModel();

		// Limpia todas las filas existentes.
		model.setRowCount(0);

		// Agrega cada producto como una nueva fila.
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
	 * Inicializa todos los componentes gráficos del módulo.
	 */
	private void initProductsPanel() {
		productsPanel = new JPanel(new BorderLayout(15, 10));
		productsPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

		// PANEL SUPERIOR

		topPanel = new JPanel(new BorderLayout(10, 10));

		// CAMPO DE BÚSQUEDA

		searchField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		searchField.setPreferredSize(new Dimension(250, 46));

		// BOTÓN AGREGAR

		addButton = new CustomButton("Agregar producto", ManagerFonts.BODY, Font.BOLD);

		addButton.setIcon(Icons.add(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));

		addButton.setIconTextGap(10);
		addButton.setPreferredSize(new Dimension(250, 46));

		// BOTÓN BUSCAR

		searchButton = new CustomButton("", ManagerFonts.BODY, Font.BOLD);

		searchButton.setIcon(Icons.search(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));

		searchButton.setIconTextGap(10);
		searchButton.setPreferredSize(new Dimension(60, 46));

		// PANEL IZQUIERDO

		leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

		leftPanel.add(searchField);
		leftPanel.add(searchButton);

		topPanel.add(leftPanel, BorderLayout.WEST);
		topPanel.add(addButton, BorderLayout.EAST);

		productsPanel.add(topPanel, BorderLayout.NORTH);
		productsPanel.add(scrollPane, BorderLayout.CENTER);

		mainPanel.add(productsPanel, BorderLayout.CENTER);
	}

	/**
	 * Registra todos los eventos de la interfaz.
	 */
	private void initListeners() {

		// Abrir formulario para agregar un producto.
		addButton.addActionListener(e -> {
			if (presenter != null) {
				presenter.addProductView();
			}
		});

		// Buscar productos.
		searchButton.addActionListener(e -> {
			if (presenter != null) {
				presenter.searchProduct();
			}
		});

		// Editar un producto mediante doble clic.
		productTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row = productTable.getSelectedRow();
				if (row == -1) {
					return;
				}
				int code = (int) productTable.getValueAt(row, 0);
				if (e.getClickCount() == 2) {
					presenter.editProduct(code);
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