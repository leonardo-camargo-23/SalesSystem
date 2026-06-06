package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class UserManagementModel {

    // Lista de usuarios del sistema
    private ArrayList<UserModel> users;

    // Inicializa la lista de usuarios
    public UserManagementModel() { 
        users = new ArrayList<>();
    }

    /**
     * Verifica las credenciales de un usuario activo.
     *
     * @param userName Nombre de usuario.
     * @param password Contraseña del usuario.
     * @return El usuario encontrado si las credenciales son válidas; de lo
     *         contrario, null.
     */
    public UserModel verifyUser(String userName, String password) {
        for (UserModel user : users) {
            if (user.getUserName().equals(userName) && user.getPassword().equals(password)
                    && user.getStatus().equals("Activo")) {
                return user;
            }
        }
        return null;
    }

    /**
     * Establece la lista de usuarios.
     *
     * @param users Lista de usuarios.
     */
    public void setUsers(ArrayList<UserModel> users) {
        this.users = users;
    }

    /**
     * Obtiene la lista de usuarios.
     *
     * @return Lista de usuarios.
     */
    public ArrayList<UserModel> getUsers() {
        return users;
    }

    /**
     * agrega un nuevo usuario a la lista
     *
     * @param user usuario a agregar
     */
    public void addUser(UserModel user) {
        users.add(user);
    }

    /**
     * busca un usuario por su nombre de usuario
     *
     * @param userName nombre de usuario
     * @return usuario encontrado o null si no existe
     */
    public UserModel getUserByUserName(String userName) {
        for (UserModel user : users) {
            if (user.getUserName().equals(userName)) {
                return user;
            }
        }
        return null;
    }

}
