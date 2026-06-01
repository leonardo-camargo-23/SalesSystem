package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

public class CategoryManagementModel {

    private ArrayList<CategoryModel> categories;

    public CategoryManagementModel() {
        this.categories = new ArrayList<>();
    }

    public ArrayList<CategoryModel> getCategories() {
        return categories;
    }

    public void setCategories(ArrayList<CategoryModel> categories) {
        this.categories = categories;
    }

    public void addCategory(CategoryModel category) {
        categories.add(category);
    }

    public boolean removeCategory(CategoryModel category) {
        return categories.remove(category);
    }

    public CategoryModel getCategoryById(int id) {
        for (CategoryModel category : categories) {
            if (category.getId() == id) {
                return category;
            }
        }
        return null;
    }

    public int size() {
        return categories.size();
    }

    public void clear() {
        categories.clear();
    }
}
