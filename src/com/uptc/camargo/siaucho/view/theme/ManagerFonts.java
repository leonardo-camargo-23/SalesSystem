package com.uptc.camargo.siaucho.view.theme;

import java.awt.Font;
import java.awt.GraphicsEnvironment;

public class ManagerFonts {

    // Fuente principal UI
    private static Font uiFont;

    // Fuente Symbola
    private static Font symbolaFont;

    // Fuente actualmente seleccionada
    private static Font currentFont;

    // Carga las fuentes globales del sistema.

    public static void loadFonts() {
        try {
            // Cargar Symbola
            symbolaFont = Font.createFont(Font.TRUETYPE_FONT,
                    ManagerFonts.class.getResourceAsStream("/fonts/SymbolaFont/Symbola.ttf"));
            // Registrar fuente
            GraphicsEnvironment graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
            graphicsEnvironment.registerFont(symbolaFont);
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Segoe UI ya viene en Windows
        uiFont = new Font("Segoe UI Symbol", Font.PLAIN, 1);
    }

    // Retorna la fuente principal UI.
    public static Font getUIFont() {
        return uiFont;
    }

    // Retorna la fuente Symbola.
    public static Font getSymbolaFont() {
        return symbolaFont;
    }

    public static Font getCurrentFont() {
        return currentFont;
    }

    /**
     * Cambia la fuente actual del sistema.
     *
     * @param option 1 = UI Font | 2 = Symbola
     */
    public static void setCurrentFont(int option) {
        currentFont = option == 1 ? uiFont : symbolaFont;
    }

}
