package com.uptc.camargo.siaucho.presenter;

import java.sql.SQLException;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.dao.UserDAO;
import com.uptc.camargo.siaucho.model.UserManagementModel;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.view.UserManagementView;
import com.uptc.camargo.siaucho.view.UserView;

public class UserManagementPresenter {

	private UserManagementModel model;
	private UserManagementView view;
	private UserDAO userDAO;

	public UserManagementPresenter(UserManagementModel model, UserManagementView view) {
		this.model = model;
		this.view = view;
		this.userDAO = new UserDAO();
	}

	/**
	 * abre la vista para crear un nuevo usuario
	 */
	public void addUserView() {
		UserModel model = new UserModel();
		UserView view = new UserView();
		UserPresenter presenter = new UserPresenter(model, view, false);
		view.setPresenter(presenter);
		presenter.setPresenter(this);
		view.setVisible(true);
	}

	/**
	 * abre la vista para editar un usuario existente
	 *
	 * @param user usuario que se va a editar
	 */
	public void editUserView(UserModel user) {
		UserView view = new UserView(user);
		UserPresenter presenter = new UserPresenter(user, view, true);
		view.setPresenter(presenter);
		presenter.setPresenter(this);
		view.setVisible(true);
	}

	public void showView() {
		loadUsers();
		view.setVisible(true);
	}

	/**
	 * abre la vista de edición según el nombre de usuario
	 *
	 * @param userName nombre de usuario
	 */
	public void editUser(int id) {
		try {
			UserModel user = userDAO.findById(id);
			if (user != null) {
				editUserView(user);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void loadUsers() {
		try {
			model.setUsers(userDAO.findAll());
			view.loadTable(model.getUsers());
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * busca usuarios por nombre según el texto ingresado en la vista
	 */
	public void searchUser() {
		String text = view.getSearchText().trim();
		if (text.isEmpty()) {
			view.loadTable(model.getUsers());
			return;
		}
		ArrayList<UserModel> result = new ArrayList<>();
		for (UserModel user : model.getUsers()) {
			if (user.getUserName().toLowerCase().contains(text.toLowerCase())) {
				result.add(user);
			}
		}
		view.loadTable(result);
	}

	/**
	 * agrega un nuevo usuario al modelo y lo guarda en la base de datos
	 *
	 * @param user usuario a agregar
	 */
	public void addUser(UserModel user) {
		try {
			userDAO.insert(user);
			loadUsers();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * guarda los cambios realizados a un usuario existente
	 *
	 * @param user usuario con datos actualizados
	 */
	public void updateUser(UserModel user) {
		try {
			userDAO.update(user);
			loadUsers();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
