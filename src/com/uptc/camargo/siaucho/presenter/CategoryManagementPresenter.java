package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.CategoryXmlManager;
import com.uptc.camargo.siaucho.view.CategoryManagementView;
import com.uptc.camargo.siaucho.view.CategoryView;

public class CategoryManagementPresenter {

    // modelo que maneja las categorías
    private CategoryManagementModel model;

    // vista principal de gestión de categorías
    private CategoryManagementView view;

    // manejador de lectura y escritura XML
    private CategoryXmlManager reader;

    public CategoryManagementPresenter() {

    }

    public CategoryManagementPresenter(CategoryManagementModel model, CategoryManagementView view) {
        this.model = model;
        this.view = view;
        reader = new CategoryXmlManager();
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
        view.setCategoryId(this.generateNextCategoryId());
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
     * carga las categorías desde el archivo XML y las muestra en la tabla
     */
    public void loadCategories() {
        try {
            model.setCategories(reader.readFile());
        } catch (Exception e) {
            e.printStackTrace();
        }
        view.loadTable(model.getCategories());
    }

    /**
     * abre la vista de edición según el id de la categoría
     *
     * @param id identificador de la categoría
     */
    public void editCategory(int id) {
        this.editCategoryView(model.getCategoryById(id));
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
     * agrega una nueva categoría al modelo y la guarda en el XML
     *
     * @param category categoría a agregar
     */
    public void updateCategories(CategoryModel category) {
        model.addCategory(category);
        try {
            reader.saveFile(model.getCategories());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.loadCategories();
    }

    /**
     * guarda los cambios realizados a una categoría existente
     *
     * @param category categoría con los datos actualizados
     */
    public void saveChanges(CategoryModel category) {
        for (int i = 0; i < model.getCategories().size(); i++) {
            if (model.getCategories().get(i).getId() == category.getId()) {
                model.getCategories().set(i, category); // reemplaza la categoría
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
    
    /**
     * verifica si ya existe una categoría con el nombre indicado
     *
     * @param name nombre de la categoría a buscar
     * @return true si existe una categoría con ese nombre,
     *         false en caso contrario
     */
    public boolean existsCategoryByName(String name) {
        return model.existsByName(name);
    }

    /**
     * obtiene el siguiente identificador disponible
     * para una nueva categoría
     *
     * @return siguiente id disponible
     */
    public int generateNextCategoryId() {
        return model.generateNextId();
    }
    
    /**
     * verifica si la categoría indicada corresponde
     * a la categoría general del sistema
     *
     * @param id identificador de la categoría
     * @return true si es la categoría general,
     *         false en caso contrario
     */
	public boolean isGeneralCategory(int id) {
		CategoryModel category = model.getCategoryById(id);
		if (category == null) {
			return false;
		}
		return model.isGeneralCategory(category);
	}

}
