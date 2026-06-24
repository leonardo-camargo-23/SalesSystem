package com.uptc.camargo.siaucho.model;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.Scale;

/**
 * PreferencesModel
 *
 * Almacena temporalmente las preferencias seleccionadas por el usuario en la
 * ventana de configuración.
 *
 * Este model no modifica directamente la configuración global del sistema. Solo
 * mantiene los cambios mientras el usuario decide si desea guardarlos o
 * cancelarlos.
 */
public class PreferencesModel {

	// Fuente seleccionada por el usuario
	private String selectedFontFamily;

	// Escala seleccionada (ENUM, no float)
	private Scale selectedScale;

	/**
	 * Inicializa el modelo con la configuración actual del sistema.
	 */
	public PreferencesModel() {
		this.selectedFontFamily = ManagerFonts.getCurrentFont().getFamily();
		this.selectedScale = ManagerFonts.getCurrentScale();
	}

	// GETTERS //

	public String getSelectedFontFamily() {
		return selectedFontFamily;
	}

	public Scale getSelectedScale() {
		return selectedScale;
	}

	// SETTERS //

	public void setSelectedFontFamily(String selectedFontFamily) {
		this.selectedFontFamily = selectedFontFamily;
	}

	public void setSelectedScale(Scale selectedScale) {
		this.selectedScale = selectedScale;
	}

}