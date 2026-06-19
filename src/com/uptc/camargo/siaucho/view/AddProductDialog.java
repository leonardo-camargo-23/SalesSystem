package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import java.awt.Dimension;

import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.utils.MoneyFormatter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * Ventana utilizada para buscar y seleccionar un producto
 * que será agregado a una venta.
 * 
 * Permite:
 * - Visualizar productos disponibles.
 * - Seleccionar un único producto.
 * - Indicar la cantidad deseada.
 * - Confirmar o cancelar la selección.
 */
public class AddProductDialog extends JDialog {

    // Campo utilizado para realizar búsquedas de productos
    private CustomTextField searchField;

    // Tabla que muestra los productos disponibles
    private JTable productsTable;

    // Modelo de datos de la tabla
    private DefaultTableModel tableModel;

    // Selector numérico para indicar la cantidad del producto
    private JSpinner quantitySpinner;

    private JPanel buttonsPanel;
    
    // Botón para confirmar la selección
    private CustomButton addButton;

    // Botón para cancelar la operación
    private CustomButton cancelButton;

    // Identificador del producto seleccionado
    private Integer selectedProductId;
    
    private JPanel quantityPanel;
    
    // Identificador de la cantidad
    private CustomLabel quantityLabel;
    
    // Cantidad seleccionada para el producto
    private Integer selectedQuantity;

    /**
     * Constructor de la ventana.
     *
     * @param parent ventana padre desde la cual se abre el diálogo
     */
    public AddProductDialog(Frame parent) {

        // true = ventana modal (bloquea la ventana padre)
        super(parent, "Agregar Producto", true);

        // Color de fondo general del diálogo
        getContentPane().setBackground(Colors.COLOR_CREAM);

        initComponents();

        setSize(700, 550);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    /**
     * Inicializa todos los componentes gráficos de la ventana.
     */
    private void initComponents() {
        // Layout principal de la ventana
        setLayout(new BorderLayout());
        // Panel central que contiene búsqueda, tabla y cantidad
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints rules;

        // Campo de búsqueda //

        searchField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY,Colors.COLOR_WHITE, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(searchField, rules);

        // Tabla de productos //

        tableModel = new DefaultTableModel(
                new Object[] { "ID", "Producto", "Precio", "Stock" },
                0) {

            /**
             * Impide que las celdas de la tabla sean editables.
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productsTable = new JTable(tableModel);
        // Color de fondo de la cabecera
        productsTable.getTableHeader().setBackground(
                Colors.COLOR_OLIVE_GREEN);
        // Color del texto de la cabecera
        productsTable.getTableHeader().setForeground(
                Colors.COLOR_WHITE);
        productsTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.SUBTITLE));

        // Solo permite seleccionar una fila a la vez
        productsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);
        // Impide mover columnas arrastrándolas
        productsTable.getTableHeader()
                .setReorderingAllowed(false);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(new JScrollPane(productsTable), rules);

        // Selector de cantidad //

        quantityPanel = new JPanel();
        quantityPanel.setBackground(Colors.COLOR_CREAM);
        quantityLabel = new CustomLabel("Cantidad:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        quantitySpinner = new JSpinner(
                new SpinnerNumberModel(
                        1, // valor inicial
                        1, // mínimo
                        9999, // máximo
                        1 // incremento
                ));
		// Impedir escritura manual
		JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) quantitySpinner.getEditor();

		editor.getTextField().setEditable(false);
		editor.getTextField().setFocusable(false);
        quantitySpinner.setPreferredSize(new Dimension(80, 30));

        quantityPanel.add(quantityLabel);
        quantityPanel.add(quantitySpinner);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.anchor = GridBagConstraints.WEST;
        rules.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(quantityPanel, rules);

        // Botones de acción //

        buttonsPanel = new JPanel();
        addButton = new CustomButton(
                "Agregar",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD);
        cancelButton = new CustomButton(
                "Cancelar",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD);

        buttonsPanel.add(cancelButton);
        buttonsPanel.add(addButton);
    
        // Colores de fondo de los paneles
        mainPanel.setBackground(Colors.COLOR_CREAM);
        buttonsPanel.setBackground(Colors.COLOR_CREAM);

        // Agrega los paneles al diálogo
        add(mainPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);

        // Inicializa los eventos de la ventana
        initListeners();
    }

    /**
     * Inicializa los eventos de la ventana.
     */
    private void initListeners() {
        // Evento del botón Agregar
        addButton.addActionListener(e -> {
            // Obtiene la fila seleccionada
            int row = productsTable.getSelectedRow();
            // Si no hay selección, muestra mensaje
            if (row == -1) {
                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un producto");
                return;
            }
            // Obtiene el ID del producto seleccionado
            selectedProductId = Integer.parseInt(
                    tableModel.getValueAt(row, 0).toString());
            // Obtiene la cantidad seleccionada
            selectedQuantity = (Integer) quantitySpinner.getValue();           
            // Cierra la ventana
            dispose();
        });
        // Evento del botón Cancelar
        cancelButton.addActionListener(e -> dispose());
    }

    /**
     * Agrega una fila de producto a la tabla.
     * 
     * @param id    identificador del producto
     * @param name  nombre del producto
     * @param price precio unitario
     * @param stock stock disponible
     */
    public void addProductRow(int id, String name, double price, int stock) {
        tableModel.addRow(new Object[] { id, name, MoneyFormatter.formatCurrency(price), stock });
    }

    /**
     * Retorna el ID del producto seleccionado.
     * 
     * @return ID del producto o null si no se seleccionó ninguno
     */
    public Integer getSelectedProductId() {
        return selectedProductId;
    }

    /**
     * Retorna la cantidad seleccionada.
     * 
     * @return cantidad elegida por el usuario
     */
    public Integer getSelectedQuantity() {
        return selectedQuantity;
    }

    /**
     * Obtiene el texto escrito en el campo de búsqueda.
     * 
     * @return texto ingresado por el usuario
     */
    public String getSearchText() {
        return searchField.getText();
    }
    
}
