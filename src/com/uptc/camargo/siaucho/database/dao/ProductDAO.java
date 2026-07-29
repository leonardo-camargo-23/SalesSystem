package com.uptc.camargo.siaucho.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.DatabaseConnection;
import com.uptc.camargo.siaucho.model.ProductModel;

public class ProductDAO {
	
	/**
	 * Crea la tabla de productos si aún no existe.
	 *
	 * La tabla almacena toda la información relacionada con los productos del
	 * inventario. Si la tabla ya existe, SQLite no realizará ninguna modificación
	 * gracias al uso de IF NOT EXISTS.
	 *
	 * @throws SQLException si ocurre un error al ejecutar la sentencia SQL.
	 */
	public void createTable() throws SQLException {

		// Sentencia SQL encargada de crear la tabla de productos.
		//
		// IF NOT EXISTS permite ejecutar este método cada vez que inicia
		// la aplicación sin provocar errores si la tabla ya existe.
		//
		// Estructura de la tabla:
		//
		// code
		// Identificador único del producto generado automáticamente
		// por SQLite.
		//
		// name
		// Nombre del producto.
		//
		// brand
		// Marca del producto.
		//
		// category_id
		// Identificador de la categoría a la que pertenece el producto.
		//
		// status
		// Estado del producto.
		//
		// purchase_price
		// Precio de compra.
		//
		// sale_price
		// Precio de venta.
		//
		// entry_date
		// Fecha de ingreso al inventario.
		//
		// current_stock
		// Cantidad disponible.
		//
		// minimum_stock
		// Cantidad mínima permitida.
		//
		// image_path
		// Ruta de la imagen del producto.
		//
		// description
		// Descripción detallada del producto.
		String sql = """
				CREATE TABLE IF NOT EXISTS products (
				    code INTEGER PRIMARY KEY AUTOINCREMENT,
				    name TEXT NOT NULL,
				    brand TEXT,
				    category_id INTEGER NOT NULL,
				    status TEXT NOT NULL DEFAULT 'Activo',
				    purchase_price REAL NOT NULL,
				    sale_price REAL NOT NULL,
				    entry_date TEXT NOT NULL,
				    current_stock INTEGER NOT NULL,
				    minimum_stock INTEGER NOT NULL,
				    image_path TEXT,
				    description TEXT,
				    FOREIGN KEY (category_id) REFERENCES categories(id)
				)
				""";

		// Abre una conexión con la base de datos.
		//
		// El bloque try-with-resources garantiza que la conexión y el
		// Statement se cierren automáticamente al finalizar el método.
		try (Connection connection = DatabaseConnection.getConnection();
				Statement statement = connection.createStatement()) {

			// Ejecuta la sentencia SQL para crear la tabla.
			statement.execute(sql);
		}
	}

	/**
	 * Inserta un nuevo producto en la base de datos.
	 *
	 * El código del producto no se envía porque SQLite lo genera automáticamente
	 * mediante la propiedad AUTOINCREMENT.
	 *
	 * Una vez realizada la inserción, el código generado se asigna al objeto
	 * recibido.
	 *
	 * @param product producto que se almacenará en la base de datos.
	 * @throws SQLException si ocurre un error durante la inserción.
	 */
	public void insert(ProductModel product) throws SQLException {

		// Sentencia SQL encargada de insertar un nuevo producto.
		//
		// El código no se incluye porque SQLite lo genera automáticamente.
		String sql = """
				INSERT INTO products(
				    name,
				    brand,
				    category_id,
				    status,
				    purchase_price,
				    sale_price,
				    entry_date,
				    current_stock,
				    minimum_stock,
				    image_path,
				    description
				)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";

		// Abre una conexión con la base de datos y prepara la sentencia SQL.
		//
		// RETURN_GENERATED_KEYS permite recuperar el código generado
		// automáticamente por SQLite.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			// Asigna los valores que reemplazarán cada uno de los
			// parámetros definidos en la sentencia SQL.
			statement.setString(1, product.getName());
			statement.setString(2, product.getBrand());
			statement.setInt(3, product.getCategory());
			statement.setString(4, product.getStatus());
			statement.setDouble(5, product.getPurchasePrice());
			statement.setDouble(6, product.getSalePrice());
			statement.setString(7, product.getEntryDate().toString());
			statement.setInt(8, product.getCurrentStock());
			statement.setInt(9, product.getMinimumStock());
			statement.setString(10, product.getImagePath());
			statement.setString(11, product.getDetailedDescription());

			// Ejecuta la inserción.
			int rowsAffected = statement.executeUpdate();
			if (rowsAffected != 1) {
				throw new SQLException("No fue posible insertar el producto.");
			}
			// Recupera el código generado automáticamente por SQLite
			// y lo asigna al objeto del producto.
			ResultSet generatedKeys = statement.getGeneratedKeys();
			if (generatedKeys.next()) {
				product.setCode(generatedKeys.getInt(1));
			}
		}
	}
	
	/**
	 * Actualiza la información de un producto existente.
	 *
	 * El producto a modificar se identifica mediante su código. Se actualizan todos
	 * los datos editables del producto, manteniendo inalterable su identificador.
	 *
	 * @param product producto con la información actualizada.
	 * @throws SQLException si ocurre un error durante la actualización.
	 */
	public void update(ProductModel product) throws SQLException {

		// Sentencia SQL que actualiza la información de un producto.
		//
		// La cláusula WHERE garantiza que únicamente se modifique
		// el producto cuyo código coincide con el recibido.
		String sql = """
				UPDATE products
				SET
				    name = ?,
				    brand = ?,
				    category_id = ?,
				    status = ?,
				    purchase_price = ?,
				    sale_price = ?,
				    entry_date = ?,
				    current_stock = ?,
				    minimum_stock = ?,
				    image_path = ?,
				    description = ?
				WHERE code = ?
				""";

		// Abre una conexión con la base de datos y prepara la sentencia SQL.
		//
		// Se utiliza PreparedStatement para enviar la información de forma
		// segura, evitando errores de formato y posibles ataques de SQL Injection.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			
			// Asigna los nuevos valores del producto.
			statement.setString(1, product.getName());
			statement.setString(2, product.getBrand());
			statement.setInt(3, product.getCategory());
			statement.setString(4, product.getStatus());
			statement.setDouble(5, product.getPurchasePrice());
			statement.setDouble(6, product.getSalePrice());
			statement.setString(7, product.getEntryDate().toString());
			statement.setInt(8, product.getCurrentStock());
			statement.setInt(9, product.getMinimumStock());
			statement.setString(10, product.getImagePath());
			statement.setString(11, product.getDetailedDescription());

			// Indica qué producto debe actualizarse.
			statement.setInt(12, product.getCode());

			// Ejecuta la actualización.
			statement.executeUpdate();
		}
	}

	/**
	 * Busca un producto por su código.
	 *
	 * Si existe un registro con el código indicado, se construye y devuelve un
	 * objeto {@code ProductModel} con la información almacenada en la base de
	 * datos. Si no existe, el método devuelve {@code null}.
	 *
	 * @param code código del producto a buscar.
	 * @return producto encontrado o {@code null} si no existe.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public ProductModel findByCode(int code) throws SQLException {

		// Sentencia SQL que recupera un producto a partir de su código.
		String sql = """
				SELECT *
				FROM products
				WHERE code = ?
				""";

		// Abre una conexión con la base de datos y prepara la consulta.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			// Reemplaza el parámetro por el código recibido.
			statement.setInt(1, code);

			// Ejecuta la consulta.
			ResultSet resultSet = statement.executeQuery();
			
			// Si existe un registro, construye el objeto ProductModel.
			if (resultSet.next()) {
				return buildProduct(resultSet);
			}
			
			// Si no existe el producto, retorna null.
			return null;
		}
	}

	/**
	 * Construye un objeto ProductModel a partir del registro actual del ResultSet.
	 *
	 * @param resultSet resultado de la consulta.
	 * @return producto construido.
	 * @throws SQLException si ocurre un error al leer los datos.
	 */
	private ProductModel buildProduct(ResultSet resultSet) throws SQLException {

		ProductModel product = new ProductModel();

		product.setCode(resultSet.getInt("code"));
		product.setName(resultSet.getString("name"));
		product.setBrand(resultSet.getString("brand"));
		product.setCategory(resultSet.getInt("category_id"));
		product.setStatus(resultSet.getString("status"));

		product.setPurchasePrice(resultSet.getDouble("purchase_price"));
		product.setSalePrice(resultSet.getDouble("sale_price"));

		product.setEntryDate(LocalDate.parse(resultSet.getString("entry_date")));

		product.setCurrentStock(resultSet.getInt("current_stock"));
		product.setMinimumStock(resultSet.getInt("minimum_stock"));

		product.setImagePath(resultSet.getString("image_path"));
		product.setDetailedDescription(resultSet.getString("description"));

		return product;
	}

	/**
	 * Obtiene todos los productos almacenados en la base de datos.
	 *
	 * Recupera todos los registros de la tabla de productos y construye una lista
	 * de objetos {@code ProductModel} con la información obtenida.
	 *
	 * @return lista de productos almacenados.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public ArrayList<ProductModel> findAll() throws SQLException {

		// Lista donde se almacenarán los productos obtenidos de la base de datos.
		ArrayList<ProductModel> products = new ArrayList<>();

		// Sentencia SQL que recupera todos los productos.
		String sql = """
				SELECT *
				FROM products
				ORDER BY name COLLATE NOCASE
				""";

		// Abre una conexión con la base de datos y prepara la consulta.
		//
		// El bloque try-with-resources garantiza que tanto la conexión
		// como el PreparedStatement se cierren automáticamente.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			// Ejecuta la consulta.
			ResultSet resultSet = statement.executeQuery();

			// Recorre todos los registros obtenidos.
			while (resultSet.next()) {

				// Construye el producto y lo agrega a la lista.
				products.add(buildProduct(resultSet));
			}
		}

		// Retorna la lista de productos recuperados.
		return products;
	}

	/**
	 * Verifica si existe un producto con el código indicado.
	 *
	 * @param code código del producto.
	 * @return true si el producto existe, false en caso contrario.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public boolean existsByCode(int code) throws SQLException {
		return findByCode(code) != null;
	}
	
	/**
	 * Verifica si existe un producto con el nombre indicado.
	 *
	 * La comparación se realiza ignorando mayúsculas y minúsculas.
	 *
	 * @param name nombre del producto.
	 * @return true si existe un producto con ese nombre, false en caso contrario.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public boolean existsByName(String name) throws SQLException {
		// Sentencia SQL que busca un producto por nombre.
		String sql = """
				SELECT 1
				FROM products
				WHERE LOWER(name) = LOWER(?)
				LIMIT 1
				""";
		// Abre una conexión con la base de datos y prepara la consulta.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			// Reemplaza el parámetro por el nombre recibido.
			statement.setString(1, name);
			// Ejecuta la consulta.
			ResultSet resultSet = statement.executeQuery();
			// Si existe al menos un registro, retorna true.
			return resultSet.next();
		}
	}

	/**
	 * Obtiene todos los productos cuyo stock actual es menor o igual al stock
	 * mínimo permitido.
	 *
	 * @return lista de productos con bajo stock.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public ArrayList<ProductModel> findLowStock() throws SQLException {
		ArrayList<ProductModel> products = new ArrayList<>();
		String sql = """
				SELECT *
				FROM products
				WHERE current_stock <= minimum_stock
				ORDER BY current_stock ASC
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
				products.add(buildProduct(resultSet));
			}
		}
		return products;
	}

	/**
	 * Elimina un producto de la base de datos.
	 *
	 * El producto se identifica mediante su código.
	 *
	 * @param code código del producto.
	 * @throws SQLException si ocurre un error durante la eliminación.
	 */
	public void delete(int code) throws SQLException {
		// Sentencia SQL encargada de eliminar el producto.
		String sql = """
				DELETE
				FROM products
				WHERE code = ?
				""";
		// Abre una conexión con la base de datos y prepara la sentencia.
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			// Indica qué producto debe eliminarse.
			statement.setInt(1, code);
			// Ejecuta la eliminación.
			statement.executeUpdate();
		}
	}
	
}
