package com.uptc.camargo.siaucho.database;

import java.awt.Color;
import java.io.IOException;
import java.sql.SQLException;

import com.uptc.camargo.siaucho.database.dao.CategoryDAO;
import com.uptc.camargo.siaucho.database.dao.UserDAO;
import com.uptc.camargo.siaucho.enums.CategoryStatus;
import com.uptc.camargo.siaucho.enums.UserRole;
import com.uptc.camargo.siaucho.enums.UserStatus;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.security.PasswordUtils;

/**
 * Inicializa la base de datos del sistema.
 *
 * Esta clase debe ejecutarse durante el inicio de la aplicación. Su
 * responsabilidad es crear la estructura de la base de datos y registrar la
 * información inicial indispensable para el correcto funcionamiento del
 * sistema.
 */
public final class DatabaseInitializer {

	/**
	 * Constructor privado.
	 *
	 * Evita la creación de instancias de esta clase utilitaria.
	 */
	private DatabaseInitializer() {
	}

	/**
	 * Inicializa la base de datos.
	 *
	 * Si la base de datos aún no existe, realiza las siguientes acciones:
	 * <ul>
	 * <li>Ejecuta el script {@code schema.sql} para crear toda la estructura.</li>
	 * <li>Crea la categoría predeterminada del sistema.</li>
	 * <li>Crea el usuario administrador inicial.</li>
	 * </ul>
	 *
	 * Si la base de datos ya existe, no realiza ninguna acción.
	 *
	 * @throws RuntimeException si ocurre un error durante la inicialización.
	 */
	public static void initialize() {
		try {
			// Si la base de datos ya existe, no es necesario inicializarla.
			if (DatabaseConnection.databaseExists()) {
				return;
			}
			// Crear la estructura de la base de datos.
			ScriptRunner.execute("database/schema.sql");
			// Registrar la categoría General.
			createDefaultCategory();
			// Registrar el usuario administrador.
			createDefaultUser();
		} catch (SQLException | IOException e) {
			throw new RuntimeException("No fue posible inicializar la base de datos.", e);
		}
	}

	/**
	 * Crea la categoría predeterminada del sistema.
	 *
	 * Si la categoría General ya existe en la base de datos, no se realiza ninguna
	 * acción.
	 *
	 * @throws SQLException si ocurre un error al acceder a la base de datos.
	 */
	private static void createDefaultCategory() throws SQLException {

		CategoryDAO categoryDAO = new CategoryDAO();

		if (categoryDAO.existsById(CategoryManagementModel.GENERAL_CATEGORY_ID)) {
			return;
		}

		CategoryModel generalCategory = new CategoryModel();

		generalCategory.setName("General");
		generalCategory.setDescription("Categoría predeterminada");
		generalCategory.setColor(Color.GRAY);
		generalCategory.setStatus(CategoryStatus.ACTIVE.getValue());

		categoryDAO.insert(generalCategory);
	}

	/**
	 * Crea el usuario administrador predeterminado del sistema.
	 *
	 * Si el usuario {@code admin} ya existe, no se realiza ninguna acción.
	 *
	 * @throws SQLException si ocurre un error al acceder a la base de datos.
	 */
	private static void createDefaultUser() throws SQLException {

		UserDAO userDAO = new UserDAO();

		if (userDAO.existsByUserName("admin")) {
			return;
		}

		UserModel admin = new UserModel();

		admin.setUserName("admin");
		admin.setPassword(PasswordUtils.hash("123"));
		admin.setRole(UserRole.ADMINISTRATOR.getValue());
		admin.setStatus(UserStatus.ACTIVE.getValue());

		userDAO.insert(admin);
	}

}