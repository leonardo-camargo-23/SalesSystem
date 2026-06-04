package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class ImageUtils {

    public static String copyImageToApp(File sourceFile) {

        if (sourceFile == null || !sourceFile.exists()) {
            return "/sistemImages/ImageDefect.jpg";
        }

        try {
            // =====================================================
            // ASEGURAR DIRECTORIO EXISTE
            // =====================================================
            Files.createDirectories(ImageDirectories.getProductImagesFolder());
            String extension = getFileExtension(sourceFile.getName());
            String newName = UUID.randomUUID().toString() + extension;
            Path target = ImageDirectories.getProductImagesFolder().resolve(newName);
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
     * Obtiene la extensión del archivo (.png, .jpg, etc)
     */
    private static String getFileExtension(String name) {
        int index = name.lastIndexOf(".");
        if (index == -1)
            return "";
        return name.substring(index);
    }

}
