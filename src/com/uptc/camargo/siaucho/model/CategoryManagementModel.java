package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class CategoryManagementModel {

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
     * reemplaza la lista de categorías
     *
     * @param categories nueva lista de categorías
     */
    public void setCategories(ArrayList<CategoryModel> categories) {
        this.categories = categories;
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
    
}
