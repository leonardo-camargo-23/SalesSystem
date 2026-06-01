package com.uptc.camargo.siaucho.view.components;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

/**
 * ColorRenderer
 *
 * Renderer personalizado para JTable.
 *
 * Su función es mostrar un color dentro de una celda de la tabla,
 * en lugar de texto.
 *
 * Ejemplo de uso:
 * - Si una celda contiene un objeto Color (java.awt.Color),
 *   esta clase pinta la celda con ese color como fondo.
 *
 */
public class ColorRenderer extends JPanel implements TableCellRenderer {

    /**
     * Este método es llamado automáticamente por la JTable
     * cada vez que necesita dibujar una celda.
     *
     * @param table      la tabla donde se está renderizando la celda
     * @param value      el valor de la celda (puede ser cualquier objeto)
     * @param isSelected indica si la celda está seleccionada
     * @param hasFocus   indica si la celda tiene el foco
     * @param row        fila de la celda
     * @param column     columna de la celda
     *
     * @return el componente que se usará para dibujar la celda
     */
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
            int row, int column) {
        // Verifica si el valor de la celda es un objeto Color
        if (value instanceof Color) {
            // Convierte el valor a Color y lo usa como fondo del panel
            setBackground((Color) value);
        }
        // Retorna este mismo JPanel como componente visual de la celda
        return this;
    }
    
}
