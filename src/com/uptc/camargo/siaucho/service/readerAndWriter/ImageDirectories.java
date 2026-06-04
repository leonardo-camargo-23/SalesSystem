package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ImageDirectories {

    // =====================================================
    // CARPETA BASE DE LA APLICACIÓN
    // Se crea dentro del usuario del sistema:
    // Ejemplo:
    // C:\Users\Usuario\app-data
    // =====================================================
    private static final Path BASE_FOLDER = Paths.get(
            System.getProperty("user.home"),
            "app-data"
    );

    // =====================================================
    // CARPETA PARA IMÁGENES DE PRODUCTOS
    // Ejemplo:
    // C:\Users\Usuario\app-data\images\products
    // =====================================================
    private static final Path PRODUCTS_IMAGES = BASE_FOLDER.resolve("images/products");

    /**
     * =====================================================
     * INICIALIZA LAS CARPETAS DE IMÁGENES
     * =====================================================
     * - Crea las carpetas si no existen
     * - No borra nada existente
     * - Compatible con IDE y .exe
     * =====================================================
     */
    public static void initImageFolders() {
        try {
            // Crear carpeta base si no existe
            if (!Files.exists(BASE_FOLDER)) {
                Files.createDirectories(BASE_FOLDER);
            }
            // Crear carpeta de imágenes de productos
            if (!Files.exists(PRODUCTS_IMAGES)) {
                Files.createDirectories(PRODUCTS_IMAGES);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retorna la carpeta base de la aplicación
     */
    public static Path getBaseFolder() {
        return BASE_FOLDER;
    }

    /**
     * Retorna la carpeta de imágenes de productos
     */
    public static Path getProductImagesFolder() {
        return PRODUCTS_IMAGES;
    }
    
}
