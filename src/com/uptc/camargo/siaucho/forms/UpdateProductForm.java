package com.uptc.camargo.siaucho.forms;

public class UpdateProductForm extends CreateProductForm {

	/**
	 * Crea un formulario para actualizar un producto existente.
	 *
	 * @param name              nombre del producto
	 * @param category          categoría seleccionada
	 * @param brand             marca del producto
	 * @param status            estado del producto
	 * @param purchasePriceText precio de compra
	 * @param salePriceText     precio de venta
	 * @param currentStockText  stock actual
	 * @param minimumStockText  stock mínimo
	 * @param description       descripción del producto
	 */
	public UpdateProductForm(String name, String category, String brand, String status, String purchasePriceText,
			String salePriceText, String currentStockText, String minimumStockText, String description) {
		super(name, category, brand, status, purchasePriceText, salePriceText, currentStockText, minimumStockText,
				description);
	}
	
	/**
	 * Valida la información ingresada para actualizar un producto.
	 *
	 * Reutiliza todas las reglas definidas en CreateProductForm.
	 *
	 * @return true si la información es válida.
	 */
	@Override
	public boolean validate() {
		return super.validate();
	}

}
