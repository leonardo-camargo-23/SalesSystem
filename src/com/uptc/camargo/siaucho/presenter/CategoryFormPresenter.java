package com.uptc.camargo.siaucho.presenter;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.forms.CategoryForm;
import com.uptc.camargo.siaucho.model.CategoryFormModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.CategoryXmlManager;
import com.uptc.camargo.siaucho.view.CategoryFormView;

public class CategoryFormPresenter {

    private CategoryFormModel model;
    private CategoryFormView view;
    private CategoryXmlManager xmlManager;
    private boolean editMode;

    public CategoryFormPresenter() {
    }

    public CategoryFormPresenter(CategoryFormModel model, CategoryFormView view) {
        this.model = model;
        this.view = view;
        xmlManager = new CategoryXmlManager();
        this.editMode = false;
    }
    
    public CategoryFormPresenter(CategoryFormModel model, CategoryFormView view, CategoryFormModel category) {
        this.model = model;
        this.view = view;
        xmlManager = new CategoryXmlManager();
        this.editMode = true;
    }

    public void onClickAddCategory(String idText, String name, String description, Color color, String status) {
        // Crear formulario para validar
        CategoryForm form = new CategoryForm(idText, name, description, color, status);
        // Validar formulario
        if (form.validate()) {
            // Pasar datos al modelo
            this.model.setId(form.getId());
            this.model.setName(form.getName());
            this.model.setDescription(form.getDescription());
            this.model.setColor(form.getColor());
            this.model.setStatus(form.getStatus());

            try {
                // Leer categorías actuales
                ArrayList<CategoryFormModel> categories = xmlManager.readFile();
                // Seguridad
                if (categories == null) {
                    categories = new ArrayList<>();
                }
                // Agregar nueva categoría
                categories.add(this.model);
                // Guardar XML
                xmlManager.saveFile(categories);
                // Mensaje éxito
                view.showMessage("Categoría agregada correctamente");
                view.dispose();
            } catch (Exception e) {
                e.printStackTrace();
                view.showMessage("Error al guardar la categoría");
            }
        } else {
            // Obtener errores
            ArrayList<String> errors = form.getErrors();
            // Construir mensaje
            String finalMessage = "Correcciones necesarias:";
            for (String error : errors) {
                finalMessage += "\n" + error;
            }
            // Mostrar errores
            this.view.showMessage(finalMessage);
        }
    }

    public void onClickEditCategory(String idText, String name, String description, Color color, String status) {
        // Crear formulario para validar
        CategoryForm form = new CategoryForm(idText, name, description, color, status);
        // Validar formulario
        if (form.validate()) {
            try {
                // Leer categorías
                ArrayList<CategoryFormModel> categories = xmlManager.readFile();
                // Recorrer categorías
                for (CategoryFormModel category : categories) {
                    // Buscar por ID
                    if (category.getId() == form.getId()) {
                        // Actualizar datos
                        category.setName(form.getName());
                        category.setDescription(form.getDescription());
                        category.setColor(form.getColor());
                        category.setStatus(form.getStatus());
                        break;
                    }
                }
                // Guardar nuevamente XML
                xmlManager.saveFile(categories);
                // Mensaje éxito
                view.showMessage("Categoría actualizada correctamente");
                view.dispose();
            } catch (Exception e) {
                e.printStackTrace();
                view.showMessage("Error al editar la categoría");
            }
        } else {
            // Obtener errores
            ArrayList<String> errors = form.getErrors();
            // Construir mensaje
            String finalMessage = "Correcciones necesarias:";
            for (String error : errors) {
                finalMessage += "\n" + error;
            }
            // Mostrar errores
            this.view.showMessage(finalMessage);
        }
    }

    public boolean isEditMode() {
        return editMode;
    }

    public void setEditMode(boolean editMode) {
        this.editMode = editMode;
    }
    
}
