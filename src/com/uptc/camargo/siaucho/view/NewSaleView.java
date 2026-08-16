package com.uptc.camargo.siaucho.view;

import java.awt.CardLayout;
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
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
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
 *
 * La interfaz se organiza en dos columnas, sin encabezado superior: a la
 * izquierda toda la información de la venta (factura, fecha, cliente,
 * vendedor, resumen económico y acciones) y a la derecha la búsqueda y la
 * tabla de productos.
 */
public class NewSaleView extends JFrame {

    // =========================================================
    // COLORES DE ACENTO
    // =========================================================

    // Color de acento utilizado en resaltados y enlaces
    private static final Color ACCENT_COLOR = new Color(0x2F6FED);

    // Color de fondo utilizado para resaltar la fila del total
    private static final Color TOTAL_BACKGROUND = new Color(0xE9F0FE);

    // =========================================================
    // DIMENSIONES DE CAMPOS
    // =========================================================

    // Alto estándar para todos los campos de texto editables.
    // Debe ser menor a la altura del botón "Procesar Venta" (50px).
    private static final int FIELD_HEIGHT = 42;

    // =========================================================
    // PANELES PRINCIPALES
    // =========================================================

    // Panel principal de la ventana
    private JPanel principalPanel;

    // Columna izquierda: información general, resumen económico y acciones
    private JPanel leftColumnPanel;

    // Columna derecha: búsqueda de productos y tabla
    private JPanel rightColumnPanel;

    // Panel que contiene la información general de la factura
    private JPanel infoPanel;

    // Etiqueta con el título de la sección de productos
    private CustomLabel productsTitleLabel;

    // Panel para agregar productos a la venta
    private JPanel searchPanel;

    // Panel que contiene la tabla de productos (con CardLayout: tabla / estado vacío)
    private JPanel productsPanel;

    // Tarjeta con la tabla de productos
    private JPanel productsTableCard;

    // Tarjeta que se muestra cuando no hay productos agregados
    private JPanel productsEmptyCard;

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
        principalPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        add(principalPanel);

        // =========================================================
        // CREAR COMPONENTES
        // =========================================================

        initInfoPanel();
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
     * Aplica el alto estándar de campo ({@link #FIELD_HEIGHT}) a un
     * {@link CustomTextField}, dejando el ancho libre para que el
     * {@link GridBagLayout} lo estire con {@code fill = HORIZONTAL}.
     *
     * @param field campo de texto al que se le fija la altura estándar
     */
    private void applyStandardFieldSize(CustomTextField field) {
        Dimension size = new Dimension(field.getPreferredSize().width, FIELD_HEIGHT);
        field.setPreferredSize(size);
        field.setMinimumSize(size);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, FIELD_HEIGHT));
    }

    /**
     * Crea el panel que contiene la información general de la venta.
     *
     * En este panel se muestran los datos principales de la factura, como el número
     * de factura, la fecha, el cliente y el vendedor responsable de la operación.
     *
     * Este panel forma parte de la columna izquierda, junto con el resumen
     * económico ({@code summaryPanel}), por lo que ambos comparten el mismo color
     * de fondo y no llevan un borde visible entre ellos.
     */
    private void initInfoPanel() {

        // =========================================================
        // PANEL DE INFORMACIÓN GENERAL
        // =========================================================

        infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(ThemeManager.getColors().getSecondaryColor());
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        GridBagConstraints rules;

        // =========================================================
        // FACTURA Y FECHA (MISMA FILA)
        // =========================================================

        invoiceNumberTitleLabel = new CustomLabel("Factura:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.insets = new Insets(4, 6, 4, 6);
        rules.anchor = GridBagConstraints.WEST;
        infoPanel.add(invoiceNumberTitleLabel, rules);

        invoiceNumberLabel = new CustomLabel("", ManagerFonts.BODY, Font.BOLD);
        invoiceNumberLabel.setForeground(ACCENT_COLOR);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.weightx = 1.0;
        rules.insets = new Insets(4, 6, 4, 6);
        rules.anchor = GridBagConstraints.WEST;
        infoPanel.add(invoiceNumberLabel, rules);

        dateTitleLabel = new CustomLabel("Fecha:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 0;
        rules.insets = new Insets(4, 16, 4, 6);
        rules.anchor = GridBagConstraints.EAST;
        infoPanel.add(dateTitleLabel, rules);

        dateLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 0;
        rules.insets = new Insets(4, 6, 4, 6);
        rules.anchor = GridBagConstraints.EAST;
        infoPanel.add(dateLabel, rules);

        // =========================================================
        // CLIENTE
        // =========================================================

        customerTitleLabel = new CustomLabel("Cliente:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.insets = new Insets(4, 6, 4, 6);
        rules.anchor = GridBagConstraints.WEST;
        infoPanel.add(customerTitleLabel, rules);

        customerField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        applyStandardFieldSize(customerField);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 3;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(4, 6, 4, 6);
        infoPanel.add(customerField, rules);

        // =========================================================
        // VENDEDOR
        // =========================================================

        sellerTitleLabel = new CustomLabel("Vendedor:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.insets = new Insets(4, 6, 4, 6);
        rules.anchor = GridBagConstraints.WEST;
        infoPanel.add(sellerTitleLabel, rules);

        sellerLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 2;
        rules.gridwidth = 3;
        rules.insets = new Insets(4, 6, 4, 6);
        rules.anchor = GridBagConstraints.WEST;
        infoPanel.add(sellerLabel, rules);

        // =========================================================
        // SEPARADOR CON EL RESUMEN ECONÓMICO
        // =========================================================

        JSeparator infoSeparator = new JSeparator();

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 4;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(8, 6, 8, 6);

        infoPanel.add(infoSeparator, rules);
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
        searchPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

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
     * Este panel utiliza un {@link CardLayout} para alternar entre dos estados:
     * la tabla con los productos agregados y una tarjeta de estado vacío que se
     * muestra mientras la venta no tiene productos.
     *
     * La tabla se configura en modo de solo lectura y se agrega dentro de un
     * JScrollPane para permitir el desplazamiento cuando existan muchos productos.
     */
    private void initProductsPanel() {

        // =========================================================
        // PANEL DE PRODUCTOS (CARDLAYOUT)
        // =========================================================

        productsPanel = new JPanel(new CardLayout());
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

        // Alterna entre la tabla y el estado vacío según la cantidad de filas
        tableModel.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                updateProductsViewState();
            }
        });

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
        // TARJETA: TABLA DE PRODUCTOS
        // =========================================================

        productsTableCard = new JPanel(new GridBagLayout());
        productsTableCard.setBackground(ThemeManager.getColors().getSecondaryColor());

        JScrollPane scrollPane = new JScrollPane(productsTable);

        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 5, 5);

        productsTableCard.add(scrollPane, rules);

        // =========================================================
        // TARJETA: ESTADO VACÍO
        // =========================================================

        productsEmptyCard = new JPanel(new GridBagLayout());
        productsEmptyCard.setBackground(ThemeManager.getColors().getSecondaryColor());

        CustomLabel emptyTitleLabel = new CustomLabel("No hay productos agregados", ManagerFonts.SUBTITLE, Font.BOLD);
        emptyTitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        GridBagConstraints emptyRules = new GridBagConstraints();
        emptyRules.gridx = 0;
        emptyRules.gridy = 0;
        emptyRules.insets = new Insets(10, 10, 4, 10);
        emptyRules.anchor = GridBagConstraints.CENTER;

        productsEmptyCard.add(emptyTitleLabel, emptyRules);

        CustomLabel emptySubtitleLabel = new CustomLabel(
                "Haz clic en \u201cAgregar producto\u201d para comenzar la venta", ManagerFonts.BODY, Font.PLAIN);
        emptySubtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        emptyRules = new GridBagConstraints();
        emptyRules.gridx = 0;
        emptyRules.gridy = 1;
        emptyRules.insets = new Insets(0, 10, 10, 10);
        emptyRules.anchor = GridBagConstraints.CENTER;

        productsEmptyCard.add(emptySubtitleLabel, emptyRules);

        // =========================================================
        // AGREGAR TARJETAS AL CARDLAYOUT
        // =========================================================

        productsPanel.add(productsTableCard, "table");
        productsPanel.add(productsEmptyCard, "empty");

        // Estado inicial: sin productos agregados
        updateProductsViewState();
    }

    /**
     * Muestra la tarjeta correspondiente dentro de {@code productsPanel} según la
     * cantidad de filas que tenga actualmente el modelo de la tabla.
     */
    private void updateProductsViewState() {
        CardLayout cardLayout = (CardLayout) productsPanel.getLayout();
        if (tableModel.getRowCount() == 0) {
            cardLayout.show(productsPanel, "empty");
        } else {
            cardLayout.show(productsPanel, "table");
        }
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
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(subtotalTitleLabel, rules);

        subtotalLabel = new CustomLabel("$0", ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(subtotalLabel, rules);

        // IVA //

        ivaTitleLabel = new CustomLabel("IVA:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.4;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(ivaTitleLabel, rules);

        ivaLabel = new CustomLabel("$0", ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(ivaLabel, rules);

        // Descuento //

        discountTitleLabel = new CustomLabel("Descuento:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.4;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(discountTitleLabel, rules);

        discountField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        applyStandardFieldSize(discountField);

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
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(discountField, rules);

        discountFieldOnlyView = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        applyStandardFieldSize(discountFieldOnlyView);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(discountFieldOnlyView, rules);

        discountFieldOnlyView.setVisible(this.isLoading);

        // Separador //

        JSeparator summarySeparator = new JSeparator();

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 2;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(8, 6, 8, 6);

        summaryPanel.add(summarySeparator, rules);

        // Total (fila resaltada) //

        JPanel totalRowPanel = new JPanel(new GridBagLayout());
        totalRowPanel.setBackground(TOTAL_BACKGROUND);

        totalTitleLabel = new CustomLabel("Total:", ManagerFonts.SUBTITLE, Font.BOLD);

        GridBagConstraints totalRules = new GridBagConstraints();
        totalRules.gridx = 0;
        totalRules.gridy = 0;
        totalRules.weightx = 0.4;
        totalRules.fill = GridBagConstraints.BOTH;
        totalRules.insets = new Insets(8, 10, 8, 5);
        totalRowPanel.add(totalTitleLabel, totalRules);

        totalLabel = new CustomLabel("$0", ManagerFonts.SUBTITLE, Font.BOLD);
        totalLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        totalRules = new GridBagConstraints();
        totalRules.gridx = 1;
        totalRules.gridy = 0;
        totalRules.weightx = 0.6;
        totalRules.fill = GridBagConstraints.BOTH;
        totalRules.insets = new Insets(8, 5, 8, 10);
        totalRowPanel.add(totalLabel, totalRules);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.gridwidth = 2;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(6, 6, 6, 6);

        summaryPanel.add(totalRowPanel, rules);

        // Método de pago //

        paymentMethodTitleLabel = new CustomLabel("Método de pago:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 5;
        rules.weightx = 0.4;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(paymentMethodTitleLabel, rules);

        paymentMethodCombo = new JComboBox<>(PaymentMethod.values());
        paymentMethodCombo.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        paymentMethodCombo.setPreferredSize(new Dimension(paymentMethodCombo.getPreferredSize().width, FIELD_HEIGHT));

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 5;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(paymentMethodCombo, rules);

        paymentMethodLabel = new CustomLabel("", ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 5;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(paymentMethodLabel, rules);

        paymentMethodCombo.setVisible(true);
        paymentMethodLabel.setVisible(false);

        // =====================
        // RECIBIDO (FILA 6)
        // =====================

        amountReceivedTitleLabel = new CustomLabel("Recibido:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 6;
        rules.weightx = 0.4;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(amountReceivedTitleLabel, rules);

        // Campo recibido
        amountReceivedField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        applyStandardFieldSize(amountReceivedField);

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
        rules.gridy = 6;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(amountReceivedField, rules);

        amountReceivedFieldOnlyView = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        applyStandardFieldSize(amountReceivedFieldOnlyView);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 6;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(amountReceivedFieldOnlyView, rules);

        amountReceivedFieldOnlyView.setVisible(this.isLoading);

        // =====================
        // CAMBIO (FILA 7)
        // =====================

        changeTitleLabel = new CustomLabel("Cambio:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 7;
        rules.weightx = 0.4;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(changeTitleLabel, rules);

        changeField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        applyStandardFieldSize(changeField);

        changeField.setEditable(false);
        changeField.setFocusable(false);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 7;
        rules.weightx = 0.6;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(4, 6, 4, 6);

        summaryPanel.add(changeField, rules);

        // Línea separadora debajo del campo "Cambio", que respeta el mismo
        // patrón de márgenes que el separador ubicado tras el descuento.
        JSeparator changeSeparator = new JSeparator();

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 8;
        rules.gridwidth = 2;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(8, 6, 4, 6);

        summaryPanel.add(changeSeparator, rules);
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
        generateSaleButton.setPreferredSize(new Dimension(60, 60));

        // Restricciones de posicionamiento del botón en el panel
        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 5, 10, 5);

        // Agregar botón al panel de acciones
        actionsPanel.add(generateSaleButton, rules);
    }

    /**
     * Organiza y agrega todos los paneles principales a `principalPanel` usando
     * GridBagLayout.
     *
     * La interfaz se divide en dos columnas, sin encabezado superior: 
     * - leftColumnPanel: información general (infoPanel), resumen de la venta
     *   (summaryPanel) y acciones (actionsPanel) 
     * - rightColumnPanel: título de la sección (productsTitleLabel), búsqueda de
     *   productos (searchPanel) y tabla (productsPanel)
     */
    private void addPanelsToPrincipalPanel() {

        // =========================================================
        // COLUMNA IZQUIERDA: INFORMACIÓN + RESUMEN + ACCIONES
        // =========================================================

        leftColumnPanel = new JPanel(new GridBagLayout());
        leftColumnPanel.setBackground(ThemeManager.getColors().getSecondaryColor());

        // Línea separadora superior, en el mismo estilo y con los mismos
        // márgenes que la línea ubicada sobre el título "PRODUCTOS" en la
        // columna derecha, para mantener simetría visual entre ambos lados.
        JSeparator leftColumnTopSeparator = new JSeparator();

        GridBagConstraints leftRules = new GridBagConstraints();
        leftRules.gridx = 0;
        leftRules.gridy = 0;
        leftRules.weightx = 1.0;
        leftRules.weighty = 0.0;
        leftRules.fill = GridBagConstraints.HORIZONTAL;
        leftRules.insets = new Insets(10, 5, 15, 5);
        leftColumnPanel.add(leftColumnTopSeparator, leftRules);

        leftRules = new GridBagConstraints();
        leftRules.gridx = 0;
        leftRules.gridy = 1;
        leftRules.weightx = 1.0;
        leftRules.weighty = 0.0;
        leftRules.fill = GridBagConstraints.HORIZONTAL;
        leftColumnPanel.add(infoPanel, leftRules);

        // El resumen económico absorbe todo el espacio vertical restante de la
        // columna; sus propias filas ya reparten ese espacio entre todos los
        // campos (ver initSummaryPanel), para que ocupen todo el largo
        // disponible sin dejar huecos vacíos.
        leftRules = new GridBagConstraints();
        leftRules.gridx = 0;
        leftRules.gridy = 2;
        leftRules.weightx = 1.0;
        leftRules.weighty = 1.0;
        leftRules.fill = GridBagConstraints.BOTH;
        leftColumnPanel.add(summaryPanel, leftRules);

        leftRules = new GridBagConstraints();
        leftRules.gridx = 0;
        leftRules.gridy = 3;
        leftRules.weightx = 1.0;
        leftRules.weighty = 0.0;
        leftRules.fill = GridBagConstraints.HORIZONTAL;
        leftColumnPanel.add(actionsPanel, leftRules);

        // =========================================================
        // COLUMNA DERECHA: TÍTULO + BÚSQUEDA + TABLA
        // =========================================================

        rightColumnPanel = new JPanel(new GridBagLayout());
        rightColumnPanel.setBackground(ThemeManager.getColors().getSecondaryColor());

        // Línea separadora superior del título "PRODUCTOS"
        JSeparator productsTitleTopSeparator = new JSeparator();

        GridBagConstraints rightRules = new GridBagConstraints();
        rightRules.gridx = 0;
        rightRules.gridy = 0;
        rightRules.weightx = 1.0;
        rightRules.weighty = 0.0;
        rightRules.fill = GridBagConstraints.HORIZONTAL;
        rightRules.insets = new Insets(10, 5, 15, 5);
        rightColumnPanel.add(productsTitleTopSeparator, rightRules);

        productsTitleLabel = new CustomLabel("PRODUCTOS", ManagerFonts.SUBTITLE, Font.BOLD);
        productsTitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        rightRules = new GridBagConstraints();
        rightRules.gridx = 0;
        rightRules.gridy = 1;
        rightRules.weightx = 1.0;
        rightRules.weighty = 0.0;
        rightRules.fill = GridBagConstraints.HORIZONTAL;
        rightRules.insets = new Insets(0, 5, 0, 5);
        rightColumnPanel.add(productsTitleLabel, rightRules);

        // Línea separadora inferior del título "PRODUCTOS"
        JSeparator productsTitleBottomSeparator = new JSeparator();

        rightRules = new GridBagConstraints();
        rightRules.gridx = 0;
        rightRules.gridy = 2;
        rightRules.weightx = 1.0;
        rightRules.weighty = 0.0;
        rightRules.fill = GridBagConstraints.HORIZONTAL;
        rightRules.insets = new Insets(10, 5, 15, 5);
        rightColumnPanel.add(productsTitleBottomSeparator, rightRules);

        rightRules = new GridBagConstraints();
        rightRules.gridx = 0;
        rightRules.gridy = 3;
        rightRules.weightx = 1.0;
        rightRules.weighty = 0.0;
        rightRules.fill = GridBagConstraints.HORIZONTAL;
        rightColumnPanel.add(searchPanel, rightRules);

        rightRules = new GridBagConstraints();
        rightRules.gridx = 0;
        rightRules.gridy = 4;
        rightRules.weightx = 1.0;
        rightRules.weighty = 1.0;
        rightRules.fill = GridBagConstraints.BOTH;
        rightColumnPanel.add(productsPanel, rightRules);

        // =========================================================
        // ARMAR EL PANEL PRINCIPAL (SIN ENCABEZADO SUPERIOR)
        // =========================================================

        // Columna izquierda
        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.weightx = 0.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 5, 5, 5);

        principalPanel.add(leftColumnPanel, rules);

        // Columna derecha
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 5, 5, 5);

        principalPanel.add(rightColumnPanel, rules);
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
        // Tamaño mínimo de la ventana, usado como respaldo si no puede maximizarse
        setSize(960, 700);
        // Al cerrar la ventana únicamente se libera esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Permite que el usuario redimensione la ventana una vez maximizada
        setResizable(true);
        // Centra la ventana en la pantalla (respaldo antes de maximizar)
        setLocationRelativeTo(null);
        // Inicia la ventana maximizada ocupando toda la pantalla disponible
        setExtendedState(JFrame.MAXIMIZED_BOTH);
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