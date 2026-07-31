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
	 * Obtiene las credenciales ingresadas desde la vista, valida la información y
	 * autentica al usuario antes de permitir el acceso al sistema.
	 */
	public void onClickLogin() {
		// Obtener los datos ingresados en la vista.
		LoginForm form = new LoginForm(view.getUserName(), view.getPassword());

		// Validar la información del formulario.
		if (!form.validate()) {
			showErrors(form);
			return;
		}
		try {
			// Buscar el usuario en la base de datos.
			UserModel user = userDAO.findByUserName(form.getUserName());
			// Verificar que el usuario exista.
			if (user == null) {
				view.showMessage("Usuario o contraseña incorrectos.");
				return;
			}
			// Verificar que el usuario se encuentre activo.
			if (!UserStatus.ACTIVE.getValue().equals(user.getStatus())) {
				view.showMessage("El usuario se encuentra inactivo.");
				return;
			}
			
			// Verificar que la contraseña sea correcta.
			if (!PasswordUtils.verify(form.getPassword(), user.getPassword())) {
				view.showMessage("Usuario o contraseña incorrectos.");
				return;
			}
			
			// Cerrar la ventana de inicio de sesión.
			view.dispose();

			// Abrir la ventana principal del sistema.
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