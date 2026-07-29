package com.uptc.camargo.siaucho.forms;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.enums.ProductStatus;
import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class CreateProductForm implements BaseFormInterface {

	// ===================== DATOS RECIBIDOS DESDE LA VISTA ===================== //

	private String name;
	private String category;
	private String brand;
	private String status;
	private String purchasePriceText;
	private String salePriceText;
	private String currentStockText;
	private String minimumStockText;
	private String description;

	// ===================== DATOS PROCESADOS ===================== //

	private int code;
	private int categoryId;
	private double purchasePrice;
	private double salePrice;
	private int currentStock;
	private int minimumStock;

	// ===================== VALIDACIÓN ===================== //

	private boolean valid;
	private ArrayList<String> errors;

	/**
	 * Crea un formulario para validar la creación de un producto.
	 *
	 * Todos los valores recibidos corresponden a los textos ingresados por el
	 * usuario desde la interfaz gráfica.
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
	public CreateProductForm(String name, String category, String brand, String status, String purchasePriceText,
			String salePriceText, String currentStockText, String minimumStockText, String description) {

		this.name = clean(name);
		this.category = clean(category);
		this.brand = clean(brand);
		this.status = clean(status);
		this.purchasePriceText = clean(purchasePriceText);
		this.salePriceText = clean(salePriceText);
		this.currentStockText = clean(currentStockText);
		this.minimumStockText = clean(minimumStockText);
		this.description = clean(description);

		this.valid = true;
		this.errors = new ArrayList<>();
	}

	// VALIDACIÓN PRINCIPAL //

	@Override
	public boolean validate() {

		// Limpia los errores de una validación anterior.
		errors.clear();

		// Se asume que el formulario es válido hasta encontrar
		// la primera inconsistencia.
		valid = true;

		// ===================== NOMBRE ===================== //

		// Todo producto debe tener un nombre para poder ser
		// identificado dentro del sistema.
		if (name.isBlank()) {
			addError("El nombre es obligatorio");
		}
		
		if (name.length() < 3) {
		    addError("El nombre debe tener al menos 3 caracteres");
		}

		// Evita nombres excesivamente largos que puedan afectar
		// la visualización o el almacenamiento.
		else if (name.length() > 100) {
			addError("El nombre no puede superar los 100 caracteres");
		}

		// ===================== CATEGORÍA ===================== //

		// Todo producto debe pertenecer a una categoría válida.
		if (category.isBlank()) {
			addError("La categoría es obligatoria");
		} else {
			try {
				categoryId = Integer.parseInt(category);
				// Los identificadores de las categorías comienzan en 1.
				if (categoryId <= 0) {
					addError("La categoría seleccionada no es válida");
				}
			} catch (NumberFormatException e) {
				addError("La categoría seleccionada no es válida");
			}
		}

		// ===================== MARCA ===================== //

		// La marca es un dato opcional. Sin embargo, si el usuario la
		// proporciona, no debe superar la longitud máxima permitida.
		if (!brand.isBlank() && brand.length() > 50) {
			addError("La marca no puede superar los 50 caracteres");
		}
		
		if (!brand.isBlank() && brand.length() < 2) {
		    addError("La marca debe tener al menos 2 caracteres");
		}

		// ===================== ESTADO ===================== //

		// Si el usuario no selecciona un estado, el producto se registra
		// automáticamente como activo.
		if (status.isBlank()) {
			status = ProductStatus.ACTIVE.getValue();
		}

		// ===================== PRECIO DE COMPRA ===================== //

		// El precio de compra es opcional. Sin embargo, si el usuario lo
		// proporciona, debe ser un valor numérico mayor o igual a cero.
		if (!purchasePriceText.isBlank()) {
			try {
				purchasePrice = Double.parseDouble(purchasePriceText);
				if (purchasePrice < 0) {
					addError("El precio de compra no puede ser negativo");
				}
			} catch (NumberFormatException e) {
				addError("El precio de compra debe ser un valor numérico");
			}
		}

		// ===================== PRECIO DE VENTA ===================== //

		// Todo producto debe tener un precio de venta válido.
		if (salePriceText.isBlank()) {
			addError("El precio de venta es obligatorio");
		} else {
			try {
				salePrice = Double.parseDouble(salePriceText);
				if (salePrice < 0) {
					addError("El precio de venta no puede ser negativo");
				}
			} catch (NumberFormatException e) {
				addError("El precio de venta debe ser un valor numérico");
			}
		}

		// ===================== RELACIÓN ENTRE PRECIOS ===================== //

		// Cuando ambos precios fueron ingresados correctamente,
		// el precio de venta no debe ser inferior al precio de compra.
		if (!purchasePriceText.isBlank() && !salePriceText.isBlank()) {
			if (salePrice < purchasePrice) {
				addError("El precio de venta no puede ser menor al precio de compra");
			}
		}

		// ===================== STOCK ACTUAL ===================== //

		// Todo producto debe indicar la cantidad disponible actualmente
		// en el inventario.
		if (currentStockText.isBlank()) {
			addError("El stock actual es obligatorio");
		} else {
			try {
				currentStock = Integer.parseInt(currentStockText);
				if (currentStock < 0) {
					addError("El stock actual no puede ser negativo");
				}
			} catch (NumberFormatException e) {
				addError("El stock actual debe ser un valor numérico");
			}
		}

		// ===================== STOCK MÍNIMO ===================== //

		// El stock mínimo es opcional. Si el usuario lo proporciona,
		// debe ser un número entero mayor o igual a cero.
		if (!minimumStockText.isBlank()) {
			try {
				minimumStock = Integer.parseInt(minimumStockText);
				if (minimumStock < 0) {
					addError("El stock mínimo no puede ser negativo");
				}
			} catch (NumberFormatException e) {
				addError("El stock mínimo debe ser un valor numérico");
			}
		}

		// ===================== RELACIÓN ENTRE STOCKS ===================== //

		// Cuando ambos valores fueron ingresados correctamente,
		// el stock mínimo no puede ser mayor que el stock actual.
		if (!currentStockText.isBlank() && !minimumStockText.isBlank()) {
			if (minimumStock > currentStock) {
				addError("El stock mínimo no puede ser mayor que el stock actual");
			}
		}

		// ===================== DESCRIPCIÓN ===================== //

		// La descripción es un dato opcional. Si el usuario la proporciona,
		// no debe superar la longitud máxima permitida.
		if (!description.isBlank() && description.length() > 500) {
			addError("La descripción no puede superar los 500 caracteres");
		}

		// Retorna el resultado de la validación.
		return valid;
	}

	/**
	 * agrega un mensaje de error a la lista de errores del formulario y marca el
	 * estado como inválido
	 *
	 * @param msg mensaje de error que se va a registrar
	 */
	private void addError(String msg) {
		errors.add(msg);
		valid = false;
	}

	/**
	 * limpia un texto eliminando espacios innecesarios si el valor es null,
	 * devuelve una cadena vacía
	 *
	 * @param value texto a limpiar
	 * @return texto sin espacios o cadena vacía si es null
	 */
	private String clean(String value) {
		return value == null ? "" : value.trim();
	}

    // GETTERS //

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public String getBrand() {
        return brand;
    }

    public String getStatus() {
        return status;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public ArrayList<String> getErrors() {
        return errors;
    }
    
}