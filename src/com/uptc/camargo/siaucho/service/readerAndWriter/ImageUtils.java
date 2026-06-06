package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/**
 * Utilidades para la gestión de imágenes del sistema.
 */
public class ImageUtils {

    /**
     * Copia una imagen al directorio de almacenamiento de la aplicación.
     *
     * @param sourceFile Archivo de imagen seleccionado por el usuario.
     * @return Ruta de la imagen copiada o la imagen por defecto si ocurre un error.
     */
    public static String copyImageToApp(File sourceFile) {
        if (sourceFile == null || !sourceFile.exists()) {
            return "/sistemImages/ImageDefect.jpg";
        }
        try {
            // Crea el directorio de imágenes si no existe
            Files.createDirectories(ImageDirectories.getProductImagesFolder());
            // Genera un nombre único para evitar conflictos
            String extension = getFileExtension(sourceFile.getName());
            String newName = UUID.randomUUID().toString() + extension;
            // Ruta de destino de la imagen
            Path target = ImageDirectories.getProductImagesFolder().resolve(newName);
            // Copia el archivo al directorio de la aplicación
            try (InputStream in = new FileInputStream(sourceFile); OutputStream out = Files.newOutputStream(target)) {
                byte[] buffer = new byte[8192];
                int len;
                while ((len = in.read(buffer)) > 0) {
                    out.write(buffer, 0, len);
                }
            }
            return target.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "/sistemImages/ImageDefect.jpg";
        }
    }

    /**
     * Obtiene la extensión de un archivo.
     *
     * @param name Nombre del archivo.
     * @return Extensión del archivo incluyendo el punto (.jpg, .png, etc.).
     */
    private static String getFileExtension(String name) {
        int index = name.lastIndexOf(".");
        if (index == -1) {
            return "";
        }
        return name.substring(index);
    }

}