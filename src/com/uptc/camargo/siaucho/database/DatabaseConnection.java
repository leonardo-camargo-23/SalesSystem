package com.uptc.camargo.siaucho.database;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

	private static final Path DATABASE_PATH = Paths.get(System.getProperty("user.home"), "app-data", "data",
			"salesystem.db");

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:sqlite:" + DATABASE_PATH.toString();
		return DriverManager.getConnection(url);
	}

}
