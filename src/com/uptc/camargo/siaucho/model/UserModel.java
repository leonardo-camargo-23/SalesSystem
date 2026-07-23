package com.uptc.camargo.siaucho.model;

public class UserModel {
	
	// Id del usuario.
	private int id;

	// Nombre de usuario utilizado para iniciar sesión.
	private String userName;

	// Contraseña del usuario.
	private String password;

	// Rol asignado al usuario dentro del sistema.
	private String role;

	// Estado actual del usuario (Activo o Inactivo).
	private String status;

    public UserModel() {
        
    }
    
    public UserModel(int id, String userName, String password, String role, String status) {
		this.id = id;
		this.userName = userName;
		this.password = password;
		this.role = role;
		this.status = status;
	}

	public UserModel(String userName, String password, String role, String status) {
        this.userName = userName;
        this.password = password;
        this.role = role;
        this.status = status;
    }

    // GETTERS Y SETTERS //
    
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

    public String getUserName() {
        return userName;
    }

	public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return userName;
    }

}
