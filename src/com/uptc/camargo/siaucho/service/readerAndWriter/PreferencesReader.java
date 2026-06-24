package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import com.uptc.camargo.siaucho.view.theme.Scale;

/**
 * PreferencesReader
 *
 * Maneja preferencias del usuario:
 * - fuente
 * - escala
 *
 * Flujo:
 * 1. Carga valores por defecto desde resources
 * 2. Sobrescribe con archivo externo si existe
 * 3. Guarda en carpeta externa (compatible con .exe)
 */
public class PreferencesReader {

    // ARCHIVO EXTERNO (PERSISTENTE DEL USUARIO) //
    private static final Path FILE_PATH = ImageDirectories.getBaseFolder().resolve("preferences.properties");

    // ARCHIVO DEFAULT DENTRO DEL JAR (RESOURCES) //
    private static final String RESOURCE_PATH = "/config/preferences.properties";
    private final Properties properties;

    public PreferencesReader() {
        properties = new Properties();
        loadDefaults();
        loadExternal();
    }

    // CARGA CONFIGURACIÓN POR DEFECTO DESDE RESOURCES //
    private void loadDefaults() {
        try (InputStream is = getClass().getResourceAsStream(RESOURCE_PATH)) {
            if (is == null) {
                throw new RuntimeException("No se encontró: " + RESOURCE_PATH);
            }
            properties.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Error cargando defaults", e);
        }
    }

    // CARGA CONFIGURACIÓN DEL USUARIO (SI EXISTE) //
    private void loadExternal() {
        File file = FILE_PATH.toFile();
        if (!file.exists())
            return;
        try (InputStream is = new FileInputStream(file)) {
            properties.load(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // GUARDA CONFIGURACIÓN DEL USUARIO //
	public void save(String fontFamily, Scale scale) {
		try {
			Files.createDirectories(FILE_PATH.getParent());
			properties.setProperty("fontFamily", fontFamily);
			properties.setProperty("scale", scale.name());
			try (OutputStream output = new FileOutputStream(FILE_PATH.toFile())) {
				properties.store(output, "User Preferences");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// GETTERS //

	public String getFontFamily() {
		return properties.getProperty("fontFamily", "Fira Code");
	}

	/**
	 * 
	 * Obtiene la escala configurada en el archivo de preferencias.
	 * 
	 * 
	 * El valor almacenado se lee como texto (por ejemplo: "SMALL", "NORMAL" o
	 * "LARGE") y se convierte al enum Scale.
	 * 
	 * Si la propiedad no existe, se utiliza NORMAL como valor predeterminado.
	 *
	 * Si el archivo contiene un valor inválido que no corresponde a ninguna
	 * constante del enum Scale, también se retorna NORMAL para evitar errores en la
	 * aplicación.
	 * 
	 * @return Escala configurada por el usuario o Scale.NORMAL
	 * 
	 *         si ocurre algún problema al leerla.
	 * 
	 */
	public Scale getScale() {
		// Obtiene el valor almacenado en la propiedad "scale".
		// Si no existe, utiliza "NORMAL" como valor por defecto.
		String value = properties.getProperty("scale", Scale.NORMAL.name());
		try {
			// Convierte el texto leído a un valor del enum Scale.
			return Scale.valueOf(value);
		} catch (IllegalArgumentException e) {
			// Si el valor almacenado no es válido,
			// retorna la escala normal por seguridad.
			return Scale.NORMAL;
		}
	}

}