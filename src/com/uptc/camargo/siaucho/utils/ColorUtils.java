package com.uptc.camargo.siaucho.utils;

import java.awt.Color;

/**
 * Clase utilitaria para convertir objetos Color a formato hexadecimal
 * y viceversa.
 */
public final class ColorUtils {

    /**
     * Constructor privado para evitar instancias de una clase utilitaria.
     */
    private ColorUtils() {
    }

    /**
     * Convierte un objeto Color al formato hexadecimal (#RRGGBB).
     *
     * @param color color a convertir.
     * @return color en formato hexadecimal.
     */
    public static String toHex(Color color) {
        return String.format("#%02X%02X%02X",
                color.getRed(),
                color.getGreen(),
                color.getBlue());
    }

    /**
     * Convierte un color hexadecimal (#RRGGBB) a un objeto Color.
     *
     * @param hex color en formato hexadecimal.
     * @return objeto Color correspondiente.
     */
    public static Color fromHex(String hex) {
        return Color.decode(hex);
    }

}