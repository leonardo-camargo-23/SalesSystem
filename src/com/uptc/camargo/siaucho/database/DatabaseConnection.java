package com.uptc.camargo.siaucho.database;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Administra la conexión con la base de datos SQLite utilizada por el sistema.
 * <p>
 * La base de datos se almacena dentro del directorio de datos de la aplicación
 * ubicado en la carpeta del usuario.
 */
public final class DatabaseConnection {

    private static final Path DATABASE_PATH = Paths.get(System.getProperty("user.home"), "app-data", "data",
            "salesystem.db");

    private static final String URL = "jdbc:sqlite:" + DATABASE_PATH;

    private DatabaseConnection() {
        // Evita instancias de esta clase utilitaria.
    }

    /**
     * Obtiene una conexión a la base de datos.
     *
     * @return conexión activa a SQLite.
     * @throws SQLException si ocurre un error al abrir la conexión.
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        conn.createStatement().execute("PRAGMA foreign_keys = ON;");
        return conn;
    }

    /**
     * Verifica si el archivo de la base de datos ya existe.
     * <p>
     * Este método permite determinar si es necesario ejecutar el script de creación
     * de la estructura ({@code schema.sql}) durante el inicio de la aplicación.
     *
     * @return {@code true} si la base de datos existe; {@code false} en caso
     * contrario.
     */
    public static boolean databaseExists() {
        return Files.exists(DATABASE_PATH);
    }

}
