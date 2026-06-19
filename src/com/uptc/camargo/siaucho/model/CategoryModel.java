package com.uptc.camargo.siaucho.model;

import java.awt.Color;

public class CategoryModel {

    // Identificador único de la categoría.
    private int id;
    // Nombre de la categoría.
    private String name;
    // Descripción de la categoría.
    private String description;
    // Color asociado a la categoría para su representación visual.
    private Color color;
    // Estado actual de la categoría (por ejemplo: Activa o Inactiva).
    private String status;

    // Constructor vacío //
    public CategoryModel() {
    }

    // Constructor completo //
    public CategoryModel(int id, String name, String description, Color color, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.color = color;
        this.status = status;
    }

    // GETTERS Y SETTERS //

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    @Override
    public String toString() {
        return name;
    }
    
	/**
	 * indica si la categoría corresponde a la categoría general del sistema
	 *
	 * @return true si es la categoría general
	 */
	public boolean isGeneralCategory() {
		return id == 0;
	}

}
