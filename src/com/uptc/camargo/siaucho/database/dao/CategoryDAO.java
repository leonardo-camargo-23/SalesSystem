package com.uptc.camargo.siaucho.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.DatabaseConnection;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.utils.ColorUtils;

public class CategoryDAO {
	
	/**
	 * Inserta una nueva categoría en la base de datos.
	 *
	 * El identificador de la categoría no se envía porque SQLite lo genera
	 * automáticamente gracias a la propiedad AUTOINCREMENT de la tabla.
	 *
	 * @param category categoría que se almacenará en la base de datos
	 * @throws SQLException si ocurre un error durante la inserción
	 */
	public void insert(CategoryModel category) throws SQLException {

		// Sentencia SQL encargada de insertar una nueva categoría.
		//
		// Solo se envían los datos editables por el usuario.
		// El identificador será generado automáticamente por SQLite.
		String sql = """
				INSERT INTO categories(name, description, color, status)
				VALUES (?, ?, ?, ?)
				""";

		// Abre una conexión con la base de datos y prepara la sentencia SQL.
		//
		// Se utiliza PreparedStatement para enviar la información de forma
		// segura, evitando errores de formato y posibles ataques de
		// SQL Injection.
		//
		// El bloque try-with-resources garantiza que tanto la conexión
		// como el PreparedStatement se cierren automáticamente al finalizar
		// el método, incluso si ocurre una excepción.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			// Asigna los valores que reemplazarán cada uno de los
			// parámetros (?) definidos en la sentencia SQL.
			statement.setString(1, category.getName());
			statement.setString(2, category.getDescription());
			statement.setString(3, ColorUtils.toHex(category.getColor()));
			statement.setString(4, category.getStatus());

			// Ejecuta la inserción en la base de datos.
			//
			// Al tratarse de una operación INSERT se utiliza executeUpdate(),
			// el cual devuelve el número de registros afectados. En este caso
			// se espera que el resultado sea 1 cuando la inserción se realiza
			// correctamente.
			int rowsAffected = statement.executeUpdate();
			if (rowsAffected != 1) {
			    throw new SQLException("No fue posible insertar la categoría.");
			}
		}
	}

	/**
	 * Actualiza la información de una categoría existente.
	 *
	 * La categoría a modificar se identifica mediante su ID. Solo se actualizan el
	 * nombre, la descripción, el color y el estado, ya que el identificador
	 * permanece inalterable.
	 *
	 * @param category categoría con la información actualizada
	 * @throws SQLException si ocurre un error durante la actualización
	 */
	public void update(CategoryModel category) throws SQLException {

		// Sentencia SQL que actualiza una categoría existente.
		//
		// La cláusula WHERE garantiza que únicamente se modifique
		// el registro cuyo identificador coincide con el de la categoría.
		String sql = """
				UPDATE categories
				SET name = ?, description = ?, color = ?, status = ?
				WHERE id = ?
				""";

		// Abre una conexión con la base de datos y prepara la sentencia SQL.
		//
		// Se utiliza PreparedStatement para enviar los datos de forma
		// segura, evitando errores de formato y posibles ataques de
		// SQL Injection.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			// Asigna los valores que reemplazarán la información
			// almacenada actualmente en la base de datos.
			statement.setString(1, category.getName());
			statement.setString(2, category.getDescription());
			statement.setString(3, ColorUtils.toHex(category.getColor()));
			statement.setString(4, category.getStatus());

			// Indica qué categoría debe actualizarse.
			statement.setInt(5, category.getId());

			// Ejecuta la actualización en la base de datos.
			statement.executeUpdate();
		}
	}
	
	/**
	 * Busca una categoría por su identificador.
	 *
	 * Si existe un registro con el ID indicado, se construye y devuelve un objeto
	 * {@code CategoryModel} con la información almacenada en la base de datos. Si
	 * no existe, el método devuelve {@code null}.
	 *
	 * @param id identificador de la categoría a buscar
	 * @return la categoría encontrada o {@code null} si no existe
	 * @throws SQLException si ocurre un error durante la consulta
	 */
	public CategoryModel findById(int id) throws SQLException {

		// Sentencia SQL que recupera una categoría a partir de su
		// identificador.
		//
		// El signo ? representa un parámetro que será reemplazado
		// posteriormente por el valor recibido en el método.
		String sql = """
				SELECT *
				FROM categories
				WHERE id = ?
				""";

		// Abre una conexión con la base de datos y prepara la consulta SQL.
		//
		// Se utiliza PreparedStatement para enviar el parámetro de forma
		// segura y evitar problemas de formato o SQL Injection.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			// Reemplaza el parámetro ? por el identificador recibido.
			statement.setInt(1, id);

			// Ejecuta la consulta y obtiene el resultado.
			ResultSet resultSet = statement.executeQuery();

			// Si existe una fila, se construye el objeto CategoryModel
			// con la información recuperada.
			if (resultSet.next()) {

				CategoryModel category = new CategoryModel();

				category.setId(resultSet.getInt("id"));
				category.setName(resultSet.getString("name"));
				category.setDescription(resultSet.getString("description"));
				category.setColor(ColorUtils.fromHex(resultSet.getString("color")));
				category.setStatus(resultSet.getString("status"));

				return category;
			}

			// Si la consulta no encontró ninguna categoría con ese ID,
			// se devuelve null.
			return null;
		}
	}

	public ArrayList<CategoryModel> findAll() throws SQLException {

		// Lista donde se almacenarán las categorías obtenidas de la base de datos.
		ArrayList<CategoryModel> categories = new ArrayList<>();

		// Solicita una conexión a la base de datos SQLite.
		//
		// No necesitamos conocer la ruta del archivo ni cómo se abre la conexión,
		// porque toda esa lógica está centralizada en DatabaseConnection.
		//
		// El objeto Connection representa el "canal de comunicación" entre
		// nuestra aplicación y la base de datos. A través de él podremos ejecutar
		// consultas (SELECT), insertar datos (INSERT), actualizar (UPDATE)
		// y eliminar registros (DELETE).
		try (Connection connection = DatabaseConnection.getConnection()) {

			// Consulta SQL que recupera todas las categorías almacenadas
			// en la base de datos.
			//
			// No lleva parámetros porque queremos obtener todos los registros.
			String sql = "SELECT * FROM categories";

			// Prepara la consulta SQL para que SQLite pueda ejecutarla.
			//
			// PreparedStatement es la forma recomendada de trabajar con SQL en Java
			// porque:
			//
			// - Permite reutilizar consultas.
			// - Evita ataques de SQL Injection cuando hay parámetros.
			// - Hace el código más limpio y fácil de mantener.
			//
			// En este caso la consulta no tiene parámetros, pero aun así utilizamos
			// PreparedStatement porque será el mismo patrón que seguiremos para
			// INSERT, UPDATE, DELETE y SELECT con filtros.
			PreparedStatement statement = connection.prepareStatement(sql);

			// Ejecuta la consulta SQL preparada anteriormente.
			//
			// Como la consulta es un SELECT, utilizamos executeQuery().
			// Este método devuelve un ResultSet que contiene todas las filas
			// obtenidas de la base de datos.
			ResultSet resultSet = statement.executeQuery();

			// Recorre todas las filas devueltas por la consulta.
			//
			// Cada llamada a next() mueve el cursor a la siguiente fila.
			// Mientras existan filas, el ciclo continuará ejecutándose.
			while (resultSet.next()) {

				// Crea un nuevo objeto CategoryModel para almacenar
				// la información de la fila actual.
				CategoryModel category = new CategoryModel();

				category.setId(resultSet.getInt("id"));
				category.setName(resultSet.getString("name"));
				category.setDescription(resultSet.getString("description"));
				category.setColor(ColorUtils.fromHex(resultSet.getString("color")));
				category.setStatus(resultSet.getString("status"));

				// Agrega la categoría leída a la lista que será devuelta.
				categories.add(category);

			}

		}
		return categories;
	}

	/**
	 * Verifica si existe una categoría con el identificador indicado.
	 *
	 * @param id identificador de la categoría
	 * @return true si la categoría existe, false en caso contrario
	 * @throws SQLException si ocurre un error durante la consulta
	 */
	public boolean existsById(int id) throws SQLException {
		return findById(id) != null;
	}

}
