package com.uptc.camargo.siaucho.forms;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class ProductForm implements BaseFormInterface {

    // Datos(texto UI) //

    private String codeText;
    private String name;
    private String category;
    private String brand;
    private String status;
    private String purchasePriceText;
    private String salePriceText;
    private String currentStockText;
    private String minimumStockText;
    private String description;

    // DATOS PROCESADOS //

    private int code;
    private int categoryId;
    private double purchasePrice;
    private double salePrice;
    private int currentStock;
    private int minimumStock;

    // VALIDACIÓN //

    private boolean valid;
    private ArrayList<String> errors;

    public ProductForm(String codeText, String name, String category, String brand, String status,
            String purchasePriceText, String salePriceText, String currentStockText, String minimumStockText,
            String description) {
        this.codeText = clean(codeText);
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
        errors.clear();
        valid = true;

        // CODE (OBLIGATORIO NUMÉRICO) //
        if (codeText.isBlank()) {
            addError("El código es obligatorio");
        } else {
            try {
                code = Integer.parseInt(codeText);
                if (code <= 0)
                    addError("El código debe ser mayor a 0");
            } catch (Exception e) {
                addError("El código debe ser numérico");
            }
        }

        // NAME (OBLIGATORIO) //
        if (name.isBlank())
            addError("El nombre es obligatorio");

        // CATEGORY ID //
        if (category.isBlank()) {
            addError("La categoría es obligatoria");
        } else {
            try {
                categoryId = Integer.parseInt(category);
                if (categoryId <= 0) {
                    addError("La categoría debe ser válida");
                }
            } catch (NumberFormatException e) {
                addError("La categoría debe ser numérica");
            }
        }

        // SALE PRICE (OBLIGATORIO NUMÉRICO) //
        if (salePriceText.isBlank()) {
            addError("El precio de venta es obligatorio");
        } else {
            try {
                salePrice = Double.parseDouble(salePriceText);
                if (salePrice < 0)
                    addError("El precio de venta no puede ser negativo");
            } catch (Exception e) {
                addError("El precio de venta debe ser numérico");
            }
        }

        // PURCHASE PRICE (OPCIONAL NUMÉRICO) //
        if (!purchasePriceText.isBlank()) {
            try {
                purchasePrice = Double.parseDouble(purchasePriceText);
                if (purchasePrice < 0)
                    addError("El precio de compra no puede ser negativo");
            } catch (Exception e) {
                addError("El precio de compra debe ser numérico");
            }
        }

        // CURRENT STOCK (OBLIGATORIO NUMÉRICO) //
        if (currentStockText.isBlank()) {
            addError("El stock actual es obligatorio");
        } else {
            try {
                currentStock = Integer.parseInt(currentStockText);
                if (currentStock < 0)
                    addError("El stock no puede ser negativo");
            } catch (Exception e) {
                addError("El stock actual debe ser numérico");
            }
        }

        // MINIMUM STOCK (OPCIONAL PERO NUMÉRICO) //
        if (!minimumStockText.isBlank()) {
            try {
                minimumStock = Integer.parseInt(minimumStockText);
                if (minimumStock < 0)
                    addError("El stock mínimo no puede ser negativo");
            } catch (Exception e) {
                addError("El stock mínimo debe ser numérico");
            }
        }

        // STATUS (OPCIONAL CON DEFAULT) //
        if (status.isBlank()) {
            status = "Activo";
        }
        return valid;
    }

    /**
     * agrega un mensaje de error a la lista de errores del formulario
     * y marca el estado como inválido
     *
     * @param msg mensaje de error que se va a registrar
     */
    private void addError(String msg) {
        errors.add(msg);
        valid = false;
    }

    /**
     * limpia un texto eliminando espacios innecesarios
     * si el valor es null, devuelve una cadena vacía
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