package com.uptc.camargo.siaucho.view.components;

import javax.swing.JMenuItem;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * Elemento de menú personalizado con estilos predefinidos.
 */
public class CustomJMenuItem extends JMenuItem {

    /**
     * Crea un elemento de menú con fuente personalizada.
     *
     * @param text  Texto que se mostrará en el elemento.
     * @param style Estilo de la fuente.
     * @param size  Tamaño de la fuente.
     */
    public CustomJMenuItem(String text, int style, int size) {
        super(text);
        // Establece el color de fondo
        this.setBackground(Colors.COLOR_WHITE);
        // Establece la fuente personalizada
        setFont(ManagerFonts.build(style, size));
    }

}
