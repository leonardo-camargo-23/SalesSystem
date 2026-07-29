package com.uptc.camargo.siaucho.presenter;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.forms.CreateProductForm;
import com.uptc.camargo.siaucho.forms.UpdateProductForm;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.ImageUtils;
import com.uptc.camargo.siaucho.view.ProductView;

/**
 * Presenter encargado de la lógica de creación y edición de productos. Actúa
 * como intermediario entre la vista (ProductView) y el modelo (ProductModel).
 */
public class ProductPresenter {

    private ProductModel model;
    private ProductView view;
    private ProductManagementPresenter presenter;
    private boolean editMode;
    
	/**
	 * Construye el presenter encargado de la creación o edición de productos.
	 *
	 * @param model    modelo del producto.
	 * @param view     vista asociada al formulario del producto.
	 * @param editMode indica si el formulario se encuentra en modo edición.
	 */
	public ProductPresenter(ProductModel model, ProductView view, boolean editMode) {
		this.model = model;
		this.view = view;
		this.editMode = editMode;
		// Cuando se crea un producto nuevo se establece la fecha actual
		// como fecha de ingreso.
		if (!editMode) {
			view.setEntryDate(LocalDate.now().toString());
		}
	}

	/**
	 * Maneja el evento de agregar un nuevo producto.
	 *
	 * @param name              nombre del producto
	 * @param category          categoría seleccionada
	 * @param brand             marca del producto
	 * @param status            estado del producto
	 * @param purchasePriceText precio de compra
	 * @param salePriceText     precio de venta
	 * @param currentStockText  stock actual
	 * @param minimumStockText  stock mínimo
	 * @param entryDateText     fecha de entrada (no utilizada)
	 * @param image             imagen seleccionada
	 * @param description       descripción del producto
	 */
	public void onClickAddProduct(String name, String category, String brand, String status, String purchasePriceText,
			String salePriceText, String currentStockText, String minimumStockText, String entryDateText, File image,
			String description) {
		CreateProductForm form = new CreateProductForm(name, category, brand, status, purchasePriceText, salePriceText,
				currentStockText, minimumStockText, description);
		if (form.validate()) {
			try {
				model.setName(form.getName());
				model.setCategory(form.getCategoryId());
				model.setBrand(form.getBrand());
				model.setStatus(form.getStatus());
				model.setPurchasePrice(form.getPurchasePrice());
				model.setSalePrice(form.getSalePrice());
				model.setCurrentStock(form.getCurrentStock());
				model.setMinimumStock(form.getMinimumStock());
				model.setEntryDate(LocalDate.now());
				model.setImagePath(resolveImagePath(image, null));
				model.setDetailedDescription(form.getDescription());

				presenter.addProduct(model);

				view.showMessage("Producto agregado correctamente");
				view.dispose();
			} catch (Exception e) {
				e.printStackTrace();
				view.showMessage("Error al guardar el producto");
			}
		} else {
			showErrors(form);
		}
	}

	/**
	 * Maneja el evento de edición de un producto existente.
	 *
	 * @param name              nombre del producto
	 * @param category          categoría seleccionada
	 * @param brand             marca del producto
	 * @param status            estado del producto
	 * @param purchasePriceText precio de compra
	 * @param salePriceText     precio de venta
	 * @param currentStockText  stock actual
	 * @param minimumStockText  stock mínimo
	 * @param entryDateText     fecha de creación
	 * @param image             nueva imagen (puede ser null)
	 * @param description       descripción del producto
	 */
	public void onClickEditProduct(String name, String category, String brand, String status, String purchasePriceText,
			String salePriceText, String currentStockText, String minimumStockText, String entryDateText, File image,
			String description) {
		UpdateProductForm form = new UpdateProductForm(name, category, brand, status, purchasePriceText, salePriceText,
				currentStockText, minimumStockText, description);
		if (form.validate()) {
			try {
				model.setName(form.getName());
				model.setCategory(form.getCategoryId());
				model.setBrand(form.getBrand());
				model.setStatus(form.getStatus());
				model.setPurchasePrice(form.getPurchasePrice());
				model.setSalePrice(form.getSalePrice());
				model.setCurrentStock(form.getCurrentStock());
				model.setMinimumStock(form.getMinimumStock());
				model.setEntryDate(LocalDate.parse(entryDateText));
				model.setImagePath(resolveImagePath(image, model.getImagePath()));
				model.setDetailedDescription(form.getDescription());

				presenter.saveChanges(model);

				view.showMessage("Producto editado correctamente");
				view.dispose();

			} catch (Exception e) {
				e.printStackTrace();
				view.showMessage("Error al editar el producto");
			}
		} else {
			showErrors(form);
		}
	}

	/**
	 * Muestra los errores de validación del formulario en la vista.
	 *
	 * @param form formulario con los errores detectados
	 */
	private void showErrors(CreateProductForm form) {
		ArrayList<String> errors = form.getErrors();
		String message = "Correcciones necesarias:";
		for (String error : errors) {
			message += "\n" + error;
		}
		view.showMessage(message);
	}

	/**
	 * Resuelve la ruta de la imagen: - Si el usuario seleccionó una nueva imagen,
	 * la copia al sistema. - Si no, mantiene la imagen anterior.
	 *
	 * @param imageFile archivo nuevo seleccionado
	 * @param oldPath   ruta anterior de la imagen
	 * @return ruta final de la imagen
	 */
	private String resolveImagePath(File imageFile, String oldPath) {
		if (imageFile == null)
			return oldPath;
		return ImageUtils.copyImageToApp(imageFile);
	}

	/**
	 * Indica si el presenter está en modo edición.
	 *
	 * @return true si está editando, false si está creando
	 */
	public boolean isEditMode() {
		return editMode;
	}

	/**
	 * Cambia el modo del presenter.
	 *
	 * @param editMode true para edición, false para creación
	 */
	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}

	/**
	 * Inyecta el presenter de gestión de productos.
	 *
	 * @param presenter controlador principal de productos
	 */
	public void setPresenter(ProductManagementPresenter presenter) {
		this.presenter = presenter;
	}
    
}