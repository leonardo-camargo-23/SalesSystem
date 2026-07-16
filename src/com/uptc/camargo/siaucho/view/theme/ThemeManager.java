package com.uptc.camargo.siaucho.view.theme;

import java.awt.Color;
import java.util.Map;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

public class ThemeManager {

    private static ThemeColors colors;

    /**
     * Aplica el tema claro.
     */
    public static void useLightTheme() {

        FlatMacLightLaf.setup();

        Color primaryColor = UIManager.getColor("Panel.background");
        Color secondaryColor = new Color(
                Math.max(primaryColor.getRed() - 25, 0),
                Math.max(primaryColor.getGreen() - 25, 0),
                Math.max(primaryColor.getBlue() - 25, 0)
        );
        Color labelForegroundColor = UIManager.getColor("Label.foreground");
        Color buttonForegroundColor = UIManager.getColor("Button.foreground");

        colors = new ThemeColors(
                primaryColor,
                secondaryColor,
                new Color(128,239,128), // subtotal
                new Color(255,192,103), // descuento
                labelForegroundColor,
                buttonForegroundColor
        );
    }

    /**
     * Aplica el tema oscuro.
     */
    public static void useDarkTheme() {

        FlatMacDarkLaf.setup();

        Color primaryColor = UIManager.getColor("Panel.background");
        Color secondaryColor = new Color(
                Math.max(primaryColor.getRed() - 5, 0),
                Math.max(primaryColor.getGreen() - 5, 0),
                Math.max(primaryColor.getBlue() - 5, 0)
        );
        Color labelForegroundColor = UIManager.getColor("Label.foreground");
        Color buttonForegroundColor = UIManager.getColor("Button.foreground");

        colors = new ThemeColors(
                primaryColor,
                secondaryColor,
                new Color(15, 77, 15), // subtotal
                new Color(255, 102, 0), // descuento
                labelForegroundColor,
                buttonForegroundColor
        );
    }
    
    /**
     * Aplica el tema oscuro.
     */
    public static void useNordTheme() {

        FlatLaf.setGlobalExtraDefaults(Map.of(
                "@accentColor", "#FF9500"
            ));
       
        FlatMacLightLaf.setup();
        UIManager.put("Button.arc", 15);
        UIManager.put("Component.arc", 15);
        UIManager.put("TextComponent.arc", 15);
        UIManager.put("ProgressBar.arc", 15);
        Color primaryColor = UIManager.getColor("Panel.background");
        Color secondaryColor = new Color(
                Math.max(primaryColor.getRed() - 25, 0),
                Math.max(primaryColor.getGreen() - 25, 0),
                Math.max(primaryColor.getBlue() - 25, 0)
        );
        Color labelForegroundColor = UIManager.getColor("Label.foreground");
        Color buttonForegroundColor = UIManager.getColor("Button.foreground");

        colors = new ThemeColors(
                primaryColor,
                secondaryColor,
                new Color(128,239,128), // subtotal
                new Color(255,192,103), // descuento
                labelForegroundColor,
                buttonForegroundColor
        );
    }

    /**
     * Tema personalizado.
     */
    public static void useCustomTheme() {

        // Se implementará posteriormente.
    }

    /**
     * Retorna la paleta del tema actual.
     */
    public static ThemeColors getColors() {
        return colors;
    }

}
