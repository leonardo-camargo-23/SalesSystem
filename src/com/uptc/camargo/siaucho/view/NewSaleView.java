package com.uptc.camargo.siaucho.view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;

import com.uptc.camargo.siaucho.enums.PaymentMethod;
import com.uptc.camargo.siaucho.presenter.NewSalePresenter;
import com.uptc.camargo.siaucho.utils.MoneyFormatter;
import com.uptc.camargo.siaucho.utils.NumberFilter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

/**
 * Ventana encargada de registrar una nueva venta.
 *
 * Permite ingresar la información general de la factura, agregar productos,
 * seleccionar el método de pago, visualizar el resumen económico de la venta y
 * confirmar su registro en el sistema.
 */
public class NewSaleView extends JFrame {

	// =========================================================
	// PANELES PRINCIPALES
	// =========================================================

	// Panel principal de la ventana
	private JPanel principalPanel;

	// Panel que contiene la información general de la factura
	private JPanel headerPanel;

	// Panel para agregar productos a la venta
	private JPanel searchPanel;

	// Panel que contiene la tabla de productos
	private JPanel productsPanel;

	// Panel con el resumen económico de la venta
	private JPanel summaryPanel;

	// Panel que contiene las acciones finales de la venta
	private JPanel actionsPanel;

	// =========================================================
	// INFORMACIÓN GENERAL DE LA VENTA
	// =========================================================

	// Etiqueta de título para el número de factura
	private CustomLabel invoiceNumberTitleLabel;

	// Número de factura generado automáticamente
	private CustomLabel invoiceNumberLabel;

	// Etiqueta de título para la fecha
	private CustomLabel dateTitleLabel;

	// Fecha de la venta
	private CustomLabel dateLabel;

	// Etiqueta de título para el cliente
	private CustomLabel customerTitleLabel;

	// Campo para ingresar el nombre del cliente
	private CustomTextField customerField;

	// Etiqueta de título para el vendedor
	private CustomLabel sellerTitleLabel;

	// Usuario que realiza la venta
	private CustomLabel sellerLabel;

	// =========================================================
	// AGREGADO DE PRODUCTOS
	// =========================================================

	// Botón para abrir el diálogo de selección de productos
	private CustomButton addProductButton;

	// =========================================================
	// TABLA DE PRODUCTOS
	// =========================================================

	// Tabla que muestra los productos agregados a la venta
	private JTable productsTable;

	// Modelo utilizado por la tabla de productos
	private DefaultTableModel tableModel;

	// =========================================================
	// RESUMEN ECONÓMICO
	// =========================================================

	// Etiqueta de título para el subtotal
	private CustomLabel subtotalTitleLabel;

	// Valor del subtotal
	private CustomLabel subtotalLabel;

	// Etiqueta de título para el IVA
	private CustomLabel ivaTitleLabel;

	// Valor del IVA
	private CustomLabel ivaLabel;

	// Etiqueta de título para el descuento
	private CustomLabel discountTitleLabel;

	// Campo para ingresar el descuento
	private CustomTextField discountField;

	// Campo de solo lectura utilizado en modo consulta
	private CustomTextField discountFieldOnlyView;

	// Etiqueta de título para el total
	private CustomLabel totalTitleLabel;

	// Valor total de la venta
	private CustomLabel totalLabel;

	// =========================================================
	// MÉTODO DE PAGO
	// =========================================================

	// Etiqueta de título para el método de pago
	private CustomLabel paymentMethodTitleLabel;

	// Selector del método de pago
	private JComboBox<PaymentMethod> paymentMethodCombo;

	// Etiqueta utilizada para mostrar el método de pago en modo consulta
	private CustomLabel paymentMethodLabel;

	// =========================================================
	// PAGO Y CAMBIO
	// =========================================================

	// Etiqueta de título para el valor recibido
	private CustomLabel amountReceivedTitleLabel;

	// Campo para ingresar el valor recibido
	private CustomTextField amountReceivedField;

	// Campo de solo lectura utilizado en modo consulta
	private CustomTextField amountReceivedFieldOnlyView;

	// Etiqueta de título para el cambio
	private CustomLabel changeTitleLabel;

	// Campo que muestra el cambio calculado
	private CustomTextField changeField;

	// =========================================================
	// ACCIONES
	// =========================================================

	// Botón para confirmar y registrar la venta
	private CustomButton generateSaleButton;

	// =========================================================
	// CONTROLADORES
	// =========================================================

	// Presenter encargado de la lógica de la venta
	private NewSalePresenter presenter;

	// Indica si la vista se encuentra cargando información
	private boolean isLoading = false;

	/**
	 * Construye la ventana para registrar una nueva venta.
	 *
	 * Inicializa todos los componentes gráficos, registra los eventos y organiza la
	 * interfaz antes de mostrarla al usuario.
	 */
	public NewSaleView() {

		// Inicializar la ventana
		initVentana();

		// =========================================================
		// PANEL PRINCIPAL
		// =========================================================

		principalPanel = new JPanel(new GridBagLayout());
		principalPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

		add(principalPanel);

		// =========================================================
		// CREAR COMPONENTES
		// =========================================================

		initHeaderPanel();
		initSearchPanel();
		initProductsPanel();
		initSummaryPanel();
		initActionsPanel();

		// =========================================================
		// REGISTRAR EVENTOS
		// =========================================================

		initListeners();

		// =========================================================
		// ORGANIZAR COMPONENTES
		// =========================================================

		addPanelsToPrincipalPanel();
	}

	/**
	 * Crea el panel que contiene la información general de la venta.
	 *
	 * En este panel se muestran los datos principales de la factura, como el número
	 * de factura, la fecha, el cliente y el vendedor responsable de la operación.
	 */
	private void initHeaderPanel() {

		// =========================================================
		// PANEL DE INFORMACIÓN GENERAL
		// =========================================================

		headerPanel = new JPanel(new GridBagLayout());
		headerPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
		headerPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

		GridBagConstraints rules;

		// =========================================================
		// NÚMERO DE FACTURA
		// =========================================================

		invoiceNumberTitleLabel = new CustomLabel("Factura:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 0;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.WEST;
		headerPanel.add(invoiceNumberTitleLabel, rules);

		invoiceNumberLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 0;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.WEST;
		headerPanel.add(invoiceNumberLabel, rules);

		// =========================================================
		// FECHA
		// =========================================================

		dateTitleLabel = new CustomLabel("Fecha:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 2;
		rules.gridy = 0;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.EAST;
		headerPanel.add(dateTitleLabel, rules);

		dateLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 3;
		rules.gridy = 0;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.EAST;
		headerPanel.add(dateLabel, rules);

		// =========================================================
		// CLIENTE
		// =========================================================

		customerTitleLabel = new CustomLabel("Cliente:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 1;
		rules.weightx = 0;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.WEST;
		headerPanel.add(customerTitleLabel, rules);

		customerField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 1;
		rules.weightx = 1.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);
		headerPanel.add(customerField, rules);

		// =========================================================
		// VENDEDOR
		// =========================================================

		sellerTitleLabel = new CustomLabel("Vendedor:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 2;
		rules.gridy = 1;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.EAST;
		headerPanel.add(sellerTitleLabel, rules);

		sellerLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 3;
		rules.gridy = 1;
		rules.insets = new Insets(5, 5, 5, 5);
		rules.anchor = GridBagConstraints.EAST;
		headerPanel.add(sellerLabel, rules);
	}

	/**
	 * Crea el panel que permite agregar productos a la venta.
	 *
	 * Contiene el botón encargado de abrir el diálogo de selección de productos
	 * disponibles en el inventario.
	 */
	private void initSearchPanel() {

		// =========================================================
		// PANEL DE BÚSQUEDA
		// =========================================================

		searchPanel = new JPanel(new GridBagLayout());
		searchPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
		searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

		GridBagConstraints rules = new GridBagConstraints();

		// =========================================================
		// BOTÓN AGREGAR PRODUCTO
		// =========================================================

		addProductButton = new CustomButton("Agregar producto", ManagerFonts.BODY, Font.BOLD);
		addProductButton
				.setIcon(Icons.addProduct(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
		addProductButton.setIconTextGap(10);

		rules.gridx = 0;
		rules.gridy = 0;
		rules.weightx = 1.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		searchPanel.add(addProductButton, rules);
	}

	/**
	 * Inicializa el panel que contiene los productos agregados a la venta.
	 *
	 * Este panel incluye una tabla donde se muestran todos los productos
	 * seleccionados para la venta junto con su cantidad, precio unitario y
	 * subtotal.
	 *
	 * La tabla se configura en modo de solo lectura y se agrega dentro de un
	 * JScrollPane para permitir el desplazamiento cuando existan muchos productos.
	 */
	private void initProductsPanel() {

		// =========================================================
		// PANEL DE PRODUCTOS
		// =========================================================

		// Crear el panel que contendrá la tabla de productos
		productsPanel = new JPanel(new GridBagLayout());
		productsPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
		productsPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

		// =========================================================
		// MODELO DE LA TABLA
		// =========================================================

		// Crear el modelo con las columnas de la tabla
		tableModel = new DefaultTableModel(new Object[] { "Producto", "Cantidad", "Precio uni", "Subtotal" }, 0) {

			@Override
			public boolean isCellEditable(int row, int column) {
				// Evita que el usuario modifique las celdas
				return false;
			}
		};

		// =========================================================
		// TABLA DE PRODUCTOS
		// =========================================================

		// Crear la tabla utilizando el modelo
		productsTable = new JTable(tableModel);

		// Configurar la fuente utilizada en las filas
		productsTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));

		// Definir la altura de cada fila
		productsTable.setRowHeight(30);

		// Permitir únicamente la selección de una fila
		productsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		// Configurar la fuente del encabezado
		productsTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));

		// Impedir que el usuario reorganice las columnas
		productsTable.getTableHeader().setReorderingAllowed(false);

		// Ajustar automáticamente el ancho de las columnas
		productsTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

		// =========================================================
		// SCROLL Y POSICIÓN
		// =========================================================

		// Crear el contenedor con desplazamiento
		JScrollPane scrollPane = new JScrollPane(productsTable);

		// Definir la posición del scroll dentro del panel
		GridBagConstraints rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 0;
		rules.weightx = 1.0;
		rules.weighty = 1.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		// Agregar la tabla al panel
		productsPanel.add(scrollPane, rules);
	}

	/**
	 * Inicializa el panel que muestra el resumen económico de la venta.
	 *
	 * Este panel contiene toda la información relacionada con los valores de la
	 * venta, incluyendo el subtotal, IVA, descuento, total, método de pago, valor
	 * recibido y cambio.
	 *
	 * Además, registra los eventos necesarios para actualizar automáticamente los
	 * totales y el cambio cuando el usuario modifica los valores correspondientes.
	 */
	private void initSummaryPanel() {

		summaryPanel = new JPanel(new GridBagLayout());
		summaryPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
		summaryPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

		// Subtotal //

		subtotalTitleLabel = new CustomLabel("Subtotal:", ManagerFonts.BODY, Font.BOLD);

		GridBagConstraints rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 0;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.4;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(subtotalTitleLabel, rules);

		subtotalLabel = new CustomLabel("$0", ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 0;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.6;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(subtotalLabel, rules);

		// IVA //

		ivaTitleLabel = new CustomLabel("IVA:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 1;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.4;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(ivaTitleLabel, rules);

		ivaLabel = new CustomLabel("$0", ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 1;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.6;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(ivaLabel, rules);

		// Descuento //

		discountTitleLabel = new CustomLabel("Descuento:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 2;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.4;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(discountTitleLabel, rules);

		discountField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		// Permite ingresar únicamente valores numéricos
		((AbstractDocument) discountField.getDocument()).setDocumentFilter(new NumberFilter());

		// Recalcula automáticamente el total cuando cambia el descuento
		discountField.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) {
				update();
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				update();
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				update();
			}

			private void update() {
				presenter.updateTotals();
				presenter.calculateChange();
			}
		});

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 2;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.6;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(discountField, rules);

		discountFieldOnlyView = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 2;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.6;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(discountFieldOnlyView, rules);

		discountFieldOnlyView.setVisible(this.isLoading);

		// Total //

		totalTitleLabel = new CustomLabel("Total:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 3;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.4;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(totalTitleLabel, rules);

		totalLabel = new CustomLabel("$0", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 3;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.6;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(totalLabel, rules);

		// Método de pago //

		paymentMethodTitleLabel = new CustomLabel("Método de pago:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 4;
		rules.weightx = 0.4;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(paymentMethodTitleLabel, rules);

		paymentMethodCombo = new JComboBox<>(PaymentMethod.values());
		paymentMethodCombo.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 4;
		rules.weightx = 0.6;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(paymentMethodCombo, rules);

		paymentMethodLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 4;
		rules.weightx = 0.6;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(paymentMethodLabel, rules);

		paymentMethodCombo.setVisible(true);
		paymentMethodLabel.setVisible(false);

		// =====================
		// RECIBIDO (FILA 5)
		// =====================

		amountReceivedTitleLabel = new CustomLabel("Recibido:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 5;
		rules.weightx = 0.4;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(amountReceivedTitleLabel, rules);

		// campo recibido (
		amountReceivedField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		((AbstractDocument) amountReceivedField.getDocument()).setDocumentFilter(new NumberFilter());
		amountReceivedField.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) {
				updateChange();
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				updateChange();
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				updateChange();
			}

			private void updateChange() {
				presenter.calculateChange();
			}
		});

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 5;
		rules.weightx = 0.6;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(amountReceivedField, rules);

		amountReceivedFieldOnlyView = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 5;
		rules.weightx = 0.6;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(amountReceivedFieldOnlyView, rules);

		amountReceivedFieldOnlyView.setVisible(this.isLoading);

		// =====================
		// CAMBIO (FILA 6)
		// =====================

		changeTitleLabel = new CustomLabel("Cambio:", ManagerFonts.BODY, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 6;
		rules.weightx = 0.4;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(changeTitleLabel, rules);

		changeField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

		changeField.setEditable(false);
		changeField.setFocusable(false);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 6;
		rules.weightx = 0.6;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(changeField, rules);
	}

	/**
	 * Inicializa los eventos de la interfaz.
	 *
	 * Registra los listeners necesarios para responder a las acciones del usuario,
	 * como el cambio del método de pago, la selección de productos y el registro de
	 * la venta.
	 */
	public void initListeners() {

		// =========================================================
		// MÉTODO DE PAGO
		// =========================================================

		// Actualiza la interfaz cuando cambia el método de pago seleccionado.
		paymentMethodCombo.addActionListener(e -> {
			// Evita ejecutar el evento mientras la vista se está cargando.
			if (isLoading) {
				return;
			}
			updatePaymentUI();
		});

		// =========================================================
		// AGREGAR PRODUCTOS
		// =========================================================

		// Abre el diálogo para seleccionar un producto e incorporarlo a la venta.
		addProductButton.addActionListener(e -> {
			// Crea el diálogo de selección de productos.
			AddProductDialog dialog = new AddProductDialog(this);
			// Carga los productos disponibles.
			presenter.loadProducts(dialog);
			// Muestra el diálogo de forma modal.
			dialog.setVisible(true);
			// Si el usuario seleccionó un producto, se agrega a la venta.
			if (dialog.getSelectedProductId() != null) {
				presenter.addProductToSale(dialog.getSelectedProductId(), dialog.getSelectedQuantity());
			}
		});

		// =========================================================
		// GENERAR VENTA
		// =========================================================

		// Procesa el registro de la venta actual.
		generateSaleButton.addActionListener(e -> {
			// Verifica que exista al menos un producto en la venta.
			if (tableModel.getRowCount() == 0) {
				JOptionPane.showMessageDialog(this, "No puedes procesar la venta sin productos agregados.", "Error",
						JOptionPane.WARNING_MESSAGE);
				return;
			}
			// Envía la información de la venta al presenter para su procesamiento.
			presenter.generateSale(customerField.getText(), getPaymentMethod());
		});
	}

	/**
	 * Inicializa el panel de acciones de la venta.
	 *
	 * Este panel contiene los botones principales relacionados con la transacción,
	 * como el botón para procesar la venta.
	 *
	 * Se usa GridBagLayout para controlar la posición del botón.
	 */
	private void initActionsPanel() {
		// Panel contenedor de acciones
		actionsPanel = new JPanel(new GridBagLayout());
		actionsPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
		// Botón para generar/procesar la venta
		generateSaleButton = new CustomButton("Procesar Venta", ManagerFonts.BODY, Font.BOLD);
		generateSaleButton.setIcon(
				Icons.cashRegister(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
		generateSaleButton.setIconTextGap(10);
		generateSaleButton.setPreferredSize(new Dimension(60, 50));

		// Restricciones de posicionamiento del botón en el panel
		GridBagConstraints rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 0;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 1.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		// Agregar botón al panel de acciones
		actionsPanel.add(generateSaleButton, rules);
	}

	/**
	 * Organiza y agrega todos los paneles principales a `principalPanel` usando
	 * GridBagLayout.
	 *
	 * La interfaz se divide en 5 secciones verticales: 
	 * - headerPanel: encabezado 
	 * - searchPanel: búsqueda de productos 
	 * - productsPanel: tabla de productos 
	 * - summaryPanel: resumen de la venta 
	 * - actionsPanel: botones de acciones
	 */
	private void addPanelsToPrincipalPanel() {

		// Configuración común de restricciones para GridBagLayout
		GridBagConstraints rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 0;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 1.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		// Panel superior: encabezado
		principalPanel.add(headerPanel, rules);

		// Panel de búsqueda de productos
		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 1;
		rules.weightx = 1.0;
		rules.weighty = 0.1;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		principalPanel.add(searchPanel, rules);

		// Panel de productos (tabla principal)
		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 2;
		rules.weightx = 1.0;
		rules.weighty = 0.50;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		principalPanel.add(productsPanel, rules);

		// Panel de resumen (subtotal, total, etc.)
		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 3;
		rules.weightx = 1.0;
		rules.weighty = 0.10;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		principalPanel.add(summaryPanel, rules);

		// Panel de acciones (botones como guardar, cancelar, etc.)
		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 4;
		rules.weightx = 1.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(5, 5, 5, 5);

		principalPanel.add(actionsPanel, rules);
	}

	/**
	 * Configura las propiedades básicas de la ventana.
	 *
	 * Define el título, tamaño, comportamiento al cerrar, posibilidad de
	 * redimensionamiento y posición inicial de la ventana.
	 */
	public void initVentana() {
		// Título mostrado en la barra de la ventana
		setTitle("Nueva Venta");
		// Tamaño de la ventana (ancho × alto)
		setSize(680, 720);
		// Al cerrar la ventana únicamente se libera esta instancia
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		// Impide que el usuario modifique el tamaño de la ventana
		setResizable(false);
		// Centra la ventana en la pantalla
		setLocationRelativeTo(null);
	}

	/**
	 * Agrega una nueva fila a la tabla de productos de la venta.
	 *
	 * @param productName nombre del producto que se va a agregar
	 * @param quantity    cantidad del producto seleccionado
	 * @param price       precio unitario del producto
	 * @param subtotal    resultado de multiplicar cantidad por precio
	 */
	public void addProductRow(String productName, int quantity, double price, double subtotal) {
		tableModel.addRow(new Object[] { productName, quantity, MoneyFormatter.formatCurrency(price),
				MoneyFormatter.formatCurrency(subtotal) });
	}

	// Getters and Setters //

	public String getDate() {
		return dateLabel.getText();
	}

	public String getInvoiceNumber() {
		return invoiceNumberLabel.getText();
	}

	public void setCustumerField(String custumer) {
		this.customerField.setText(custumer);
	}

	public String getSeller() {
		return sellerLabel.getText();
	}

	public void setSeller(String seller) {
		sellerLabel.setText(seller);
	}

	public void setDate(String date) {
		dateLabel.setText(date);
	}

	public void setInvoiceNumber(String invoiceNumber) {
		invoiceNumberLabel.setText(invoiceNumber);
	}

	public void setSubtotal(double subtotal) {
		subtotalLabel.setText(MoneyFormatter.formatCurrency(subtotal));
	}

	public void setIva(double iva) {
		ivaLabel.setText(MoneyFormatter.formatCurrency(iva));
	}

	public void setTotal(double total) {
		totalLabel.setText(MoneyFormatter.formatCurrency(total));
	}

	/**
	 * Obtiene el valor del descuento ingresado
	 *
	 * @return descuento
	 */
	public double getDiscount() {
		String text = discountField.getText();
		if (text == null || text.trim().isEmpty()) {
			return 0;
		}
		return MoneyFormatter.parse(text);
	}

	/**
	 * Establece el valor del descuento
	 *
	 * @param discount valor del descuento
	 */
	public void setDiscount(double discount) {
		discountFieldOnlyView.setText(MoneyFormatter.formatCurrency(discount));
	}

	public void showMessage(String message) {
		JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
	}

	public void setPresenter(NewSalePresenter presenter) {
		this.presenter = presenter;
	}

	/**
	 * Activa el modo solo visualización de la venta.
	 *
	 * Deshabilita toda la interacción para que la ventana funcione únicamente como
	 * consulta.
	 */
	public void setViewOnlyMode() {

		// =========================
		// CAMPOS NO EDITABLES
		// =========================
		customerField.setEditable(false);
		customerField.setFocusable(false);

		// =========================
		// BOTONES DESHABILITADOS
		// =========================
		addProductButton.setEnabled(false);
		generateSaleButton.setEnabled(false);

		// =========================
		// TABLA SOLO LECTURA
		// =========================
		productsTable.setEnabled(false);
		productsTable.setRowSelectionAllowed(false);

		// =========================
		// OPCIONAL: CAMBIAR LOOK VISUAL
		// =========================
		addProductButton.setVisible(false);
		generateSaleButton.setVisible(false);

		// =========================
		// OPCIONAL: CAMBIAR TÍTULO DE VENTANA
		// =========================
		paymentMethodCombo.setVisible(false);
		paymentMethodLabel.setVisible(true);

		amountReceivedField.setVisible(false);

		amountReceivedFieldOnlyView.setVisible(true);
		amountReceivedFieldOnlyView.setEditable(false);
		amountReceivedFieldOnlyView.setFocusable(false);

		discountField.setVisible(false);

		discountFieldOnlyView.setVisible(true);
		discountFieldOnlyView.setEditable(false);
		discountFieldOnlyView.setFocusable(false);

		setTitle("Venta (Solo Visualización)");
	}

	/**
	 * Obtiene el método de pago seleccionado.
	 *
	 * @return método de pago seleccionado
	 */
	public PaymentMethod getPaymentMethod() {
		return (PaymentMethod) paymentMethodCombo.getSelectedItem();
	}

	/**
	 * Obtiene el valor recibido por el cliente.
	 *
	 * Convierte el contenido del campo de texto a un valor numérico. Si el
	 * contenido no puede convertirse, retorna {@code 0}.
	 *
	 * @return valor recibido por el cliente.
	 */
	public double getAmountReceived() {
		try {
			return MoneyFormatter.parse(amountReceivedField.getText());
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * Establece el valor recibido en la vista de solo lectura.
	 *
	 * @param amountReceived valor recibido por el cliente.
	 */
	public void setAmountReceived(double amountReceived) {
		amountReceivedFieldOnlyView.setText(MoneyFormatter.formatCurrency(amountReceived));
	}

	/**
	 * Obtiene el cambio calculado para la venta.
	 *
	 * Convierte el contenido del campo de texto a un valor numérico. Si el
	 * contenido no puede convertirse, retorna {@code 0}.
	 *
	 * @return valor del cambio.
	 */
	public double getChange() {
		try {
			return MoneyFormatter.parse(changeField.getText());
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * Actualiza el valor del cambio mostrado al usuario.
	 *
	 * @param change cambio calculado para la venta.
	 */
	public void setChange(double change) {
		changeField.setText(MoneyFormatter.formatCurrency(change));
	}

	/**
	 * Establece el método de pago en modo de solo lectura.
	 *
	 * Además sincroniza el {@code JComboBox} para mantener ambos componentes con el
	 * mismo valor cuando la vista se reutiliza.
	 *
	 * @param method método de pago utilizado en la venta.
	 */
	public void setPaymentMethod(String method) {
		paymentMethodLabel.setText(method);
		paymentMethodCombo.setSelectedItem(method);
	}

	/**
	 * Actualiza la interfaz según el método de pago seleccionado.
	 *
	 * Si el método de pago es efectivo, muestra los controles necesarios para
	 * ingresar el valor recibido y visualizar el cambio. En cualquier otro caso,
	 * estos componentes permanecen ocultos.
	 */
	private void updatePaymentUI() {

		boolean cash = paymentMethodCombo.getSelectedItem() == PaymentMethod.CASH;

		amountReceivedTitleLabel.setVisible(cash);
		amountReceivedField.setVisible(cash);
		changeTitleLabel.setVisible(cash);
		changeField.setVisible(cash);
	}

	/**
	 * Indica si la vista se encuentra en proceso de carga.
	 *
	 * Este indicador permite evitar la ejecución de eventos mientras se inicializan
	 * los componentes de la interfaz.
	 *
	 * @param isLoading {@code true} si la vista se está cargando; {@code false} en
	 *                  caso contrario.
	 */
	public void setLoading(boolean isLoading) {
		this.isLoading = isLoading;
	}

}
