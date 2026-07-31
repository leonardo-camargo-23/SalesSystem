package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.presenter.SalesHistoryPresenter;
import com.uptc.camargo.siaucho.utils.MoneyFormatter;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

public class SalesHistoryView extends JFrame {

	private SalesHistoryPresenter presenter;

	// =========================================================
	// PANEL PRINCIPAL
	// =========================================================

	private JPanel mainPanel;

	// =========================================================
	// PANEL DE TÍTULO
	// =========================================================

	private JPanel titlePanel;
	private CustomLabel titleLabel;

	// =========================================================
	// PANEL DE TABLA
	// =========================================================

	private JPanel tablePanel;
	private JTable salesTable;
	private JScrollPane tableScrollPane;

	private String[] tableColumns;

	// =========================================================
	// PANEL DE RESUMEN
	// =========================================================

	private JPanel summaryPanel;

	// Total de ventas
	private CustomLabel totalSalesLabelTitle;
	private CustomLabel totalSalesLabelValue;

	// Subtotal
	private CustomLabel subtotalLabelTitle;
	private CustomLabel subtotalLabelValue;

	// Descuentos
	private CustomLabel discountLabelTitle;
	private CustomLabel discountLabelValue;

	// Total general
	private CustomLabel grandTotalLabelTitle;
	private CustomLabel grandTotalLabelValue;
    
	/**
	 * Crea la ventana del historial de ventas.
	 *
	 * Inicializa la configuración general de la ventana, crea todos los componentes
	 * gráficos y los agrega al panel principal.
	 */
	public SalesHistoryView() {

		// Configurar las propiedades generales de la ventana.
		configureWindow();

		// Crear el panel principal de la vista.
		mainPanel = new JPanel(new BorderLayout(15, 15));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

		// Crear todos los componentes de la interfaz.
		initComponents();

		// Agregar el panel principal al JFrame.
		add(mainPanel);
	}
    
	/**
	 * Configura las propiedades generales de la ventana.
	 *
	 * Define el tamaño, título, posición, comportamiento al cerrarse y otras
	 * características visuales del JFrame.
	 */
	private void configureWindow() {

		// Título mostrado en la barra de la ventana.
		setTitle("Historial de ventas");

		// Tamaño inicial de la ventana.
		setSize(1200, 700);

		// Centrar la ventana en la pantalla.
		setLocationRelativeTo(null);

		// Cerrar únicamente esta ventana.
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		// Impedir que el usuario cambie el tamaño.
		setResizable(false);
	}
    
	/**
	 * Inicializa el panel superior de la ventana.
	 *
	 * Crea el panel que contiene el título del historial de ventas y lo agrega a la
	 * parte superior de la ventana.
	 */
	private void initTitlePanel() {

		// =========================================================
		// PANEL DEL TÍTULO
		// =========================================================

		titlePanel = new JPanel();

		// =========================================================
		// TÍTULO
		// =========================================================

		titleLabel = new CustomLabel("Historial de ventas", ManagerFonts.TITLE, Font.BOLD);

		titlePanel.add(titleLabel);

		// =========================================================
		// AGREGAR AL PANEL PRINCIPAL
		// =========================================================

		mainPanel.add(titlePanel, BorderLayout.NORTH);
	}
    
	/**
	 * Inicializa el panel que contiene el historial de ventas.
	 *
	 * Crea la tabla donde se muestran las ventas registradas, configura sus
	 * propiedades visuales y registra los eventos necesarios para interactuar con
	 * ella.
	 */
	private void initTablePanel() {

		// =========================================================
		// PANEL DE LA TABLA
		// =========================================================

		tablePanel = new JPanel(new BorderLayout());

		// Crear la tabla de ventas.
		createSalesTable();

		// Registrar los eventos de la tabla.
		registerTableEvents();

		// =========================================================
		// AGREGAR AL PANEL PRINCIPAL
		// =========================================================

		tablePanel.add(tableScrollPane, BorderLayout.CENTER);

		mainPanel.add(tablePanel, BorderLayout.CENTER);
	}
	
	/**
	 * Crea y configura la tabla utilizada para mostrar el historial de ventas.
	 *
	 * Inicializa el modelo de datos, define las columnas, configura la apariencia
	 * de la tabla y crea el JScrollPane que la contiene.
	 */
	private void createSalesTable() {

		// =========================================================
		// MODELO DE LA TABLA
		// =========================================================

		tableColumns = new String[] { "Venta", "Fecha", "Cliente", "Productos", "Subtotal", "Descuento", "Total" };
		DefaultTableModel tableModel = new DefaultTableModel(tableColumns, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		// =========================================================
		// TABLA
		// =========================================================

		salesTable = new JTable(tableModel);
		salesTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.SUBTITLE));
		salesTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));
		salesTable.setRowHeight(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY).getSize() + 10);

		// =========================================================
		// SCROLL
		// =========================================================

		tableScrollPane = new JScrollPane(salesTable);
	}
	
	/**
	 * Registra los eventos asociados a la tabla de ventas.
	 *
	 * Actualmente permite abrir el detalle de una venta cuando el usuario hace
	 * doble clic sobre una fila.
	 */
	private void registerTableEvents() {
		salesTable.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int row = salesTable.getSelectedRow();
					if (row != -1 && presenter != null) {
						presenter.onSaleDoubleClick(row);
					}
				}
			}
		});
	}
	
	private void initSummaryPanel() {

		// =========================================================
		// PANEL DE RESUMEN
		// =========================================================

		summaryPanel = new JPanel(new GridBagLayout());
		summaryPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

		// Crear los indicadores del resumen.
		createSummaryLabels();

		// Configurar su apariencia.
		configureSummaryLabels();

		// =========================================================
		// AGREGAR AL PANEL PRINCIPAL
		// =========================================================

		mainPanel.add(summaryPanel, BorderLayout.SOUTH);
	}
	
	/**
	 * Crea las etiquetas utilizadas para mostrar el resumen del historial de
	 * ventas.
	 *
	 * Inicializa tanto los títulos como los valores de cada indicador y los agrega
	 * al panel utilizando GridBagLayout.
	 */
	private void createSummaryLabels() {

		GridBagConstraints rules = new GridBagConstraints();

		rules.insets = new Insets(0, 30, 5, 30);
		rules.fill = GridBagConstraints.NONE;
		rules.anchor = GridBagConstraints.CENTER;

		addSummaryItem(rules, 0, "Total ventas",
				totalSalesLabelTitle = new CustomLabel("Total ventas", ManagerFonts.BODY, Font.BOLD),
				totalSalesLabelValue = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN));
		addSummaryItem(rules, 1, "Subtotal",
				subtotalLabelTitle = new CustomLabel("Subtotal", ManagerFonts.BODY, Font.BOLD),
				subtotalLabelValue = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN));
		addSummaryItem(rules, 2, "Descuentos",
				discountLabelTitle = new CustomLabel("Descuentos", ManagerFonts.BODY, Font.BOLD),
				discountLabelValue = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN));
		addSummaryItem(rules, 3, "Total general",
				grandTotalLabelTitle = new CustomLabel("Total general", ManagerFonts.BODY, Font.BOLD),
				grandTotalLabelValue = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN));
	}
	
	/**
	 * Agrega un indicador de resumen al panel.
	 *
	 * @param rules      restricciones de GridBagLayout
	 * @param column     columna donde será ubicado
	 * @param title      etiqueta descriptiva
	 * @param titleLabel componente del título
	 * @param valueLabel componente que mostrará el valor
	 */
	private void addSummaryItem(GridBagConstraints rules, int column, String title, CustomLabel titleLabel,
			CustomLabel valueLabel) {

		rules.gridx = column;
		rules.gridy = 0;

		summaryPanel.add(titleLabel, rules);

		rules.gridy = 1;

		summaryPanel.add(valueLabel, rules);
	}
    
	/**
	 * Configura la apariencia de los indicadores del resumen.
	 *
	 * Establece colores, tamaños, alineación e iconos para cada uno de los
	 * componentes del panel de resumen.
	 */
	private void configureSummaryLabels() {

		// Configurar etiquetas de valores.
		
		configureSummaryValue(totalSalesLabelValue, ThemeManager.getColors().getSecondaryColor());
		configureSummaryValue(subtotalLabelValue, ThemeManager.getColors().getSecondaryColor());
		configureSummaryValue(discountLabelValue, ThemeManager.getColors().getDiscountLabelColor());
		configureSummaryValue(grandTotalLabelValue, ThemeManager.getColors().getSubtotalLabelColor());

		// Configurar etiquetas de títulos.
		configureSummaryTitle(totalSalesLabelTitle,
				Icons.totalSales(ThemeManager.getColors().getLabelForegroundColor(), ManagerFonts.SUBTITLE));
		configureSummaryTitle(subtotalLabelTitle,
				Icons.subtotal(ThemeManager.getColors().getLabelForegroundColor(), ManagerFonts.SUBTITLE));
		configureSummaryTitle(discountLabelTitle,
				Icons.discount(ThemeManager.getColors().getLabelForegroundColor(), ManagerFonts.SUBTITLE));
		configureSummaryTitle(grandTotalLabelTitle,
				Icons.grandTotal(ThemeManager.getColors().getLabelForegroundColor(), ManagerFonts.SUBTITLE));
	}

	/**
	 * Configura la apariencia de una etiqueta que muestra un valor del resumen.
	 *
	 * @param label      etiqueta a configurar.
	 * @param background color de fondo.
	 */
	private void configureSummaryValue(CustomLabel label, Color background) {

		label.setOpaque(true);
		label.setBackground(background);
		label.setPreferredSize(new Dimension(220, 50));
		label.setHorizontalAlignment(SwingConstants.CENTER);
	}

	/**
	 * Configura la apariencia de una etiqueta de título del resumen.
	 *
	 * @param label etiqueta del título.
	 * @param icon  icono que será mostrado.
	 */
	private void configureSummaryTitle(CustomLabel label, Icon icon) {
		label.setIcon(icon);
		label.setIconTextGap(10);
	}
    
    private void initComponents() {
        initTitlePanel();
        initTablePanel();
        initSummaryPanel();
    }
    
	/**
	 * Carga el historial de ventas en la tabla.
	 *
	 * Elimina todas las filas existentes y agrega nuevamente cada una de las ventas
	 * recibidas. Este método se utiliza cada vez que el historial es actualizado
	 * desde el presenter.
	 *
	 * @param sales lista de ventas que se mostrarán en la tabla.
	 */
	public void loadTable(ArrayList<NewSaleModel> sales) {

		DefaultTableModel model = (DefaultTableModel) salesTable.getModel();

		// Eliminar el contenido actual de la tabla.
		model.setRowCount(0);

		// Agregar cada venta.
		for (NewSaleModel sale : sales) {
			model.addRow(new Object[] { sale.getInvoiceNumber(), sale.getDate(), sale.getCustomer(),
					sale.getTotalProducts(), MoneyFormatter.formatCurrency(sale.getSubtotal()),
					MoneyFormatter.formatCurrency(sale.getDiscount()),
					MoneyFormatter.formatCurrency(sale.getTotal()) });
		}
	}
    
	/**
	 * Actualiza la cantidad total de ventas mostradas en el resumen.
	 *
	 * @param value número total de ventas registradas.
	 */
	public void setTotalSales(int value) {
		totalSalesLabelValue.setText(String.valueOf(value));
	}

	/**
	 * Actualiza el subtotal acumulado de todas las ventas.
	 *
	 * @param value subtotal general de las ventas.
	 */
	public void setSubtotal(double value) {
		subtotalLabelValue.setText(MoneyFormatter.formatCurrency(value));
	}

	/**
	 * Actualiza el total de descuentos aplicados en las ventas.
	 *
	 * @param value descuentos acumulados.
	 */
	public void setDiscounts(double value) {
		discountLabelValue.setText(MoneyFormatter.formatCurrency(value));
	}

	/**
	 * Actualiza el total general mostrado en el resumen.
	 *
	 * @param value total final de las ventas.
	 */
	public void setGrandTotal(double value) {
		grandTotalLabelValue.setText(MoneyFormatter.formatCurrency(value));
	}

	/**
	 * Asigna el presenter encargado de la lógica de esta vista.
	 *
	 * @param presenter presenter del historial de ventas.
	 */
	public void setPresenter(SalesHistoryPresenter presenter) {
		this.presenter = presenter;
	}

}
