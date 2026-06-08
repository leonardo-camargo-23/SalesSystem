package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.presenter.SalesHistoryPresenter;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class SalesHistoryView extends JFrame {
    
    SalesHistoryPresenter presenter;
    
    // PANEL PRINCIPAL //
    
    private JPanel mainPanel; 

    // PANEL DE TÍTULO //

    private JPanel titlePanel;       // Panel superior con el título
    private CustomLabel titleLabel;  // Título: "Historial de Ventas"

    // PANEL DE TABLA //

    private JPanel tablePanel;           // Panel que contiene la tabla de ventas
    private JTable salesTable;           // Tabla principal de historial de ventas
    private JScrollPane tableScrollPane; // Scroll para la tabla

    private String[] tableColumns;       // Columnas de la tabla de ventas

    // PANEL DE RESUMEN //

    private JPanel summaryPanel;                // Panel inferior con totales generales

    private CustomLabel totalSalesLabelTitle;   // Título: Total ventas
    private CustomLabel totalSalesLabelValue;   // Valor total de ventas

    private CustomLabel subtotalLabelTitle;     // Título: Subtotal
    private CustomLabel subtotalLabelValue;     // Valor subtotal

    private CustomLabel discountLabelTitle;     // Título: Descuentos
    private CustomLabel discountLabelValue;     // Valor descuentos

    private CustomLabel grandTotalLabelTitle;   // Título: Total general
    private CustomLabel grandTotalLabelValue;   // Valor total final
    
    public SalesHistoryView() {
        configureWindow();
        // Panel principal que contendrá todos los componentes de la vista
        mainPanel = new JPanel(new BorderLayout(15, 15));
        // Margen interno
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        // Color de fondo
        mainPanel.setBackground(Colors.COLOR_CREAM);
        initComponents();
        // Se asigna como contenido principal del JFrame
        this.add(mainPanel);
    }
    
    private void configureWindow() {
        // Título de la ventana
        setTitle("Sales History");
        // Tamaño inicial de la ventana
        setSize(1000, 600);
        // La ventana se abre centrada en la pantalla
        setLocationRelativeTo(null);
        // Operación al cerrar la ventana (cierra la aplicación)
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // La ventana no se puede redimensionar (opcional según diseño)
        setResizable(false);
    }
    
    private void initTitlePanel() {
        // PANEL PRINCIPAL DEL TÍTULO
        titlePanel = new JPanel();
        titlePanel.setBackground(Colors.COLOR_CREAM);
        // LABEL DEL TÍTULO
        titleLabel = new CustomLabel(
                "Historial de Ventas",
                ManagerFonts.TITLE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        titlePanel.add(titleLabel);
        // AGREGAR AL PANEL PRINCIPAL
        mainPanel.add(titlePanel, BorderLayout.NORTH);
    }
    
    private void initTablePanel() {
        // PANEL PRINCIPAL
        tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Colors.COLOR_CREAM);
        // COLUMNAS
        tableColumns = new String[]{
                "Venta",
                "Fecha",
                "Cliente",
                "Total productos",
                "Subtotal",
                "Descuento",
                "Total"
        };
        // Modelo de tabla no editable
        DefaultTableModel tableModel = new DefaultTableModel(tableColumns, 0) {
            /**
             * Impide que las celdas puedan editarse directamente.
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // TABLA
        salesTable = new JTable(tableModel);
        tableScrollPane = new JScrollPane(salesTable);
        tableScrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        salesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = salesTable.getSelectedRow();
                    if (row != -1) {
                        presenter.onSaleDoubleClick(row);
                    }
                }
            }
        });
        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        // AGREGAR AL PANEL PRINCIPAL
        mainPanel.add(tablePanel, BorderLayout.CENTER);
    }
    
    private void initSummaryPanel() {

        summaryPanel = new JPanel(new GridBagLayout());
        summaryPanel.setBackground(Colors.COLOR_CREAM);
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints rules = new GridBagConstraints();

        rules.insets = new Insets(5, 30, 5, 30);
        rules.fill = GridBagConstraints.NONE;
        rules.anchor = GridBagConstraints.CENTER;

        // TOTAL VENTAS //

        totalSalesLabelTitle = new CustomLabel(
                "📊 Total ventas",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        totalSalesLabelValue = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        rules.gridx = 0;
        rules.gridy = 0;
        summaryPanel.add(totalSalesLabelTitle, rules);

        rules.gridy = 1;
        summaryPanel.add(totalSalesLabelValue, rules);

        // SUBTOTAL

        subtotalLabelTitle = new CustomLabel(
                "Σ Subtotal",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        subtotalLabelValue = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        rules.gridx = 1;
        rules.gridy = 0;
        summaryPanel.add(subtotalLabelTitle, rules);

        rules.gridy = 1;
        summaryPanel.add(subtotalLabelValue, rules);

        // DESCUENTOS //

        discountLabelTitle = new CustomLabel(
                "💸 Descuentos",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        discountLabelValue = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        rules.gridx = 2;
        rules.gridy = 0;
        summaryPanel.add(discountLabelTitle, rules);

        rules.gridy = 1;
        summaryPanel.add(discountLabelValue, rules);

        // TOTAL GENERAL //

        grandTotalLabelTitle = new CustomLabel(
                "💰 Total general",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        grandTotalLabelValue = new CustomLabel(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        rules.gridx = 3;
        rules.gridy = 0;
        summaryPanel.add(grandTotalLabelTitle, rules);

        rules.gridy = 1;
        summaryPanel.add(grandTotalLabelValue, rules);
        
        totalSalesLabelValue.setOpaque(true);
        totalSalesLabelValue.setBackground(Colors.COLOR_OLIVE_GREEN); // verde (total ventas)

        subtotalLabelValue.setOpaque(true);
        subtotalLabelValue.setBackground(Colors.COLOR_GOLDEN_YELLOW); // amarillo (subtotal)

        discountLabelValue.setOpaque(true);
        discountLabelValue.setBackground(Colors.COLOR_INTENSE_RED); // rojo suave (descuentos)

        grandTotalLabelValue.setOpaque(true);
        grandTotalLabelValue.setBackground(Colors.COLOR_OLIVE_GREEN); // verde (total general)
        
        totalSalesLabelValue.setPreferredSize(new Dimension(160, 50));
        subtotalLabelValue.setPreferredSize(new Dimension(160, 50));
        discountLabelValue.setPreferredSize(new Dimension(160, 50));
        grandTotalLabelValue.setPreferredSize(new Dimension(160, 50));
        
        totalSalesLabelValue.setHorizontalAlignment(SwingConstants.CENTER);
        subtotalLabelValue.setHorizontalAlignment(SwingConstants.CENTER);
        discountLabelValue.setHorizontalAlignment(SwingConstants.CENTER);
        grandTotalLabelValue.setHorizontalAlignment(SwingConstants.CENTER);

        // AGREGAR AL MAIN PANEL //

        mainPanel.add(summaryPanel, BorderLayout.SOUTH);
    }
    
    private void initComponents() {
        initTitlePanel();
        initTablePanel();
        initSummaryPanel();
    }
    
    /**
     * Carga el historial de ventas en la tabla.
     *
     * Primero limpia todas las filas existentes y luego agrega
     * cada venta recibida desde el modelo.
     *
     * @param sales lista de ventas a mostrar
     */
    public void loadTable(ArrayList<NewSaleModel> sales) {
        // Obtener el modelo de la tabla
        DefaultTableModel model = (DefaultTableModel) salesTable.getModel();
        // Eliminar todas las filas actuales
        model.setRowCount(0);
        // Agregar cada venta como una nueva fila
        for (NewSaleModel sale : sales) {
            model.addRow(new Object[] {
                    sale.getInvoiceNumber(), // Venta (código factura)
                    sale.getDate(),          // Fecha
                    sale.getCustomer(),      // Cliente
                    sale.getTotalProducts(), // Total productos
                    sale.getSubtotal(),      // Subtotal
                    sale.getDiscount(),      // Descuento
                    sale.getTotal()          // Total
            });
        }
    }
    
    public void setTotalSales(int value) {
        totalSalesLabelValue.setText(String.valueOf(value));
    }
    
    public void setSubtotal(double value) {
        subtotalLabelValue.setText("$ " + String.format("%.2f", value));
    }

    public void setDiscounts(double value) {
        discountLabelValue.setText("$ " + String.format("%.2f", value));
    }

    public void setGrandTotal(double value) {
        grandTotalLabelValue.setText("$ " + String.format("%.2f", value));
    }
    
    public void setPresenter(SalesHistoryPresenter presenter) {
        this.presenter = presenter;
    }

}
