package com.uptc.camargo.siaucho.presenter;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.forms.CategoryForm;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.view.CategoryView;

public class CategoryPresenter {

    private CategoryModel model;
    private CategoryView view;
    private CategoryManagementPresenter presenter;
    private boolean editMode;

    public CategoryPresenter() {
    }

    // Constructor modo agregar
    public CategoryPresenter(CategoryModel model, CategoryView view) {
        this.model = model;
        this.view = view;
        this.editMode = false;
    }
    
    // Constructor modo editar
    public CategoryPresenter(CategoryModel model, CategoryView view, CategoryModel category) {
        this.model = model;
        this.view = view;
        this.editMode = true;
    }

    // Metodo para editar
    public void onClickEditCategory(String idText, String name, String description, Color color, String status) {
        CategoryForm form = new CategoryForm(idText, name, description, color, status);
        if (form.validate()) {
            model.setId(form.getId());
            model.setName(form.getName());
            model.setDescription(form.getDescription());
            model.setColor(form.getColor());
            model.setStatus(form.getStatus());
            try {
                presenter.saveChanges(model);
                view.showMessage("Categoría actualizada correctamente");
                view.dispose();
            } catch (Exception e) {
                e.printStackTrace();
                view.showMessage("Error al actualizar la categoría");
            }
        } else {
            ArrayList<String> errors = form.getErrors();
            String finalMessage = "Correcciones necesarias:";
            for (String error : errors) {
                finalMessage += "\n" + error;
            }
            view.showMessage(finalMessage);
        }
    }
    
    // Metodo para agregar
    public void onClickAddCategory(String idText, String name, String description, Color color, String status) {
        CategoryForm form = new CategoryForm(idText, name, description, color, status);
        if (form.validate()) {
            if (form.validate()) {
                model.setId(form.getId());
                model.setName(form.getName());
                model.setDescription(form.getDescription());
                model.setColor(form.getColor());
                model.setStatus(form.getStatus());
            }
            try {
                presenter.updateCategories(model);
                view.showMessage("Categoría agregada correctamente");
                view.dispose();
            } catch (Exception e) {
                e.printStackTrace();
                view.showMessage("Error al guardar la categoría");
            }
        } else {
            ArrayList<String> errors = form.getErrors();
            String finalMessage = "Correcciones necesarias:";
            for (String error : errors) {
                finalMessage += "\n" + error;
            }
            view.showMessage(finalMessage);
        }
    }

    public boolean isEditMode() {
        return editMode;
    }

    public void setEditMode(boolean editMode) {
        this.editMode = editMode;
    }
    
    public void setPresenter(CategoryManagementPresenter presenter) {
        this.presenter = presenter;
    }
    
}
