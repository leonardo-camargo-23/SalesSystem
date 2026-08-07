package com.uptc.camargo.siaucho.view.components;

import java.awt.Insets;

import javax.swing.JTextField;
import javax.swing.UIManager;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomTextField extends JTextField {

    /**
     * Constructor del campo de texto personalizado.
     *
     * @param size  Tamaño de la fuente.
     * @param style Estilo de la fuente (Font.PLAIN, Font.BOLD, Font.ITALIC).
     */
    public CustomTextField(int size, int style) {
        setFont(ManagerFonts.build(style, size));
        setMargin(new Insets(8, 12, 8, 12));
    }

}
