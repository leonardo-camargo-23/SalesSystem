package com.uptc.camargo.siaucho.view.components;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * Botón personalizado con colores, fuente y bordes predefinidos.
 */
public class CustomButton extends JButton {

    /**
     * Crea un botón personalizado.
     *
     * @param text        Texto que se mostrará en el botón.
     * @param size        Tamaño de la fuente.
     * @param colorText   Color del texto.
     * @param colorButton Color de fondo del botón.
     * @param style       Estilo de la fuente.
     */
    public CustomButton(String text, int size, Color colorText, Color colorButton, int style) {
        super(text);
        // Define el color de fondo del botón
        // this.setBackground(colorButton);
        // Aplica la fuente personalizada
        this.setFont(ManagerFonts.build(style, size));
        // Define el color del texto
        // this.setForeground(colorText);
        // Elimina el borde de enfoque al seleccionar el botón
        // this.setFocusPainted(false);
        // Crea un borde de línea simple
        // LineBorder borderColor = new LineBorder(Colors.COLOR_CHARCOAL_GRAY);
        // Crea un espacio interno (padding)
        // EmptyBorder emptyBorder = new EmptyBorder(10, 5, 10, 5);
        // Combina el borde visible con el espacio interno
        // CompoundBorder compoundBorder = new CompoundBorder(borderColor, emptyBorder);
        // Aplica el borde al botón
        // this.setBorder(compoundBorder);
    }

}
