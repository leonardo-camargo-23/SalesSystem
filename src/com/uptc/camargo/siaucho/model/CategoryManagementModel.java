package com.uptc.camargo.siaucho.model;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.view.theme.Colors;

public class CategoryManagementModel {
	
	public static final int GENERAL_CATEGORY_ID = 0;

    // lista de categorías en memoria
    private ArrayList<CategoryModel> categories;

    public CategoryManagementModel() {
        this.categories = new ArrayList<>();
    }
    
	/**
	 * asegura que exista la categoría general dentro de la lista de categorías
	 */
	public void ensureGeneralCategory() {
		if (getCategoryById(GENERAL_CATEGORY_ID) != null) {
			return;
		}
		categories.add(0, new CategoryModel(GENERAL_CATEGORY_ID, "General", "Categoría predeterminada del sistema",
				Color.GRAY, "Activa"));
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
     * obtiene únicamente las categorías activas
     *
     * @return lista de categorías con estado activo
     */
	public ArrayList<CategoryModel> getActiveCategories() {
		ArrayList<CategoryModel> activeCategories = new ArrayList<>();
		for (CategoryModel category : categories) {
			if (category.getStatus() != null && category.getStatus().equalsIgnoreCase("Activa")) {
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
        this.ensureGeneralCategory();
    }

    /**
     * agrega una nueva categoría a la lista
     *
     * @param category categoría a agregar
     */
    public void addCategory(CategoryModel category) {
        categories.add(category);
    }

    /**
     * elimina una categoría de la lista
     *
     * @param category categoría a eliminar
     * @return true si se eliminó correctamente, false si no existía
     */
    public boolean removeCategory(CategoryModel category) {
        return categories.remove(category);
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
	 * genera el siguiente identificador disponible tomando el mayor id existente en
	 * la lista y sumándole una unidad
	 *
	 * @return siguiente id disponible
	 */
	public int generateNextId() {
		int maxId = 0;
		for (CategoryModel category : categories) {
			if (category.getId() > maxId) {
				maxId = category.getId();
			}
		}
		return maxId + 1;
	}

    /**
     * obtiene la cantidad de categorías almacenadas
     *
     * @return número de categorías
     */
    public int size() {
        return categories.size();
    }

    /**
     * elimina todas las categorías de la lista
     */
    public void clear() {
        categories.clear();
    }
    
    /**
     * verifica si ya existe una categoría con el nombre indicado
     *
     * la comparación ignora mayúsculas, minúsculas
     * y espacios al inicio o final del texto
     *
     * @param name nombre de la categoría a buscar
     * @return true si existe una categoría con ese nombre,
     *         false en caso contrario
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
	 * verifica si una categoría corresponde
	 * a la categoría general del sistema
	 *
	 * @param category categoría a evaluar
	 * @return true si es la categoría general
	 */
	public boolean isGeneralCategory(CategoryModel category) {
		return category != null && category.getId() == GENERAL_CATEGORY_ID;
	}

}
