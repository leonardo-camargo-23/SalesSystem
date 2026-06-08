package com.uptc.camargo.siaucho.view.theme;

import java.awt.Font;
import java.awt.GraphicsEnvironment;

/**
 * ManagerFonts
 *
 * Clase central del sistema de tipografía de la aplicación.
 *
 * Funciona como un "theme engine" de fuentes que permite:
 *
 * - Definir una fuente global activa (UI / Symbola)
 * - Controlar jerarquía de texto (TITLE, SUBTITLE, BODY, CAPTION)
 * - Aplicar escalado global (zoom de interfaz)
 * - Generar fuentes consistentes en toda la aplicación
 *
 * Este sistema evita el uso de tamaños manuales en los componentes
 * y garantiza consistencia visual en toda la UI.
 */
public class ManagerFonts {

    // FONTS BASE DEL SISTEMA //

    // Fuente principal del sistema (UI estándar)
    private static Font uiFont;

    // Fuente especial para símbolos/iconos (Symbola)
    private static Font symbolaFont;
    
    private static Font firaFont;

    // Fuente actualmente activa en la aplicación
    private static Font currentFont;

    // Factor de escala global (1.0 = tamaño normal)
    private static float scale = 1.0f;

    // JERARQUÍA DE TAMAÑOS BASE //

    // Tamaños base según importancia visual
    public static final int TITLE = 27;
    public static final int SUBTITLE = 21;
    public static final int BODY = 18;
    public static final int CAPTION = 12;

    // INICIALIZACIÓN DE FUENTES //

    /**
     * Carga las fuentes del sistema y registra las fuentes externas
     * utilizadas por la aplicación. Debe ejecutarse al iniciar el sistema.
     */
    public static void loadFonts() {
        try {
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            // Cargar fuente Symbola
            symbolaFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    ManagerFonts.class.getResourceAsStream(
                            "/fonts/SymbolaFont/Symbola.ttf"));
            ge.registerFont(symbolaFont);
            // Cargar fuente Fira Code Medium
            firaFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    ManagerFonts.class.getResourceAsStream(
                            "/fonts/FiraCodeFont/FiraCode-Medium.ttf"));
            ge.registerFont(firaFont);
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Fuente por defecto del sistema
        uiFont = new Font("Segoe UI Symbol", Font.PLAIN, 18);
        // Fuente inicial activa
        currentFont = uiFont;
    }

    // CONTROL DE FUENTE GLOBAL //
    
    /**
     * Cambia la fuente global activa.
     *
     * @param option 1 = UI Font, 2 = Symbola Font, 3 = Fira Code Font
     */
    public static void setCurrentFont(int option) {
        switch (option) {
            case 1:
                currentFont = uiFont;
                break;
            case 2:
                currentFont = symbolaFont;
                break;
            case 3:
                currentFont = firaFont;
                break;
            default:
                currentFont = uiFont;
                break;
        }
    }

    /**
     * Retorna la fuente actualmente activa.
     */
    public static Font getCurrentFont() {
        return currentFont;
    }

    // CONTROL DE ESCALA GLOBAL //

    /**
     * Ajusta el zoom global de la interfaz.
     *
     * @param s factor de escala (ej: 1.2 = +20%)
     */
    public static void setScale(float s) {
        scale = s;
    }

    /**
     * Obtiene el factor de escala actual.
     */
    public static float getScale() {
        return scale;
    }

    // CONSTRUCCIÓN INTERNA DE FUENTES //

    /**
     * Construye una fuente final aplicando: 
     * - estilo (bold, plain, italic) 
     * - tamaño base según jerarquía 
     * - escala global (zoom UI)
     */
    public static Font build(int style, int baseSize) {
        int finalSize = Math.round(baseSize * scale);
        return currentFont.deriveFont(style, finalSize);
    }

    /**
     * Restaura la configuración de fuente a valores predeterminados.
     */
    public static void reset() {
        scale = 1.0f;
        currentFont = uiFont;
    }

    public static Font getUiFont() {
        return uiFont;
    }

    public static Font getSymbolaFont() {
        return symbolaFont;
    }
    
    public static Font getFiraFont() {
        return firaFont;
    }
    
}