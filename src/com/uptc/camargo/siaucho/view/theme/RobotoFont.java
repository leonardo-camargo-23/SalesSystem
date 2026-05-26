package com.uptc.camargo.siaucho.view.theme;

import java.io.InputStream;
import java.awt.Font;
import java.awt.GraphicsEnvironment;

public class RobotoFont {

    /**
     * Carga la fuente Roboto con el tamaño y estilo indicados.
     *
     * @param size Tamaño de la fuente.
     * @param style Estilo de la fuente
     *              (Font.PLAIN, Font.BOLD, Font.ITALIC).
     *
     * @return Fuente Roboto personalizada.
     */
    public static Font loadRoboto(float size, int style) {
        try {
            // Obtiene el archivo .ttf desde la carpeta resources
            InputStream is = RobotoFont.class.getResourceAsStream("/fonts/robotoFont/Roboto-Regular.ttf");
            // Verifica si la fuente fue encontrada
            if (is == null) {
                throw new RuntimeException("Fuente no encontrada");
            }
            // Crea la fuente a partir del archivo .ttf
            Font roboto = Font.createFont(Font.TRUETYPE_FONT, is);
            // Obtiene el entorno gráfico del sistema
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            // Registra la fuente en el sistema
            ge.registerFont(roboto);
            // Retorna la fuente con el estilo y tamaño indicados
            return roboto.deriveFont(style, size);
        } catch (Exception e) {
            // Muestra el error en consola
            e.printStackTrace();
            // Retorna una fuente por defecto si ocurre un error
            return new Font("SansSerif", style, (int) size);
        }
    }
    
}
