package com.uptc.camargo.siaucho.presenter;

import java.awt.Font;

import com.uptc.camargo.siaucho.model.PreferencesModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.PreferencesReader;
import com.uptc.camargo.siaucho.view.PreferencesView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.Scale;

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
        Font fontPreview = getPreviewFont(fontFamily, ManagerFonts.getCurrentScale());
        // Genera una vista previa combinando la nueva fuente con la escala actual
        // Esto permite ver cómo se verá el texto con el tamaño ya seleccionado
        Font sizePreview = getPreviewFont(fontFamily, model.getSelectedScale());

        // Actualiza la vista con ambas previsualizaciones
        view.updateFontPreview(fontPreview);
        view.updateSizePreview(sizePreview);
    }

	public void onFontSizeChanged(String fontFamily, int index) {
		Scale selectedScale;
		switch (index) {
		case 0:
			selectedScale = Scale.SMALL;
			break;
		case 1:
			selectedScale = Scale.NORMAL;
			break;
		case 2:
			selectedScale = Scale.LARGE;
			break;
		default:
			selectedScale = Scale.NORMAL;
			break;
		}
		// Solo guardar en modelo (preview state)
		model.setSelectedScale(selectedScale);
        // Esto permite ver cómo se verá el texto con el tamaño ya seleccionado
        Font sizePreview = getPreviewFont(fontFamily, model.getSelectedScale());
		view.updateSizePreview(sizePreview);
	}

    /**
     * Restaura las preferencias a los valores actuales del sistema (ManagerFonts).
     * Luego sincroniza la UI y actualiza previews.
     */
    public void onReset() {
        // Reset del sistema
        ManagerFonts.reset();

        // Modelo
        model.setSelectedFontFamily("Fira Code");
        model.setSelectedScale(Scale.NORMAL);

        // UI combos 
        view.getFontComboBox().setSelectedItem("Fira Code");
        view.getFontSizeComboBox().setSelectedItem("Normal"); // o tu BODY base
        
        Font previewFont = ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY);

        // Previews
        view.updateFontPreview(previewFont);
        view.updateSizePreview(previewFont);
    }
    
	private Font getPreviewFont(String fontFamily, Scale scale) {
		// Fuente base que se usará según la familia seleccionada
		Font baseFont;

		// Selecciona la fuente base dependiendo del nombre de la familia
		switch (fontFamily) {
		case "Rubik":
			baseFont = ManagerFonts.getRubikFont();
			break;
		case "Space Mono":
			baseFont = ManagerFonts.getSpaceMonoFont();
			break;
		case "Fira Code":
			baseFont = ManagerFonts.getFiraFont();
			break;
		default:
			// Fuente por defecto si no coincide ninguna opción
			baseFont = ManagerFonts.getSystemFont();
		}
		return baseFont.deriveFont(Font.PLAIN, ManagerFonts.BODY * ManagerFonts.getScaleValue(scale));
	}

    /**
     * Aplica los cambios al sistema y los guarda en el archivo de preferencias.
     */
    public void onSave() {
        // Aplicar fuente global seleccionada
        switch (model.getSelectedFontFamily()) {
        case "Fira Code":
            ManagerFonts.setCurrentFont(1);
            break;
        case "Rubik":
            ManagerFonts.setCurrentFont(2);
            break;
        case "Space Mono":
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
