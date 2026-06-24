package com.uptc.camargo.siaucho.view.components;

import java.awt.Color;
import java.awt.Insets;

import javax.swing.JTextField;
import javax.swing.UIManager;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomTextField extends JTextField {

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
        setFont(ManagerFonts.build(style, size));
        setMargin(new Insets(5, 10, 5, 10));
    }

}
