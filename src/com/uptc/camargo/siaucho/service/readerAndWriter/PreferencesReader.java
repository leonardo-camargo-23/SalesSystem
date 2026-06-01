package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.*;
import java.util.Properties;

/**
 * PreferencesReader
 *
 * Maneja preferencias de usuario: 
 * - fuente 
 * - escala
 * Lee desde resources como valores por defecto y guarda en archivo externo del
 * sistema.
 */
public class PreferencesReader {

    private static final String FILE_NAME = "preferences.properties";

    private static final String RESOURCE_PATH = "/config/preferences.properties";

    private Properties properties;

    public PreferencesReader() {
        properties = new Properties();
        loadDefaults();
        loadExternal(); // sobreescribe si existe archivo guardado
    }

    /**
     * Carga valores por defecto desde resources (classpath).
     */
    private void loadDefaults() {
        try (InputStream is = getClass().getResourceAsStream(RESOURCE_PATH)) {
            if (is == null) {
                throw new RuntimeException("No se encontró el archivo de configuración en resources: " + RESOURCE_PATH);
            }
            // Carga las propiedades del archivo en memoria
            properties.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Error al leer configuración base", e);
        }
    }

    /**
     * Carga configuración del usuario desde archivo externo (si existe).
     */
    private void loadExternal() {
        File file = new File(FILE_NAME);
        if (!file.exists())
            return;
        try (InputStream is = new FileInputStream(file)) {
            properties.load(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Guarda preferencias del usuario en archivo externo.
     */
    public void save(String fontFamily, float scale) {
        properties.setProperty("fontFamily", fontFamily);
        properties.setProperty("scale", String.valueOf(scale));
        try (OutputStream output = new FileOutputStream(FILE_NAME)) {
            properties.store(output, "User Preferences");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Fuente actual.
     */
    public String getFontFamily() {
        return properties.getProperty("fontFamily", "Segoe UI Symbol");
    }

    /**
     * Escala actual.
     */
    public float getScale() {
        return Float.parseFloat(properties.getProperty("scale", "1.0"));
    }
    
}
