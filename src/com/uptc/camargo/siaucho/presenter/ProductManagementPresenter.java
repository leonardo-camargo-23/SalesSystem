package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.ProductXmlManager;
import com.uptc.camargo.siaucho.view.ProductManagementView;
import com.uptc.camargo.siaucho.view.ProductView;

public class ProductManagementPresenter {

    // modelo de gestión de productos
    private ProductManagementModel model;

    // vista principal de productos
    private ProductManagementView view;

    // manejador de archivo XML de productos
    private ProductXmlManager reader;

    // modelo de categorías (para relacionar productos con categorías)
    private CategoryManagementModel categoryModel;

    public ProductManagementPresenter() {

    }

    public ProductManagementPresenter(ProductManagementModel model, ProductManagementView view, CategoryManagementModel modelCategory) {
        this.model = model;
        this.view = view;
        this.reader = new ProductXmlManager();
        this.categoryModel = modelCategory;
    }

    /**
     * abre la ventana para agregar un nuevo producto
     */
    public void addProductView() {
        ProductModel model = new ProductModel();
        ProductView view = new ProductView(this);
        ProductPresenter presenter = new ProductPresenter(model, view);
        presenter.setPresenter(this);
        view.setPresenter(presenter);
        view.setProductCode(this.generateNextProductCode());
        view.setVisible(true);
    }

    /**
     * abre la ventana para editar un producto existente
     *
     * @param product producto que se va a editar
     */
    public void editProductView(ProductModel product) {
        ProductModel model = new ProductModel();
        ProductView view = new ProductView(product, this);
        ProductPresenter presenter = new ProductPresenter(model, view, product);
        presenter.setPresenter(this);
        view.setPresenter(presenter);
        view.setVisible(true);
    }

    /**
     * carga los productos desde el archivo XML y los muestra en la tabla
     */
    public void loadProducts() {
        try {
            model.setProducts(reader.readFile());
        } catch (Exception e) {
            e.printStackTrace();
        }
        view.loadTable(model.getProducts());
    }

    /**
     * abre la vista de edición de un producto según su código
     *
     * @param code código del producto
     */
    public void editProduct(int code) {
        this.editProductView(model.getProductByCode(code));
    }

    /**
     * obtiene un producto por su id/código
     *
     * @param id identificador del producto
     * @return producto encontrado o null si no existe
     */
    public ProductModel showProduct(int id) {
        return model.getProductByCode(id);
    }

    /**
     * busca productos por nombre según el texto ingresado en la vista
     */
    public void searchProduct() {
        String text = view.getSearchText();
        if (text.isEmpty()) {
            view.loadTable(model.getProducts());
            return;
        }
        ArrayList<ProductModel> result = new ArrayList<>();
        for (ProductModel product : model.getProducts()) {
            if (product.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(product);
            }
        }
        view.loadTable(result);
    }

    /**
     * agrega un nuevo producto al sistema y lo guarda en el XML
     *
     * @param product producto a agregar
     */
    public void updateProducts(ProductModel product) {
        model.addProduct(product);
        try {
            reader.saveFile(model.getProducts());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.loadProducts();
    }

    /**
     * guarda los cambios de un producto existente
     *
     * @param product producto con los datos actualizados
     */
    public void saveChanges(ProductModel product) {
        for (int i = 0; i < model.getProducts().size(); i++) {
            if (model.getProducts().get(i).getCode() == product.getCode()) {
                model.getProducts().set(i, product);
                break;
            }
        }
        try {
            reader.saveFile(model.getProducts());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.loadProducts();
    }

    /**
     * obtiene todas las categorías disponibles
     *
     * @return lista de categorías
     */
    public ArrayList<CategoryModel> getAllCategories() {
        return categoryModel.getCategories();
    }
    
    /**
     * obtiene las categorías activas
     *
     * @return lista de categorías
     */
    public ArrayList<CategoryModel> getActiveCategories() {
        return categoryModel.getActiveCategories();
    }

    /**
     * busca una categoría por su id
     *
     * @param categoryId id de la categoría
     * @return categoría encontrada o null si no existe
     */
    public CategoryModel getCategoryById(int categoryId) {
        for (CategoryModel category : getAllCategories()) {
            if (category.getId() == categoryId) {
                return category;
            }
        }
        return null;
    }

    /**
     * obtiene el nombre de una categoría por su id
     *
     * @param categoryId id de la categoría
     * @return nombre de la categoría o "Sin categoría" si no existe
     */
    public String getCategoryName(int categoryId) {
        for (CategoryModel category : this.getAllCategories()) {
            if (category.getId() == categoryId) {
                return category.getName();
            }
        }
        return "Sin categoría";
    }
    
    /**
     * obtiene el siguiente código disponible
     * para un nuevo producto
     *
     * @return siguiente código disponible
     */
	public int generateNextProductCode() {
		return model.generateNextCode();
	}

}
