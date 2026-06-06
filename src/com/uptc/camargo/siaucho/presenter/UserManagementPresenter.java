package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.UserManagementModel;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.UserXmlManager;
import com.uptc.camargo.siaucho.view.UserManagementView;
import com.uptc.camargo.siaucho.view.UserView;

public class UserManagementPresenter {

    private UserManagementModel model;
    private UserManagementView view;
    private UserXmlManager reader;

    public UserManagementPresenter(UserManagementModel model, UserManagementView view) {
        this.model = model;
        this.view = view;
        reader = new UserXmlManager();
    }
    
    /**
     * abre la vista para crear un nuevo usuario
     */
    public void addUserView() {
        UserModel model = new UserModel();
        UserView view = new UserView();
        UserPresenter presenter = new UserPresenter(model, view);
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
        UserModel model = new UserModel();
        UserView view = new UserView(user);
        UserPresenter presenter = new UserPresenter(model, view, user);
        view.setPresenter(presenter);
        presenter.setPresenter(this);
        view.setVisible(true);
    }
    
    public void showView() {
        view.setVisible(true);
    }
    
    /**
     * abre la vista de edición según el nombre de usuario
     *
     * @param userName nombre de usuario
     */
    public void editUser(String userName) {
        this.editUserView(model.getUserByUserName(userName));
    }

    public void loadUsers() {
        try {
            model.setUsers(reader.readFile());
        } catch (Exception e) {
            e.printStackTrace();
        }
        view.loadTable(model.getUsers());
    }

    public UserModel verifyUser(String userName, String password) {
        return model.verifyUser(userName, password);
    }
    
    /**
     * busca usuarios por nombre según el texto ingresado en la vista
     */
    public void searchUser() {
        String text = view.getSearchText();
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
     * agrega un nuevo usuario al modelo y lo guarda en el XML
     *
     * @param user usuario a agregar
     */
    public void addUser(UserModel user) {
        model.addUser(user);
        try {
            reader.saveFile(model.getUsers());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.loadUsers();
    }

    /**
     * guarda los cambios realizados a un usuario existente
     *
     * @param user usuario con datos actualizados
     */
    public void updateUser(UserModel user) {
        for (int i = 0; i < model.getUsers().size(); i++) {
            if (model.getUsers().get(i).getUserName().equals(user.getUserName())) {
                model.getUsers().set(i, user); // reemplaza el usuario
                break;
            }
        }
        try {
            reader.saveFile(model.getUsers());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.loadUsers();
    }

}
