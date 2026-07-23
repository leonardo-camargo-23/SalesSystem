package com.uptc.camargo.siaucho.view.components;

import javax.swing.JLabel;
import javax.swing.UIManager;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * CustomLabel
 *
 * Componente personalizado basado en JLabel que integra el sistema global de
 * tipografía de la aplicación (ManagerFonts).
 *
 * Características: 
 * - No usa tamaños manuales - Usa jerarquía de texto (TextType) 
 * - Respeta la fuente global activa 
 * - Respeta el sistema de escalado (scale)
 *
 * Esto permite mantener consistencia visual en toda la interfaz.
 */
public class CustomLabel extends JLabel {

	/**
	 * Constructor de etiqueta personalizada.
	 *
	 * @param text  Texto que se mostrará en la etiqueta
	 * @param type  Tipo de texto (TITLE, SUBTITLE, BODY, CAPTION)
	 * @param style Estilo de fuente (Font.PLAIN, Font.BOLD, Font.ITALIC)
	 */
	public CustomLabel(String text, int type, int style) {
		super(text);
		// Aplica fuente desde el sistema global de tipografía
		setFont(ManagerFonts.build(style, type));
	}

}
