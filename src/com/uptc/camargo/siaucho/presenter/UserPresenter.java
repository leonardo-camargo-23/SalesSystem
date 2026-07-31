package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.forms.UpdateUserForm;
import com.uptc.camargo.siaucho.forms.UserForm;
import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.security.PasswordUtils;
import com.uptc.camargo.siaucho.view.UserView;

/**
 * Presenter encargado de manejar la lógica del formulario de usuario (crear y
 * editar usuarios desde la vista)
 */
public class UserPresenter {

    // modelo del usuario actual
    private UserModel model;
    // vista del formulario
    private UserView view;
    // presenter de gestión de usuarios
    private UserManagementPresenter presenter;
    // indica si está en modo edición o creación
    private boolean editMode;

    public UserPresenter() {

    }

	/**
	 * Constructor encargado de inicializar el presenter del formulario de usuario.
	 *
	 * Se utiliza tanto para el registro de nuevos usuarios como para la edición de
	 * usuarios existentes, dependiendo del valor del parámetro {@code editMode}.
	 *
	 * @param model    modelo del usuario asociado al formulario
	 * @param view     vista del formulario de usuario
	 * @param editMode {@code true} si el formulario se encuentra en modo edición;
	 *                 {@code false} si se utilizará para registrar un nuevo usuario
	 */
	public UserPresenter(UserModel model, UserView view, boolean editMode) {
		this.model = model;
		this.view = view;
		this.editMode = editMode;
	}

	/**
	 * agrega un nuevo usuario
	 */
	public void onClickAddUser(String userName, String password, String role, String status) {
		UserForm form = new UserForm(userName, password, role, status);
		if (form.validate()) {
			model.setUserName(form.getUserName());
			model.setPassword(PasswordUtils.hash(form.getPassword()));
			model.setRole(form.getRole());
			model.setStatus(form.getStatus());
			try {
				presenter.addUser(model);
				view.showMessage("Usuario agregado correctamente");
				view.dispose();
			} catch (Exception e) {
				e.printStackTrace();
				view.showMessage("Error al guardar el usuario");
			}
		} else {
			showErrors(form);
		}
	}

	/**
	 * edita un usuario existente
	 */
	public void onClickEditUser(String userName, String password, String role, String status) {
		UpdateUserForm form = new UpdateUserForm(userName, password, role, status);
		if (form.validate()) {
			model.setUserName(form.getUserName());
			model.setPassword(form.getPassword());
			model.setRole(form.getRole());
			model.setStatus(form.getStatus());
			try {
				presenter.updateUser(model);
				view.showMessage("Usuario actualizado correctamente");
				view.dispose();
			} catch (Exception e) {
				e.printStackTrace();
				view.showMessage("Error al actualizar el usuario");
			}
		} else {
			showErrors(form);
		}
	}

	/**
	 * muestra errores del formulario
	 */
	private void showErrors(BaseFormInterface form) {
		ArrayList<String> errors = form.getErrors();
		String message = "Correcciones necesarias:";
		for (String error : errors) {
			message += "\n" + error;
		}
		view.showMessage(message);
	}

	/**
	 * indica si está en modo edición
	 */
	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}

	/**
	 * conecta con el presenter de gestión de usuarios
	 */
	public void setPresenter(UserManagementPresenter presenter) {
		this.presenter = presenter;
	}

}
