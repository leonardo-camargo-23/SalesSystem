package com.uptc.camargo.siaucho.view.theme;

import java.awt.Color;

/**
 * Representa la paleta de colores de un tema.
 */
public class ThemeColors {

    // Colores principales

    private final Color primaryColor;
    private final Color secondaryColor;

    // Colores de etiquetas de resumen

    private final Color subtotalLabelColor;
    private final Color discountLabelColor;
    
    // Colores de texto

    private final Color labelForegroundColor;
    private final Color buttonForegroundColor;

    public ThemeColors(Color primaryColor, Color secondaryColor, Color subtotalLabelColor, Color discountLabelColor,
            Color labelForegroundColor, Color buttonForegroundColor) {
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.subtotalLabelColor = subtotalLabelColor;
        this.discountLabelColor = discountLabelColor;
        this.labelForegroundColor = labelForegroundColor;
        this.buttonForegroundColor = buttonForegroundColor;
    }

    public Color getPrimaryColor() {
        return primaryColor;
    }

    public Color getSecondaryColor() {
        return secondaryColor;
    }

    public Color getSubtotalLabelColor() {
        return subtotalLabelColor;
    }

    public Color getDiscountLabelColor() {
        return discountLabelColor;
    }
    
    public Color getLabelForegroundColor() {
        return labelForegroundColor;
    }

    public Color getButtonForegroundColor() {
        return buttonForegroundColor;
    }

}
