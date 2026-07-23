package com.uptc.camargo.siaucho.presenter;

import java.sql.SQLException;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.dao.UserDAO;
import com.uptc.camargo.siaucho.enums.UserStatus;
import com.uptc.camargo.siaucho.forms.LoginForm;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.runner.Main;
import com.uptc.camargo.siaucho.security.PasswordUtils;
import com.uptc.camargo.siaucho.view.LoginView;

public class LoginPresenter {

	// Vista del inicio de sesión
	private LoginView view;

	// DAO encargado de acceder a los usuarios
	private UserDAO userDAO;

	/**
	 * Inicializa el presenter del inicio de sesión.
	 *
	 * @param view vista del inicio de sesión
	 */
	public LoginPresenter(LoginView view) {
		this.view = view;
		this.userDAO = new UserDAO();
	}

	/**
	 * Procesa el intento de inicio de sesión.
	 *
	 * @param userName nombre de usuario ingresado
	 * @param password contraseña ingresada
	 */
	public void onClickLogin(String userName, String password) {

		LoginForm form = new LoginForm(userName, password);
		if (!form.validate()) {
			showErrors(form);
			return;
		}
		try {
			// Buscar usuario
			UserModel user = userDAO.findByUserName(form.getUserName());

			// Verificar existencia
			if (user == null) {
				view.showMessage("Usuario o contraseña incorrectos.");
				return;
			}

			// Verificar estado
			if (!UserStatus.ACTIVE.getValue().equals(user.getStatus())) {
				view.showMessage("El usuario se encuentra inactivo.");
				return;
			}

			// Verificar contraseña
			if (!PasswordUtils.verify(form.getPassword(), user.getPassword())) {
				view.showMessage("Usuario o contraseña incorrectos.");
				return;
			}

			// Inicio de sesión exitoso
			view.dispose();
			Main.homeDashboardView(user);
		} catch (SQLException e) {
			view.showMessage("Ocurrió un error al iniciar sesión.");
			e.printStackTrace();
		}
		
	}

	/**
	 * Muestra los errores de validación del formulario.
	 *
	 * @param form formulario validado
	 */
	private void showErrors(LoginForm form) {
		
		ArrayList<String> errors = form.getErrors();
		String message = "Correcciones necesarias:";
		for (String error : errors) {
			message += "\n" + error;
		}
		view.showMessage(message);
		
	}

}