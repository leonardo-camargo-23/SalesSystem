package com.uptc.camargo.siaucho.forms;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class CreateCategoryForm implements BaseFormInterface {

	// Datos del formulario //
	private String name;
	private String description;
	private Color color;
	private String status;

	// VALIDACIÓN //
	private ArrayList<String> errors;
	private boolean valid;

	public CreateCategoryForm(String name, String description, Color color, String status) {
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

	private String cleanName(String name) {
		return name == null ? "" : name.trim();
	}

	private String cleanDescription(String description) {
		return description == null ? "" : description.trim();
	}

	private String cleanStatus(String status) {
		return status == null ? "" : status.trim();
	}

	// ---------- GETTERS ---------- //

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public Color getColor() {
		return color;
	}

	public String getStatus() {
		return status;
	}

	@Override
	public ArrayList<String> getErrors() {
		return this.errors;
	}

}
