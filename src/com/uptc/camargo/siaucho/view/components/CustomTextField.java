package com.uptc.camargo.siaucho.view.components;

import java.awt.Color;
import java.awt.TextField;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomTextField extends TextField {

    /**
     * Constructor del campo de texto personalizado.
     *
     * @param size            Tamaño de la fuente.
     * @param textColor       Color del texto.
     * @param backgroundColor Color de fondo del campo.
     * @param style           Estilo de la fuente (Font.PLAIN, Font.BOLD,
     *                        Font.ITALIC).
     */
    public CustomTextField(int size, Color textColor, Color backgroundColor, int style) {
        super(size);
        // Fuente global seleccionada
        this.setFont(ManagerFonts.getCurrentFont().deriveFont(style, size));
        // Colores
        this.setForeground(textColor);
        this.setBackground(backgroundColor);

    }

}
