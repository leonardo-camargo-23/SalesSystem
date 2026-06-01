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

    /**
     * Se ejecuta cuando el usuario cambia la fuente en el comboBox. 
     * Actualiza el model y refresca los previews.
     */
    public void onFontChanged(String fontFamily) {
        // Guardar fuente seleccionada en el model (estado temporal)
        model.setSelectedFontFamily(fontFamily);
        // Construir fuente para preview usando escala actual del sistema
        Font font = new Font(model.getSelectedFontFamily(), Font.PLAIN,
                Math.round(ManagerFonts.BODY * ManagerFonts.getScale()));
        // La fuente afecta ambos previews (consistencia visual)
        view.updateFontPreview(font);
        view.updateSizePreview(font);
    }

    /**
     * Se ejecuta cuando el usuario cambia el tamaño (escala). 
     * Convierte el valor del combo en escala y actualiza solo el preview de tamaño.
     */
    public void onFontSizeChanged(int value) {
        // Convertir valor 10–15 en escala (1.0 – 1.25 aprox)
        float scale = 1.0f + (value - 10) * 0.05f;
        // Guardar escala en el model
        model.setSelectedScale(scale);
        // Construir fuente con nueva escala
        Font sizeFont = new Font(model.getSelectedFontFamily(), Font.PLAIN, Math.round(ManagerFonts.BODY * scale));
        // Solo afecta el preview de tamaño
        view.updateSizePreview(sizeFont);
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

    /**
     * Aplica los cambios al sistema y los guarda en el archivo de preferencias.
     */
    public void onSave() {
        // Aplicar fuente global
        if (model.getSelectedFontFamily().equals("Segoe UI Symbol")) {
            ManagerFonts.setCurrentFont(1);
        } else {
            ManagerFonts.setCurrentFont(2);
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
