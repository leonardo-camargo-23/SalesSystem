package com.uptc.camargo.siaucho.view.components;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomButton extends JButton {

    public CustomButton(String text, float size, Color colorText, Color colorButton, int style) {

        super(text);
        // Define el color de fondo del botón usando un color personalizado
        this.setBackground(colorButton);
        // Aplica la fuente, tamaño y estilo
        this.setFont(ManagerFonts.getCurrentFont().deriveFont(style, size));
        this.setForeground(colorText);
        this.setFocusPainted(false);
        // Crea un borde simple de una línea con el color definido
        LineBorder borderColor = new LineBorder(Colors.COLOR_CHARCOAL_GRAY);
        // Crea un espacio interno (padding) dentro del botón
        // (arriba, izquierda, abajo, derecha)
        EmptyBorder emptyBorder = new EmptyBorder(10, 5, 10, 5);
        // Combina ambos bordes:
        // - Primero el borde visible (línea)
        // - Luego el espacio interno (padding)
        CompoundBorder compoundBorder = new CompoundBorder(borderColor, emptyBorder);
        // Aplica el borde combinado al botón
        this.setBorder(compoundBorder);

    }

}
