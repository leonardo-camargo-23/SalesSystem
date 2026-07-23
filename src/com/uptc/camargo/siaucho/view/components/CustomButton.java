package com.uptc.camargo.siaucho.view.components;

import javax.swing.JButton;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

/**
 * Botón personalizado con colores, fuente y bordes predefinidos.
 */
public class CustomButton extends JButton {

	/**
	 * Crea un botón personalizado.
	 *
	 * @param text  Texto que se mostrará en el botón.
	 * @param size  Tamaño de la fuente.
	 * @param style Estilo de la fuente.
	 */
	public CustomButton(String text, int size, int style) {
		super(text);
		// Aplica la fuente personalizada
		this.setFont(ManagerFonts.build(style, size));
	}

}
