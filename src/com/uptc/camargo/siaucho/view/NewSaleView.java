package com.uptc.camargo.siaucho.view;

import java.awt.Color;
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

import com.uptc.camargo.siaucho.presenter.NewSalePresenter;
import com.uptc.camargo.siaucho.utils.MoneyFormatter;
import com.uptc.camargo.siaucho.utils.NumberFilter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

/**
 * Ventana encargada de registrar una nueva venta. Permite seleccionar un
 * cliente, agregar productos, visualizar el resumen de la compra y generar la
 * factura.
 */
public class NewSaleView extends JFrame {

    // Paneles principales //

    // Panel principal de la ventana
    private JPanel principalPanel;

    // Panel con información general de la factura
    private JPanel headerPanel;

    // Panel de búsqueda y agregado de productos
    private JPanel searchPanel;

    // Panel que contiene los productos agregados a la venta
    private JPanel productsPanel;

    // Panel con el resumen de la venta
    private JPanel summaryPanel;

    // Panel con las acciones finales de la venta
    private JPanel actionsPanel;

    // Encabezado de la venta //

    // Etiqueta de título para el número de factura
    private CustomLabel invoiceNumberTitleLabel;

    // Número de factura generado para la venta actual
    private CustomLabel invoiceNumberLabel;

    // Etiqueta de título para la fecha
    private CustomLabel dateTitleLabel;

    // Fecha de creación de la venta
    private CustomLabel dateLabel;

    // Etiqueta de título para el cliente
    private CustomLabel customerTitleLabel;

    // Campo para ingresar el cliente de la venta
    private CustomTextField customerField;

    // Etiqueta de título para el vendedor
    private CustomLabel sellerTitleLabel;

    // Usuario que está realizando la venta
    private CustomLabel sellerLabel;

    // Agregado de productos //

    // Botón para agregar el producto seleccionado a la venta
    private CustomButton addProductButton;

    // Tabla de productos de la venta //

    // Tabla que contiene los productos agregados a la venta
    private JTable productsTable;

    // Modelo de datos utilizado por la tabla de productos
    private DefaultTableModel tableModel;

    // Resumen de la venta //

    // Etiqueta de título para el subtotal
    private CustomLabel subtotalTitleLabel;

    // Valor acumulado antes de impuestos
    private CustomLabel subtotalLabel;

    // Etiqueta de título para el IVA
    private CustomLabel ivaTitleLabel;

    // Valor del IVA calculado sobre la venta
    private CustomLabel ivaLabel;

    // Etiqueta de título para el descuento
    private CustomLabel discountTitleLabel;

    // Valor del descuento aplicado
    private CustomTextField discountField;
    
    private CustomTextField discountFieldOnlyView;

    // Etiqueta de título para el total
    private CustomLabel totalTitleLabel;

    // Valor total a pagar
    private CustomLabel totalLabel;

    // Acciones de la venta //

    // Botón que confirma y registra la venta
    private CustomButton generateSaleButton;
    
    // Método de pago
    private CustomLabel paymentMethodTitleLabel;
    private JComboBox<String> paymentMethodCombo;
    private CustomLabel paymentMethodLabel;

    // Valor recibido
    private CustomLabel amountReceivedTitleLabel;
    private CustomTextField amountReceivedField;
    
    //
    private CustomTextField amountReceivedFieldOnlyView;

    // Cambio
    private CustomLabel changeTitleLabel;
    private CustomTextField changeField;

    private NewSalePresenter presenter;
    
    private boolean isLoading = false;

    public NewSaleView() {

        initVentana();

        // Panel principal con GridBagLayout
        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBorder(new EmptyBorder(10, 20, 20, 20));
        this.add(principalPanel);

        initHeaderPanel();
        initSearchPanel();
        initProductsPanel();
        initSummaryPanel();
        initActionsPanel();
        initListeners();
        addPanelsToPrincipalPanel();

    }

    private void initHeaderPanel() {

        headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        GridBagConstraints rules;

        // Factura //
        
        invoiceNumberTitleLabel = new CustomLabel(
                "Factura:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.WEST;
        headerPanel.add(invoiceNumberTitleLabel, rules);

        invoiceNumberLabel = new CustomLabel(
                "", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.WEST;
        headerPanel.add(invoiceNumberLabel, rules);

        // Fecha //
        
        dateTitleLabel = new CustomLabel(
                "Fecha:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 0;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.EAST;
        headerPanel.add(dateTitleLabel, rules);

        dateLabel = new CustomLabel(
                "", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 0;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.EAST;
        headerPanel.add(dateLabel, rules);

        // Cliente //
        
        customerTitleLabel = new CustomLabel(
                "Cliente:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.WEST;
        headerPanel.add(customerTitleLabel, rules);

        customerField = new CustomTextField(
                ManagerFonts.BODY, Colors.COLOR_BLACK, Colors.COLOR_WHITE, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);
        headerPanel.add(customerField, rules);

        // Vendedor //
        
        sellerTitleLabel = new CustomLabel(
                "Vendedor:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 1;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.EAST;
        headerPanel.add(sellerTitleLabel, rules);

        sellerLabel = new CustomLabel(
                "", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 1;
        rules.insets = new Insets(5, 5, 5, 5);
        rules.anchor = GridBagConstraints.EAST;
        headerPanel.add(sellerLabel, rules);
    }

    private void initSearchPanel() {
        searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        GridBagConstraints rules = new GridBagConstraints();
        
        // Boton agregar producto //
        
        addProductButton = new CustomButton("Agregar producto", ManagerFonts.BODY, Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        addProductButton.setIcon(Icons.addProduct(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        addProductButton.setIconTextGap(10);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);
        searchPanel.add(addProductButton, rules);
    }

    /**
     * Inicializa el panel de productos de la venta.
     *
     * Este panel contiene:
     * - La tabla donde se listan los productos agregados a la venta
     * - El modelo de datos de la tabla (DefaultTableModel)
     * - La configuración del botón para agregar productos mediante un diálogo
     *
     * Se usa GridBagLayout para permitir que la tabla ocupe todo el espacio disponible.
     */
    private void initProductsPanel() {

        // Panel contenedor de productos
        productsPanel = new JPanel(new GridBagLayout());
        productsPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
        productsPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        // Modelo de datos de la tabla de productos
        tableModel = new DefaultTableModel(
                new Object[] { "Producto", "Cantidad", "Precio uni", "Subtotal" }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // bloquea edición
            }
        };

        // Tabla donde se muestran los productos de la venta
        productsTable = new JTable(tableModel);

        // Fuente de las filas
        productsTable.setFont(
                ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY)
        );

        // Altura de las filas
        productsTable.setRowHeight(30);

        // Selección de una sola fila
        productsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        productsTable.getTableHeader().setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );

        // Evita reordenar columnas
        productsTable.getTableHeader()
                .setReorderingAllowed(false);

        // Restricciones del layout para la tabla (ocupa todo el espacio)
        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 5, 5);

        // Se agrega la tabla dentro de un JScrollPane al panel
        productsPanel.add(new JScrollPane(productsTable), rules);
    }

    private void initSummaryPanel() {

        summaryPanel = new JPanel(new GridBagLayout());
        summaryPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // Subtotal //

        subtotalTitleLabel = new CustomLabel("Subtotal:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);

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

        subtotalLabel = new CustomLabel("$0", ManagerFonts.BODY, Colors.COLOR_BLACK, Font.PLAIN);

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

        ivaTitleLabel = new CustomLabel("IVA:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);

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

        ivaLabel = new CustomLabel("$0", ManagerFonts.BODY, Colors.COLOR_BLACK, Font.PLAIN);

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

        discountTitleLabel = new CustomLabel("Descuento:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);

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

        discountField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_BLACK, Colors.COLOR_WHITE,
				Font.PLAIN);
        ((AbstractDocument) discountField.getDocument()).setDocumentFilter(new NumberFilter());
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
        
        discountFieldOnlyView = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_BLACK, Colors.COLOR_WHITE,
				Font.PLAIN);
        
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

        totalTitleLabel = new CustomLabel("Total:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);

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

        totalLabel = new CustomLabel("$0", ManagerFonts.BODY, Colors.COLOR_BLACK, Font.BOLD);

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
 
        paymentMethodTitleLabel = new CustomLabel(
                "Metodo de pago:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.weightx = 0.4;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 5, 5);

        summaryPanel.add(paymentMethodTitleLabel, rules);

        paymentMethodCombo = new JComboBox<>(
                new String[] { "Efectivo", "Transferencia" });
        paymentMethodCombo.setFont(
                ManagerFonts.build(Font.BOLD, ManagerFonts.BODY)
        );

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 4;
        rules.weightx = 0.6;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);

        summaryPanel.add(paymentMethodCombo, rules);
        
        paymentMethodLabel = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_BLACK,
                Font.PLAIN
        );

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

		amountReceivedTitleLabel = new CustomLabel("Recibido:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 5;
		rules.weightx = 0.4;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(amountReceivedTitleLabel, rules);

		// campo recibido (
		amountReceivedField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_BLACK, Colors.COLOR_WHITE,
				Font.PLAIN);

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
		
		amountReceivedFieldOnlyView = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_BLACK, Colors.COLOR_WHITE,
				Font.PLAIN);
		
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

		changeTitleLabel = new CustomLabel("Cambio:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 6;
		rules.weightx = 0.4;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(5, 5, 5, 5);

		summaryPanel.add(changeTitleLabel, rules);

		changeField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_BLACK, new Color(230, 230, 230), Font.PLAIN);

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
    
    public void initListeners() {

        // Listener del combo de método de pago
    	paymentMethodCombo.addActionListener(e -> {
    	    if (isLoading) return;
    	    updatePaymentUI();
    	});

        // Listener del botón para agregar productos a la venta
        addProductButton.addActionListener(e -> {
            // Abre el diálogo para seleccionar un producto
            AddProductDialog dialog = new AddProductDialog(this);
            // Carga los productos disponibles en el diálogo desde el presenter
            presenter.loadProducts(dialog);
            // Muestra el diálogo al usuario (modal)
            dialog.setVisible(true);
            // Si el usuario seleccionó un producto válido, lo agrega a la venta
            if (dialog.getSelectedProductId() != null) {
                presenter.addProductToSale(
                        dialog.getSelectedProductId(),
                        dialog.getSelectedQuantity()
                );
            }
        });

        // Listener del botón para procesar la venta
        generateSaleButton.addActionListener(e -> {
            // Validación: no permitir generar venta sin productos
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "No puedes procesar la venta sin productos agregados.",
                        "Error",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            // Llama al presenter para generar la venta
            // Se envía el cliente y el método de pago seleccionado
            presenter.generateSale(
                    customerField.getText(),
                    this.getPaymentMethod()
            );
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
        generateSaleButton = new CustomButton(
                "Procesar Venta",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        generateSaleButton.setIcon(
                Icons.cashRegister(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE)
        );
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
     * Organiza y agrega todos los paneles principales a `principalPanel`
     * usando GridBagLayout.
     *
     * La interfaz se divide en 5 secciones verticales:
     * - headerPanel:   encabezado
     * - searchPanel:   búsqueda de productos
     * - productsPanel: tabla de productos
     * - summaryPanel:  resumen de la venta
     * - actionsPanel:  botones de acciones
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

    public void initVentana() {
        // Título mostrado en la barra de la ventana
        setTitle("Nueva Venta");
        // Tamaño de la ventana (ancho x alto)
        setSize(680, 720);
        // Al cerrar la ventana solo se destruye esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Impide que el usuario cambie el tamaño de la ventana
        this.setResizable(false);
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
        tableModel.addRow(new Object[] { productName, quantity, MoneyFormatter.formatCurrency(price), MoneyFormatter.formatCurrency(subtotal) });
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
     * Deshabilita toda la interacción para que la ventana
     * funcione únicamente como consulta.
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
        // BLOQUEAR CAMBIO DE DATOS VISUALES
        // =========================
        customerField.setBackground(new Color(230,230,230));
        // =========================
        // OPCIONAL: CAMBIAR TÍTULO DE VENTANA
        // =========================
        paymentMethodCombo.setVisible(false);
        paymentMethodLabel.setVisible(true);
        
        amountReceivedField.setVisible(false);
        
        amountReceivedFieldOnlyView.setVisible(true);
        amountReceivedFieldOnlyView.setEditable(false);
        amountReceivedFieldOnlyView.setFocusable(false);
        amountReceivedFieldOnlyView.setBackground(new Color(230,230,230));
        
        discountField.setVisible(false);
        
        discountFieldOnlyView.setVisible(true);
        discountFieldOnlyView.setEditable(false);
        discountFieldOnlyView.setFocusable(false);
        discountFieldOnlyView.setBackground(new Color(230,230,230));
        
        setTitle("Venta (Solo Visualización)");
    }
	
	/**
	 * obtiene el método de pago seleccionado
	 *
	 * @return método de pago seleccionado
	 */
	public String getPaymentMethod() {
	    return (String) paymentMethodCombo.getSelectedItem();
	}
	
	public double getAmountReceived() {
	    try {
	        return MoneyFormatter.parse(amountReceivedField.getText());
	    } catch (Exception e) {
	        return 0;
	    }
	}

	public void setAmountReceived(double amountReceived) {
		amountReceivedFieldOnlyView.setText(MoneyFormatter.formatCurrency(amountReceived));
	}

	public double getChange() {
	    try {
	        return MoneyFormatter.parse(changeField.getText());
	    } catch (Exception e) {
	        return 0;
	    }
	}

	public void setChange(double change) {
	    changeField.setText(MoneyFormatter.formatCurrency(change));
	}
	
	/**
	 * Establece el método de pago en modo visualización
	 */
	public void setPaymentMethod(String method) {
	    paymentMethodLabel.setText(method);
	    // sincroniza también el combo por si se reutiliza la vista
	    paymentMethodCombo.setSelectedItem(method);
	}
	
	private void updatePaymentUI() {
	    boolean cash = paymentMethodCombo.getSelectedItem().equals("Efectivo");

	    amountReceivedTitleLabel.setVisible(cash);
	    amountReceivedField.setVisible(cash);
	    changeTitleLabel.setVisible(cash);
	    changeField.setVisible(cash);
	}

	public void setLoading(boolean isLoading) {
		this.isLoading = isLoading;
	}

}
