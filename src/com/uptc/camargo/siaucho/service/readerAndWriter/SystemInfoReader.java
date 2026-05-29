package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Clase encargada de leer el archivo de configuración .properties del sistema
 * (infosystem.properties).
 * 
 * Permite obtener valores usando una clave (key).
 */
public class SystemInfoReader {

    // Objeto Properties que almacena las configuraciones cargadas
    private Properties properties;

    /**
     * Constructor: Inicializa el objeto Properties y carga el archivo.
     */
    public SystemInfoReader() {
        properties = new Properties();
        loadFile();
    }

    /**
     * Carga el archivo de configuración .properties desde la carpeta resources.
     * 
     * Se utiliza getResourceAsStream para poder leer el archivo tanto en desarrollo
     * (IDE) como cuando la aplicación está empaquetada en un JAR.
     */
    private void loadFile() {
        // Abre el archivo desde la carpeta resources
        try (InputStream is = getClass().getResourceAsStream("/config/infoSystem.properties")) {
            // Si el archivo no se encuentra, se lanza un error
            if (is == null) {
                throw new RuntimeException("No se encontró el archivo de configuración: infosistem.properties");
            }
            // Carga el contenido del archivo .properties en memoria
            properties.load(is);
        } catch (IOException e) {
            // Manejo de error si ocurre un problema al leer el archivo
            throw new RuntimeException("Error al leer el archivo de configuración: infosistem.properties", e);
        }
    }

    /**
     * Obtiene el valor asociado a una clave del archivo properties.
     *
     * @param key clave del archivo (ej: system.name)
     * @return valor asociado a la clave o null si no existe
     */
    public String get(String key) {
        return properties.getProperty(key);
    }

}
