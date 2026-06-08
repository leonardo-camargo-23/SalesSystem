package com.uptc.camargo.siaucho.model;

public class UserModel {

    // Nombre de usuario
    private String userName;
    // Contraseña del usuario
    private String password;
    // Rol asignado al usuario
    private String role;
    // Estado del usuario
    private String status;

    public UserModel() {
        
    }

    public UserModel(String userName, String password, String role, String status) {
        this.userName = userName;
        this.password = password;
        this.role = role;
        this.status = status;
    }

    // GETTERS Y SETTERS //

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

}
