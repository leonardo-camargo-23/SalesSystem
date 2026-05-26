package com.uptc.camargo.siaucho.view.components;

import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.text.Style;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.RobotoFont;

public class CustomLabel extends JLabel {

    /**
     * Constructor de la etiqueta personalizada.
     *
     * @param text  Texto que mostrará la etiqueta.
     * @param size  Tamaño de la fuente.
     * @param color Color del texto.
     * @param style Estilo de la fuente (Font.PLAIN, Font.BOLD, Font.ITALIC).
     */
    public CustomLabel(String text, float size, Color color, int style) {
        // Asigna el texto de la etiqueta
        super(text);
        // Establece la fuente Roboto personalizada
        this.setFont(RobotoFont.loadRoboto(size, style));
        // Establece el color del texto
        this.setForeground(color);
        
    }
    
}
