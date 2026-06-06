package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.forms.LoginForm;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.runner.Main;
import com.uptc.camargo.siaucho.view.LoginView;

public class LoginPresenter {

    // Modelo del usuario (actualmente no se utiliza en esta clase)
    private UserModel model;

    // Vista del inicio de sesión
    private LoginView view;

    // Presenter encargado de la gestión de usuarios
    private UserManagementPresenter presenter;

    /**
     * Inicializa el presenter del inicio de sesión.
     *
     * @param model Modelo del usuario (actualmente no utilizado).
     * @param view  Vista del inicio de sesión.
     */
    public LoginPresenter(UserModel model, LoginView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Procesa el intento de inicio de sesión.
     *
     * @param userName Nombre de usuario ingresado.
     * @param password Contraseña ingresada.
     */
    public void onClickLogin(String userName, String password) {
        LoginForm form = new LoginForm(userName, password);
        if (form.validate()) {
            UserModel user = presenter.verifyUser(form.getUserName(), form.getPassword());
            if (user != null) {
                view.dispose();
                Main.homeDashboardView(user);
            } else {
                view.showMessage("Usuario o contraseña incorrectos");
            }
        } else {
            showErrors(form);
        }
    }

    /**
     * Muestra los errores de validación del formulario.
     *
     * @param form Formulario con los errores detectados.
     */
    private void showErrors(LoginForm form) {
        ArrayList<String> errors = form.getErrors();
        String message = "Correcciones necesarias:";
        for (String error : errors) {
            message += "\n" + error;
        }
        view.showMessage(message);
    }

    /**
     * Establece el presenter de gestión de usuarios.
     *
     * @param presenter Presenter encargado de la gestión de usuarios.
     */
    public void setPresenter(UserManagementPresenter presenter) {
        this.presenter = presenter;
    }

}