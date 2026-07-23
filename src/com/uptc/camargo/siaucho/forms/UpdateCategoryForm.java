package com.uptc.camargo.siaucho.forms;

import java.awt.Color;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class UpdateCategoryForm implements BaseFormInterface {

	// Datos recibidos
	private String idText;
	private String name;
	private String description;
	private Color color;
	private String status;

	// Datos procesados
	private int id;

	// Validación
	private ArrayList<String> errors;
	private boolean valid;

	public UpdateCategoryForm(String idText, String name, String description, Color color, String status) {

		this.idText = cleanId(idText);
		this.name = cleanName(name);
		this.description = cleanDescription(description);
		this.color = color;
		this.status = cleanStatus(status);

		this.errors = new ArrayList<>();
		this.valid = true;
	}

	/**
	 * Valida los datos del formulario.
	 */
	@Override
	public boolean validate() {

		errors.clear();
		valid = true;

		// ----- ID -----

		if (idText.isBlank()) {
			errors.add("No se encontró el identificador de la categoría.");
			valid = false;
		} else {
			try {
				id = Integer.parseInt(idText);
				if (id <= 0) {
					errors.add("El identificador no es válido.");
					valid = false;
				}
			} catch (NumberFormatException e) {
				errors.add("El identificador no es válido.");
				valid = false;
			}
		}

		// ----- Nombre -----

		if (name.isBlank()) {
			errors.add("El nombre es obligatorio.");
			valid = false;
		}

		// ----- Estado -----

		if (status.isBlank()) {
			errors.add("El estado es obligatorio.");
			valid = false;
		}

		return valid;
	}

	// -------- MÉTODOS DE LIMPIEZA -------- //

	private String cleanId(String text) {
		return text == null ? "" : text.trim();
	}

	private String cleanName(String text) {
		return text == null ? "" : text.trim();
	}

	private String cleanDescription(String text) {
		return text == null ? "" : text.trim();
	}

	private String cleanStatus(String text) {
		return text == null ? "" : text.trim();
	}

	// -------- GETTERS -------- //

	public int getId() {
		return id;
	}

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
		return errors;
	}

}