package com.uptc.camargo.siaucho.model;

import java.awt.Color;

public class CategoryModel {

    private int id;
    private String name;
    private String description;
    private Color color;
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

}
