package com.uptc.camargo.siaucho.model;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * PreferencesModel
 *
 * Almacena temporalmente las preferencias seleccionadas por el usuario en la
 * ventana de configuración.
 *
 * Este model no modifica directamente la configuración global del sistema. 
 * Solo mantiene los cambios mientras el usuario decide si desea guardarlos o cancelarlos.
 */
public class PreferencesModel {

    // Nombre de la fuente seleccionada por el usuario
    private String selectedFontFamily;

    // Escala global seleccionada para la interfaz
    private float selectedScale;

    /**
     * Inicializa el model con la configuración actualmente aplicada en el sistema.
     */
    public PreferencesModel() {
        this.selectedFontFamily = ManagerFonts.getCurrentFont().getFamily();
        this.selectedScale = ManagerFonts.getScale();
    }

    /**
     * Retorna la fuente seleccionada.
     */
    public String getSelectedFontFamily() {
        return selectedFontFamily;
    }

    /**
     * Retorna la escala seleccionada.
     */
    public float getSelectedScale() {
        return selectedScale;
    }

    /**
     * Actualiza la fuente seleccionada.
     */
    public void setSelectedFontFamily(String selectedFontFamily) {
        this.selectedFontFamily = selectedFontFamily;
    }

    /**
     * Actualiza la escala seleccionada.
     */
    public void setSelectedScale(float selectedScale) {
        this.selectedScale = selectedScale;
    }
    
}