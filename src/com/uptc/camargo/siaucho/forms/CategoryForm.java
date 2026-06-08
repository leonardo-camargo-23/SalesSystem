package com.uptc.camargo.siaucho.forms;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class CategoryForm implements BaseFormInterface {

    // Datos Recibidos //
    private String idText;
    private String name;
    private String description;
    private Color color;
    private String status;

    // Datos Procesados //
    private int id;

    // VALIDACIÓN //
    private ArrayList<String> errors;
    private boolean valid;

    public CategoryForm(String idText, String name, String description, Color color, String status) {
        this.idText = cleanId(idText);
        this.name = cleanName(name);
        this.description = cleanDescription(description);
        this.color = color;
        this.status = cleanStatus(status);
        this.valid = true;
        this.errors = new ArrayList<>();
    }

    /**
     * Valida los campos del formulario
     */
    @Override
    public boolean validate() {
        // Limpiar errores anteriores
        this.errors.clear();
        // Reiniciar estado
        this.valid = true;

        // ---- ID ---- //
        if (this.idText.isBlank()) {
            this.errors.add("El ID es obligatorio");
            this.valid = false;
        } else {
            // Validar longitud
            if (this.idText.length() > 3) {
                this.errors.add("El ID debe tener máximo 3 dígitos");
                this.valid = false;
            }
            // Validacion numérica
            try {
                this.id = Integer.parseInt(this.idText);
                if (this.id < 0) {
                    this.errors.add("El ID no puede ser negativo");
                    this.valid = false;
                }
            } catch (NumberFormatException e) {
                this.errors.add("El ID debe contener solo números");
                this.valid = false;
            }
        }

        // ---- NAME ---- //
        if (this.name.isBlank()) {
            this.errors.add("El nombre es obligatorio");
            this.valid = false;
        }

        // ---- STATUS ---- //
        if (this.status.isBlank()) {
            this.errors.add("El estado es obligatorio");
            this.valid = false;
        }
        // Description y color pueden ir vacíos
        return this.valid;
    }

    // ---------- CLEAN METHODS ---------- //

    public String cleanId(String idText) {
        return idText == null ? "" : idText.trim();
    }

    public String cleanName(String name) {
        return name == null ? "" : name.trim();
    }

    public String cleanDescription(String description) {
        return description == null ? "" : description.trim();
    }

    public String cleanStatus(String status) {
        return status == null ? "" : status.trim();
    }

    // ---------- GETTERS & SETTERS ---------- //

    public int getId() {
        return id;
    }

    public String getIdText() {
        return idText;
    }

    public void setIdText(String idText) {
        this.idText = idText;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public void setErrors(ArrayList<String> errors) {
        this.errors = errors;
    }

    @Override
    public ArrayList<String> getErrors() {
        return this.errors;
    }
    
}
