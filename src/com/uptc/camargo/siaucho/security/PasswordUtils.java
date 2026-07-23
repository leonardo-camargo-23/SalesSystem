package com.uptc.camargo.siaucho.security;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Clase utilitaria para el manejo seguro de contraseñas.
 *
 * Permite generar el hash de una contraseña y verificar posteriormente si una
 * contraseña ingresada coincide con el hash almacenado.
 */
public final class PasswordUtils {

	/**
	 * Constructor privado para impedir la creación de instancias.
	 */
	private PasswordUtils() {

	}

	/**
	 * Genera el hash BCrypt de una contraseña.
	 *
	 * @param password contraseña en texto plano.
	 * @return hash BCrypt generado.
	 */
	public static String hash(String password) {
		return BCrypt.hashpw(password, BCrypt.gensalt());
	}

	/**
	 * Verifica si una contraseña coincide con un hash BCrypt.
	 *
	 * @param password contraseña ingresada por el usuario.
	 * @param hash     hash almacenado en la base de datos.
	 * @return true si la contraseña es correcta.
	 */
	public static boolean verify(String password, String hash) {
		return BCrypt.checkpw(password, hash);
	}

}
