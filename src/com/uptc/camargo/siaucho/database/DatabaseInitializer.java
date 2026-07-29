package com.uptc.camargo.siaucho.database;

import java.awt.Color;
import java.sql.SQLException;

import com.uptc.camargo.siaucho.database.dao.CategoryDAO;
import com.uptc.camargo.siaucho.database.dao.ProductDAO;
import com.uptc.camargo.siaucho.database.dao.UserDAO;
import com.uptc.camargo.siaucho.enums.CategoryStatus;
import com.uptc.camargo.siaucho.enums.UserRole;
import com.uptc.camargo.siaucho.enums.UserStatus;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.security.PasswordUtils;

public class DatabaseInitializer {

	/**
	 * Inicializa la base de datos del sistema.
	 *
	 * Este método debe ejecutarse una única vez al iniciar la aplicación. Se
	 * encarga de crear la estructura necesaria de la base de datos y registrar la
	 * información inicial requerida por el sistema.
	 */
	public static void initialize() {
		try {

			// Crear todas las tablas del sistema.
			createTables();

			// Crear los registros iniciales.
			createDefaultCategories();

			// Más adelante:
			createDefaultUser();
			
			
			// createDefaultPreferences();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Crea todas las tablas necesarias para el funcionamiento del sistema.
	 *
	 * Cada DAO es responsable de crear su propia tabla. De esta forma, la lógica de
	 * creación de la base de datos queda distribuida según la responsabilidad de
	 * cada clase y resulta más fácil mantener y ampliar el proyecto.
	 *
	 * @throws SQLException si ocurre un error al crear alguna tabla
	 */
	private static void createTables() throws SQLException {

		// Crear la tabla de categorías.
		new CategoryDAO().createTable();

		new UserDAO().createTable();
		
		new ProductDAO().createTable();
		// new SaleDAO().createTable();
		// new SaleDetailDAO().createTable();
	}

	/**
	 * Crea las categorías predeterminadas del sistema.
	 *
	 * Si la categoría General ya existe en la base de datos, no se realiza ninguna
	 * acción. En caso contrario, se crea automáticamente.
	 *
	 * @throws SQLException si ocurre un error al acceder a la base de datos
	 */
	private static void createDefaultCategories() throws SQLException {

		// DAO encargado de administrar las categorías.
		CategoryDAO categoryDAO = new CategoryDAO();

		// Si la categoría General ya existe, no es necesario crearla.
		if (categoryDAO.existsById(CategoryManagementModel.GENERAL_CATEGORY_ID)) {
			return;
		}

		// Construir el objeto que representa la categoría General.
		CategoryModel generalCategory = new CategoryModel();

		generalCategory.setName("General");
		generalCategory.setDescription("Categoría predeterminada");
		generalCategory.setColor(Color.GRAY);
		generalCategory.setStatus(CategoryStatus.ACTIVE.getValue());

		// Guardar la categoría en la base de datos.
		categoryDAO.insert(generalCategory);
	}
	
	/**
	 * Crea el usuario administrador predeterminado del sistema.
	 *
	 * Si el usuario "admin" ya existe en la base de datos, no se realiza ninguna
	 * acción. En caso contrario, se crea automáticamente.
	 *
	 * @throws SQLException si ocurre un error al acceder a la base de datos
	 */
	private static void createDefaultUser() throws SQLException {

		// DAO encargado de administrar los usuarios.
		UserDAO userDAO = new UserDAO();

		// Si el usuario administrador ya existe, no hacer nada.
		if (userDAO.existsByUserName("admin")) {
			return;
		}

		// Construir el usuario administrador.
		UserModel admin = new UserModel();

		admin.setUserName("admin");
		admin.setPassword(PasswordUtils.hash("123"));
		admin.setRole(UserRole.ADMINISTRATOR.getValue());
		admin.setStatus(UserStatus.ACTIVE.getValue());

		// Guardar el usuario en la base de datos.
		userDAO.insert(admin);
	}

}
