package com.uptc.camargo.siaucho.view.components;

import javax.swing.JMenu;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * Menú personalizado con estilos predefinidos.
 */
public class CustomJMenu extends JMenu {

    /**
     * Crea un menú con fuente y color personalizados.
     *
     * @param text  Texto que se mostrará en el menú.
     * @param style Estilo de la fuente.
     * @param size  Tamaño de la fuente.
     */
    public CustomJMenu(String text, int style, int size) {
        super(text);
        // Establece el color del texto
        this.setForeground(Colors.COLOR_WHITE);
        // Establece la fuente personalizada
        setOpaque(false); // importante con FlatLaf
        setFont(ManagerFonts.build(style, size));
    }

}
