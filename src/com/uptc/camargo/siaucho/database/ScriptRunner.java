package com.uptc.camargo.siaucho.database;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Ejecuta archivos SQL almacenados dentro de la carpeta resources del proyecto.
 *
 * Esta clase permite inicializar la base de datos leyendo un script SQL y
 * ejecutando cada una de sus sentencias de forma secuencial.
 *
 * Actualmente se utiliza para crear la estructura de la base de datos mediante
 * el archivo {@code schema.sql}, aunque también puede reutilizarse para
 * ejecutar otros scripts, como datos iniciales o migraciones.
 */
public final class ScriptRunner {

	/**
	 * Constructor privado.
	 *
	 * Impide la creación de instancias de esta clase, ya que únicamente ofrece
	 * métodos utilitarios estáticos.
	 */
	private ScriptRunner() {
	}

	/**
	 * Ejecuta un archivo SQL ubicado dentro de la carpeta resources.
	 *
	 * El archivo se carga utilizando el ClassLoader de la aplicación, se eliminan
	 * las líneas vacías y los comentarios, y posteriormente cada sentencia SQL es
	 * ejecutada dentro de una única transacción.
	 *
	 * Si alguna sentencia produce un error, todas las modificaciones realizadas
	 * previamente son revertidas mediante un rollback.
	 *
	 * Las sentencias deben finalizar con punto y coma (;).
	 *
	 * @param resource ruta del archivo dentro de resources.
	 * @throws SQLException si ocurre un error durante la ejecución del script.
	 * @throws IOException  si el archivo no existe o no puede leerse.
	 */
	public static void execute(String resource) throws SQLException, IOException {

		// Obtener el archivo desde los recursos del proyecto.
		InputStream input = ScriptRunner.class.getClassLoader().getResourceAsStream(resource);

		// Verificar que el recurso exista.
		if (input == null) {
			throw new IOException("No se encontró el recurso: " + resource);
		}

		// Almacena el contenido completo del script.
		StringBuilder script = new StringBuilder();

		// Leer el archivo línea por línea.
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
			String line;
			while ((line = reader.readLine()) != null) {
				line = line.trim();
				// Ignorar comentarios y líneas vacías.
				if (line.isEmpty() || line.startsWith("--")) {
					continue;
				}
				script.append(line).append('\n');
			}
		}

		// Abrir la conexión y ejecutar todas las sentencias dentro de una
		// única transacción.
		try (Connection connection = DatabaseConnection.getConnection();
				Statement statement = connection.createStatement()) {

			// Deshabilitar el commit automático.
			connection.setAutoCommit(false);
			try {
				// Ejecutar cada sentencia del script.
				for (String sql : script.toString().split(";")) {
					if (!sql.isBlank()) {
						statement.execute(sql);
					}
				}
				// Confirmar la transacción.
				connection.commit();
			} catch (SQLException e) {
				// Revertir todos los cambios realizados.
				connection.rollback();
				throw e;
			} finally {
				// Restaurar el comportamiento por defecto de la conexión.
				connection.setAutoCommit(true);
			}
		}
	}

}
