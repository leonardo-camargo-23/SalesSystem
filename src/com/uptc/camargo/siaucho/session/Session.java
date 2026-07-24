package com.uptc.camargo.siaucho.session;

import com.uptc.camargo.siaucho.enums.UserRole;
import com.uptc.camargo.siaucho.model.UserModel;

/**
 * Gestiona la sesión del usuario autenticado.
 */
public class Session {

    // Usuario actualmente autenticado en el sistema
    private static UserModel currentUser;

    /**
     * Obtiene el usuario de la sesión actual.
     *
     * @return Usuario autenticado.
     */
    public static UserModel getCurrentUser() {
        return currentUser;
    }

    /**
     * Establece el usuario de la sesión actual.
     *
     * @param user Usuario autenticado.
     */
    public static void setCurrentUser(UserModel user) {
        currentUser = user;
    }

    /**
     * Cierra la sesión eliminando el usuario actual.
     */
    public static void clear() {
        currentUser = null;
    }
    
    /**
     * Indica si el usuario autenticado es administrador.
     *
     * @return true si el usuario es administrador.
     */
    public static boolean isAdministrator() {
        return currentUser != null
                && UserRole.ADMINISTRATOR.getValue().equals(currentUser.getRole());
    }

}