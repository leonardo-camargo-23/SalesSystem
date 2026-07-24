package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class UserManagementModel {

	// Lista de usuarios cargados en memoria.
	private ArrayList<UserModel> users;

	/**
	 * Inicializa la lista de usuarios.
	 */
	public UserManagementModel() {
		users = new ArrayList<>();
	}

	/**
	 * Establece la lista de usuarios.
	 *
	 * @param users lista de usuarios.
	 */
	public void setUsers(ArrayList<UserModel> users) {
		this.users = users;
	}

	/**
	 * Obtiene la lista de usuarios.
	 *
	 * @return lista de usuarios.
	 */
	public ArrayList<UserModel> getUsers() {
		return users;
	}

}