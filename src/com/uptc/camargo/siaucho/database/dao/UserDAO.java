package com.uptc.camargo.siaucho.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.DatabaseConnection;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.security.PasswordUtils;

public class UserDAO {

	/**
	 * Crea la tabla de usuarios en la base de datos si aún no existe.
	 *
	 * La tabla almacena la información necesaria para la autenticación y
	 * administración de usuarios del sistema.
	 */
	public void createTable() {

		String sql = """
				CREATE TABLE IF NOT EXISTS users (
				    id INTEGER PRIMARY KEY AUTOINCREMENT,
				    username TEXT NOT NULL UNIQUE,
				    password TEXT NOT NULL,
				    role TEXT NOT NULL,
				    status TEXT NOT NULL
				);
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				Statement statement = connection.createStatement()) {
			statement.execute(sql);
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	/**
	 * Inserta un nuevo usuario en la base de datos.
	 *
	 * Antes de almacenar el usuario, la contraseña es cifrada mediante BCrypt para
	 * evitar guardar información sensible en texto plano.
	 *
	 * @param user usuario que se desea registrar
	 * @throws SQLException si ocurre un error durante la inserción
	 */
	public void insert(UserModel user) throws SQLException {

		String sql = """
				INSERT INTO users (
				    username,
				    password,
				    role,
				    status
				)
				VALUES (?, ?, ?, ?)
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, user.getUserName());
			statement.setString(2, PasswordUtils.hash(user.getPassword()));
			statement.setString(3, user.getRole());
			statement.setString(4, user.getStatus());
			statement.executeUpdate();
		}

	}
	
	/**
	 * Actualiza un usuario existente.
	 *
	 * @param user usuario con la información actualizada
	 * @throws SQLException si ocurre un error durante la actualización
	 */
	public void update(UserModel user) throws SQLException {

		String sql = """
				UPDATE users
				SET username = ?,
				    password = ?,
				    role = ?,
				    status = ?
				WHERE id = ?
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, user.getUserName());
			statement.setString(2, PasswordUtils.hash(user.getPassword()));
			statement.setString(3, user.getRole());
			statement.setString(4, user.getStatus());
			statement.setInt(5, user.getId());
			statement.executeUpdate();
		}

	}
	
	/**
	 * Busca un usuario por su identificador.
	 *
	 * @param id identificador del usuario
	 * @return usuario encontrado o null si no existe
	 * @throws SQLException si ocurre un error al consultar la base de datos
	 */
	public UserModel findById(int id) throws SQLException {

		String sql = """
				SELECT
				    id,
				    username,
				    password,
				    role,
				    status
				FROM users
				WHERE id = ?
				""";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					return new UserModel(
						    result.getInt("id"),
						    result.getString("username"),
						    result.getString("password"),
						    result.getString("role"),
						    result.getString("status")
							);
				}
			}
		}
		return null;

	}
	
	/**
	 * Busca un usuario por su nombre de usuario.
	 *
	 * @param userName nombre de usuario
	 * @return usuario encontrado o null si no existe
	 * @throws SQLException si ocurre un error durante la consulta
	 */
	public UserModel findByUserName(String userName) throws SQLException {

		String sql = """
				SELECT
				    id,
				    username,
				    password,
				    role,
				    status
				FROM users
				WHERE username = ?
				""";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, userName);
			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					return new UserModel(
	                        result.getInt("id"),
	                        result.getString("username"),
	                        result.getString("password"),
	                        result.getString("role"),
	                        result.getString("status"));
				}
			}
		}
		return null;
	}
	
	/**
	 * Obtiene todos los usuarios registrados en la base de datos.
	 *
	 * @return lista con todos los usuarios almacenados
	 * @throws SQLException si ocurre un error durante la consulta
	 */
	public ArrayList<UserModel> findAll() throws SQLException {

		ArrayList<UserModel> users = new ArrayList<>();
		String sql = """
				SELECT
				    id,
				    username,
				    password,
				    role,
				    status
				FROM users
				ORDER BY username
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet result = statement.executeQuery()) {
			while (result.next()) {
				users.add(new UserModel(
					    result.getInt("id"),
					    result.getString("username"),
					    result.getString("password"),
					    result.getString("role"),
					    result.getString("status")
						));
			}
		}
		return users;

	}
	
	/**
	 * Verifica si ya existe un usuario con el nombre de usuario indicado.
	 *
	 * @param userName nombre de usuario a buscar
	 * @return true si el usuario existe; false en caso contrario
	 * @throws SQLException si ocurre un error durante la consulta
	 */
	public boolean existsByUserName(String userName) throws SQLException {
		return findByUserName(userName) != null;
	}
	
	/**
	 * Verifica si existe un usuario con el identificador indicado.
	 *
	 * @param id identificador del usuario
	 * @return true si el usuario existe; false en caso contrario
	 * @throws SQLException si ocurre un error durante la consulta
	 */
	public boolean existsById(int id) throws SQLException {
		return findById(id) != null;
	}

}