package com.uptc.camargo.siaucho.forms;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.enums.UserStatus;
import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class UpdateUserForm implements BaseFormInterface {

	// DATOS UI (texto recibido del formulario) //

	private String userName;
	private String password;
	private String role;
	private String status;

	// VALIDACIÓN //

	private boolean valid;
	private ArrayList<String> errors;

	public UpdateUserForm(String userName, String password, String role, String status) {
		this.userName = clean(userName);
		this.password = clean(password);
		this.role = clean(role);
		this.status = clean(status);
		this.valid = true;
		this.errors = new ArrayList<>();
	}

	// VALIDACIÓN PRINCIPAL //

	@Override
	public boolean validate() {

		errors.clear();
		valid = true;

		// USERNAME
		if (userName.isBlank()) {
			addError("El nombre de usuario es obligatorio");
		} else if (userName.length() < 3) {
			addError("El nombre de usuario debe tener al menos 3 caracteres");
		}

		if (userName.contains(" ")) {
			addError("El nombre de usuario no puede contener espacios");
		}

		// PASSWORD (OPCIONAL EN EDICIÓN)
		if (!password.isBlank() && password.length() < 8) {
			addError("La contraseña debe tener al menos 8 caracteres");
		}

		// ROLE
		if (role.isBlank()) {
			addError("El rol es obligatorio");
		}

		// STATUS
		if (status.isBlank()) {
			status = UserStatus.ACTIVE.getValue();
		}

		return valid;
	}

	// MÉTODO AUXILIAR PARA ERRORES //

	private void addError(String msg) {
		errors.add(msg);
		valid = false;
	}

	// LIMPIEZA DE DATOS //

	private String clean(String value) {
		return value == null ? "" : value.trim();
	}

	// GETTERS //

	public String getUserName() {
		return userName;
	}

	public String getPassword() {
		return password;
	}

	public String getRole() {
		return role;
	}

	public String getStatus() {
		return status;
	}

	@Override
	public ArrayList<String> getErrors() {
		return errors;
	}

}
