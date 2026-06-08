package com.uptc.camargo.siaucho.presenter;

import java.awt.Font;

import com.uptc.camargo.siaucho.model.PreferencesModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.PreferencesReader;
import com.uptc.camargo.siaucho.view.PreferencesView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * PreferencesPresenter
 *
 * Actúa como intermediario entre: 
 * - PreferencesView (UI) 
 * - PreferencesModel (estado temporal)
 * - ManagerFonts (estado global del sistema)
 *
 * Se encarga de: 
 * - Procesar cambios de fuente 
 * - Procesar cambios de escala 
 * - Actualizar previews 
 * - Sincronizar UI con el model 
 * - Manejar reset de preferencias
 */
public class PreferencesPresenter {

    private PreferencesModel model;
    private PreferencesView view;
    private PreferencesReader preferencesReader;

    public PreferencesPresenter(PreferencesModel model, PreferencesView view) {
        this.model = model;
        this.view = view;
        preferencesReader = new PreferencesReader();
    }
    
    public void onFontChanged(String fontFamily) {
        // Guarda la fuente seleccionada en el modelo
        model.setSelectedFontFamily(fontFamily);
        // Genera una vista previa de la fuente con tamaño base (escala 1.0)
        // Esto permite ver solo el cambio de tipografía sin afectar el tamaño
        Font fontPreview = getPreviewFont(fontFamily, 1.0f);
        // Genera una vista previa combinando la nueva fuente con la escala actual
        // Esto permite ver cómo se verá el texto con el tamaño ya seleccionado
        Font sizePreview = getPreviewFont(fontFamily, model.getSelectedScale());

        // Actualiza la vista con ambas previsualizaciones
        view.updateFontPreview(fontPreview);
        view.updateSizePreview(sizePreview);
    }

    public void onFontSizeChanged(int value) {

        // Convierte el valor a un factor de escala
        // (10 = tamaño base, incrementos de 0.05 por unidad)
        float scale = 1.0f + (value - 10) * 0.05f;

        // Guarda la escala seleccionada en el modelo
        model.setSelectedScale(scale);

        // Genera la vista previa del tamaño usando la fuente actual
        Font sizePreview = getPreviewFont(model.getSelectedFontFamily(), scale);

        // Actualiza únicamente la vista previa del tamaño
        // La fuente no cambia aquí, solo el escalado
        view.updateSizePreview(sizePreview);
    }

    /**
     * Restaura las preferencias a los valores actuales del sistema (ManagerFonts).
     * Luego sincroniza la UI y actualiza previews.
     */
    public void onReset() {
        // Valores de fábrica
        ManagerFonts.reset();
        model.setSelectedFontFamily("Segoe UI Symbol");
        model.setSelectedScale(ManagerFonts.getScale());
        // Actualizar combos
        view.getFontComboBox().setSelectedItem("Segoe UI Symbol");
        view.getFontSizeComboBox().setSelectedItem(10);
        // Actualizar previews
        view.updateFontPreview(ManagerFonts.getCurrentFont());
        view.updateSizePreview(ManagerFonts.getCurrentFont());
    }
    
    private Font getPreviewFont(String fontFamily, float scale) {
        // Fuente base que se usará según la familia seleccionada
        Font baseFont;

        // Selecciona la fuente base dependiendo del nombre de la familia
        switch (fontFamily) {
        case "Segoe UI Symbol":
            baseFont = ManagerFonts.getUiFont();
            break;
        case "Symbola":
            baseFont = ManagerFonts.getSymbolaFont();
            break;
        case "Fira Code":
            baseFont = ManagerFonts.getFiraFont();
            break;
        default:
            // Fuente por defecto si no coincide ninguna opción
            baseFont = ManagerFonts.getUiFont();
        }
        // Genera la fuente final aplicando:
        // - estilo plano (PLAIN)
        // - tamaño base del sistema multiplicado por la escala seleccionada
        return baseFont.deriveFont(Font.PLAIN, ManagerFonts.BODY * scale);
    }

    /**
     * Aplica los cambios al sistema y los guarda en el archivo de preferencias.
     */
    public void onSave() {
        // Aplicar fuente global seleccionada
        switch (model.getSelectedFontFamily()) {
        case "Segoe UI Symbol":
            ManagerFonts.setCurrentFont(1);
            break;
        case "Symbola":
            ManagerFonts.setCurrentFont(2);
            break;
        case "Fira Code":
            ManagerFonts.setCurrentFont(3);
            break;
        default:
            ManagerFonts.setCurrentFont(1);
            break;
        }
        // Aplicar escala global
        ManagerFonts.setScale(model.getSelectedScale());
        // Guardar preferencias
        preferencesReader.save(model.getSelectedFontFamily(), model.getSelectedScale());
        // Mensaje de confirmación
        view.showMessage("Preferencias guardadas correctamente");
        // Cerrar ventana
        view.dispose();
    }

}
