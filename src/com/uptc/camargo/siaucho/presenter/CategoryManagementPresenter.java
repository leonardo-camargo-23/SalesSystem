package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.dao.CategoryDAO;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.view.CategoryManagementView;
import com.uptc.camargo.siaucho.view.CategoryView;

public class CategoryManagementPresenter {

	// modelo que maneja las categorías
	private CategoryManagementModel model;

	// vista principal de gestión de categorías
	private CategoryManagementView view;

	// Objeto encargado de realizar las operaciones CRUD sobre las categorías
	// en la base de datos SQLite.
	private CategoryDAO categoryDAO;

	public CategoryManagementPresenter() {

	}

	public CategoryManagementPresenter(CategoryManagementModel model, CategoryManagementView view) {
		this.model = model;
		this.view = view;
		categoryDAO = new CategoryDAO();
	}

	/**
	 * abre la vista para crear una nueva categoría
	 */
	public void addCategoryView() {
		CategoryModel model = new CategoryModel();
		CategoryView view = new CategoryView();
		CategoryPresenter presenter = new CategoryPresenter(model, view);
		view.setPresenter(presenter);
		presenter.setPresenter(this);
		view.clearCategoryId();
		view.setVisible(true);
	}

	/**
	 * abre la vista para editar una categoría existente
	 *
	 * @param category categoría que se va a editar
	 */
	public void editCategoryView(CategoryModel category) {
		CategoryModel model = new CategoryModel();
		CategoryView view = new CategoryView(category);
		CategoryPresenter presenter = new CategoryPresenter(model, view);
		view.setPresenter(presenter);
		presenter.setPresenter(this);
		view.setVisible(true);
	}

	/**
	 * Carga todas las categorías almacenadas en la base de datos y las muestra en
	 * la tabla de la vista.
	 */
	public void loadCategories() {
		try {
			model.setCategories(categoryDAO.findAll());
			view.loadTable(model.getCategories());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * abre la vista de edición según el id de la categoría
	 *
	 * @param id identificador de la categoría
	 */
	public void editCategory(int id) {
		try {
			CategoryModel category = categoryDAO.findById(id);
			this.editCategoryView(category);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * busca categorías por nombre según el texto ingresado en la vista
	 */
	public void searchCategory() {
		String text = view.getSearchText();
		if (text.isEmpty()) {
			view.loadTable(model.getCategories());
			return;
		}
		ArrayList<CategoryModel> result = new ArrayList<>();
		for (CategoryModel category : model.getCategories()) {
			if (category.getName().toLowerCase().contains(text.toLowerCase())) {
				result.add(category);
			}
		}
		view.loadTable(result);
	}

	/**
	 * agrega una nueva categoría al modelo y la guarda en la base de datos
	 *
	 * @param category categoría a agregar
	 */
	public void addCategory(CategoryModel category) {
		try {
			categoryDAO.insert(category);
			loadCategories();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * guarda los cambios realizados a una categoría existente
	 *
	 * @param category categoría con los datos actualizados
	 */
	public void saveChanges(CategoryModel category) {
		try {
			categoryDAO.update(category);
			loadCategories();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * verifica si ya existe una categoría con el nombre indicado
	 *
	 * @param name nombre de la categoría a buscar
	 * @return true si existe una categoría con ese nombre, false en caso contrario
	 */
	public boolean existsCategoryByName(String name) {
		return model.existsByName(name);
	}

	/**
	 * verifica si la categoría indicada corresponde a la categoría general del
	 * sistema
	 *
	 * @param id identificador de la categoría
	 * @return true si es la categoría general, false en caso contrario
	 */
	public boolean isGeneralCategory(int id) {
		try {
			CategoryModel category = categoryDAO.findById(id);
			if (category == null) {
				return false;
			}
			return model.isGeneralCategory(category);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

}
