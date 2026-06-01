package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.CategoryXmlManager;
import com.uptc.camargo.siaucho.view.CategoryManagementView;
import com.uptc.camargo.siaucho.view.CategoryView;

public class CategoryManagementPresenter {

    private CategoryManagementModel model;
    private CategoryManagementView view;
    private CategoryXmlManager reader;
    
    public CategoryManagementPresenter() {

    }

    public CategoryManagementPresenter(CategoryManagementModel model, CategoryManagementView view) {
        this.model = model;
        this.view = view;
        reader = new CategoryXmlManager();
    }
    
    public void addCategoryView() {
        CategoryModel model = new CategoryModel();
        CategoryView view = new CategoryView();
        CategoryPresenter presenter = new CategoryPresenter(model,view);
        view.setPresenter(presenter);
        presenter.setPresenter(this);
        view.setVisible(true);  
    }
    
    public void editCategoryView(CategoryModel category) {
        CategoryModel model = new CategoryModel();
        CategoryView view = new CategoryView(category);
        CategoryPresenter presenter = new CategoryPresenter(model,view);
        view.setPresenter(presenter);
        presenter.setPresenter(this);
        view.setVisible(true);   
    }

    public void loadCategories() {
        try {
            model.setCategories(reader.readFile());
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        view.loadTable(model.getCategories());
    }
    
    public void editCategory(int id) {
        this.editCategoryView(model.getCategoryById(id));
    }
    
    public void addCategory() {
        this.addCategoryView();
    }
    
    // Busca una categoria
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
    
    // Agrega una nueva categoria
    public void updateCategories(CategoryModel category) {
        model.addCategory(category);
        try {
            reader.saveFile(model.getCategories());
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        this.loadCategories();
    }
    
    // Edita una categoria
    public void saveChanges(CategoryModel category) {
        for (int i = 0; i < model.getCategories().size(); i++) {
            if (model.getCategories().get(i).getId() == category.getId()) {
                model.getCategories().set(i, category); // 🔥 reemplaza
                break;
            }
        }
        try {
            reader.saveFile(model.getCategories());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.loadCategories();
    }
    
}
