package com.uptc.camargo.siaucho.presenter;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.forms.CreateCategoryForm;
import com.uptc.camargo.siaucho.forms.UpdateCategoryForm;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.view.CategoryView;

/**
 * Presenter encargado de manejar la lógica de la vista de categoría (crear y
 * editar categorías desde el formulario)
 */
public class CategoryPresenter {
	
	// modelo de la categoría actual
	private CategoryModel model;
	// vista del formulario de categoría
	private CategoryView view;
	// presenter principal de gestión de categorías
	private CategoryManagementPresenter presenter;

	public CategoryPresenter() {
		
	}

	/**
	 * constructor
	 *
	 * @param model modelo de categoría
	 * @param view  vista del formulario
	 */
	public CategoryPresenter(CategoryModel model, CategoryView view) {
		this.model = model;
		this.view = view;
	}

	/**
	 * guarda los cambios realizados a una categoría existente
	 *
	 * @param idText      id en formato texto ingresado en el formulario
	 * @param name        nombre de la categoría
	 * @param description descripción de la categoría
	 * @param color       color seleccionado
	 * @param status      estado de la categoría
	 */
	public void onClickEditCategory(String idText, String name, String description, Color color, String status) {
		UpdateCategoryForm form = new UpdateCategoryForm(idText, name, description, color, status);
		if (form.validate()) {
			model.setId(form.getId());
			model.setName(form.getName());
			model.setDescription(form.getDescription());
			model.setColor(form.getColor());
			model.setStatus(form.getStatus());
			try {
				presenter.updateCategory(model);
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

	/**
	 * agrega una nueva categoría al sistema
	 *
	 * @param idText      id en formato texto ingresado en el formulario
	 * @param name        nombre de la categoría
	 * @param description descripción de la categoría
	 * @param color       color seleccionado
	 * @param status      estado de la categoría
	 */
	public void onClickAddCategory(String name, String description, Color color, String status) {
		CreateCategoryForm form = new CreateCategoryForm(name, description, color, status);
		if (form.validate()) {
			if (presenter.existsCategoryByName(name)) {
				view.showMessage("El nombre ingresado ya existe");
				return;
			}
			model.setName(form.getName());
			model.setDescription(form.getDescription());
			model.setColor(form.getColor());
			model.setStatus(form.getStatus());
			try {
				presenter.addCategory(model);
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

	/**
	 * asigna el presenter principal de gestión de categorías
	 *
	 * @param presenter presenter principal
	 */
	public void setPresenter(CategoryManagementPresenter presenter) {
		this.presenter = presenter;
	}

}