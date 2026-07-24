package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.enums.CategoryStatus;

public class CategoryManagementModel {

	public static final int GENERAL_CATEGORY_ID = 1;

	// lista de categorías en memoria
	private ArrayList<CategoryModel> categories;

	public CategoryManagementModel() {
		this.categories = new ArrayList<>();
	}

	/**
	 * obtiene la lista de categorías
	 *
	 * @return lista de categorías actuales
	 */
	public ArrayList<CategoryModel> getCategories() {
		return categories;
	}

	/**
	 * Obtiene únicamente las categorías activas.
	 *
	 * @return lista de categorías con estado activo.
	 */
	public ArrayList<CategoryModel> getActiveCategories() {
		ArrayList<CategoryModel> activeCategories = new ArrayList<>();
		for (CategoryModel category : categories) {
			if (CategoryStatus.ACTIVE.getValue().equals(category.getStatus())) {
				activeCategories.add(category);
			}
		}
		return activeCategories;
	}

	/**
	 * reemplaza la lista de categorías
	 *
	 * @param categories nueva lista de categorías
	 */
	public void setCategories(ArrayList<CategoryModel> categories) {
		this.categories = categories;
	}

	/**
	 * busca una categoría por su id
	 *
	 * @param id identificador de la categoría
	 * @return categoría encontrada o null si no existe
	 */
	public CategoryModel getCategoryById(int id) {
		for (CategoryModel category : categories) {
			if (category.getId() == id) {
				return category;
			}
		}
		return null;
	}

	/**
	 * verifica si ya existe una categoría con el nombre indicado
	 *
	 * la comparación ignora mayúsculas, minúsculas y espacios al inicio o final del
	 * texto
	 *
	 * @param name nombre de la categoría a buscar
	 * @return true si existe una categoría con ese nombre, false en caso contrario
	 */
	public boolean existsByName(String name) {
		if (name == null) {
			return false;
		}
		String normalizedName = name.trim();
		for (CategoryModel category : categories) {
			if (category.getName() != null && category.getName().trim().equalsIgnoreCase(normalizedName)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Indica si esta categoría corresponde a la categoría general del sistema.
	 *
	 * @return {@code true} si la categoría es la categoría general; 
	 *         {@code false} en caso contrario.
	 */
	public boolean isGeneralCategory(CategoryModel category) {
		return category != null && category.getId() == GENERAL_CATEGORY_ID;
	}

}
