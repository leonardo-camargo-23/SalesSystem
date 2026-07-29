package com.uptc.camargo.siaucho.presenter;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.dao.ProductDAO;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.view.ProductManagementView;
import com.uptc.camargo.siaucho.view.ProductView;

public class ProductManagementPresenter {

    // modelo de gestión de productos
    private ProductManagementModel model;

    // vista principal de productos
    private ProductManagementView view;

    // acceso a la base de datos de productos
    private ProductDAO productDAO;

    // modelo de categorías (para relacionar productos con categorías)
    private CategoryManagementModel categoryModel;

    public ProductManagementPresenter() {

    }

    public ProductManagementPresenter(ProductManagementModel model, ProductManagementView view, CategoryManagementModel modelCategory) {
        this.model = model;
        this.view = view;
        this.categoryModel = modelCategory;
        this.productDAO = new ProductDAO();
    }

    /**
     * abre la ventana para agregar un nuevo producto
     */
    public void addProductView() {
        ProductModel model = new ProductModel();
        ProductView view = new ProductView(null,this);
        ProductPresenter presenter = new ProductPresenter(model, view, false);
        presenter.setPresenter(this);
        view.setPresenter(presenter);
        view.setVisible(true);
    }

    /**
     * abre la ventana para editar un producto existente
     *
     * @param product producto que se va a editar
     */
    public void editProductView(ProductModel product) {
        ProductView view = new ProductView(product, this);
        ProductPresenter presenter = new ProductPresenter(product, view, true);
        presenter.setPresenter(this);
        view.setPresenter(presenter);
        view.setVisible(true);
    }

	/**
	 * Carga todos los productos almacenados en la base de datos.
	 *
	 * Recupera la lista de productos mediante el ProductDAO, actualiza el modelo en
	 * memoria y posteriormente muestra la información en la tabla principal de la
	 * vista.
	 */
	public void loadProducts() {
		// Intenta recuperar todos los productos almacenados
		// en la base de datos.
		try {
			// Actualiza la lista de productos del modelo.
			model.setProducts(productDAO.findAll());
			// Muestra los productos en la tabla de la vista.
			view.loadTable(model.getProducts());
		} catch (Exception exception) {
			// Muestra el error en consola para facilitar el diagnóstico.
			exception.printStackTrace();
		}
	}
	
	/**
	 * Registra un nuevo producto en la base de datos.
	 *
	 * Inserta el producto utilizando el ProductDAO. Una vez finalizada la
	 * operación, recarga la lista de productos para mantener sincronizados el
	 * modelo y la tabla de la vista.
	 *
	 * @param product producto que será registrado.
	 */
	public void addProduct(ProductModel product) {
		// Intenta almacenar el producto en la base de datos.
		try {
			// Inserta el producto.
			productDAO.insert(product);
			// Recarga la información mostrada en la vista.
			loadProducts();
		} catch (Exception exception) {
			// Muestra el error en consola para facilitar el diagnóstico.
			exception.printStackTrace();
		}
	}
	
	/**
	 * Guarda los cambios realizados sobre un producto.
	 *
	 * Actualiza la información del producto en la base de datos mediante el
	 * ProductDAO. Una vez finalizada la operación, recarga la lista de productos
	 * para mantener sincronizados el modelo y la tabla de la vista.
	 *
	 * @param product producto con la información actualizada.
	 */
	public void saveChanges(ProductModel product) {
		// Intenta actualizar el producto en la base de datos.
		try {
			// Actualiza la información del producto.
			productDAO.update(product);
			// Recarga la información mostrada en la vista.
			loadProducts();
		} catch (Exception exception) {
			// Muestra el error en consola para facilitar el diagnóstico.
			exception.printStackTrace();
		}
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

}
