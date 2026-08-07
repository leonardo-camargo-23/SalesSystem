package com.uptc.camargo.siaucho.view.theme;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;

/**
 * ManagerFonts
 *
 * Sistema central de tipografías de la aplicación.
 * Maneja múltiples fuentes y jerarquía visual consistente.
 */
public class ManagerFonts {

    // FONTS DEL SISTEMA //

    private static Font systemFont;     // fallback (por defecto)
    private static Font firaFont;       // Fira Regular
    private static Font rubik;          // Roboto Regular
    private static Font spaceMonoFont;  // SpaceMono Regular

    // Fuente activa actual
    
    private static Font currentFont;

    // ESCALA GLOBAL //
    
    private static Scale currentScale = Scale.NORMAL;
    
    public static final float SCALE_SMALL = 0.90f;
    public static final float SCALE_NORMAL = 1.00f;
    public static final float SCALE_LARGE = 1.10f;
    
    // ESCALA GLOBAL //
    
    private static float scale = SCALE_NORMAL;

    // JERARQUÍA DE TAMAÑOS //
    
    public static final int TITLE = 28;
    public static final int SUBTITLE_LARGE = 24;
    public static final int SUBTITLE = 20;
    public static final int BODY = 16;
    public static final int CAPTION_LARGE = 14;
    public static final int CAPTION = 13;

    /**
     * Carga todas las fuentes del sistema.
     * Debe ejecutarse al iniciar la app.
     */
	public static void loadFonts() {
		try {
			GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
			// SPACE MONO
			spaceMonoFont = loadFont("/fonts/SpaceMonoFont/SpaceMono-Regular.ttf", ge);
			// FIRA
			firaFont = loadFont("/fonts/FiraCodeFont/FiraCode-Regular.ttf", ge);
			// ROBOTO
			rubik = loadFont("/fonts/RubikFont/Rubik-Regular.ttf", ge);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// FUENTE POR DEFECTO DEL SISTEMA
		systemFont = new Font("Segoe UI", Font.PLAIN, 18);
		// FUENTE ACTIVA INICIAL
		currentFont = systemFont;
	}

	/**
	 * Método auxiliar para cargar y registrar fuentes.
	 */
	private static Font loadFont(String path, GraphicsEnvironment ge) {
		try (InputStream is = ManagerFonts.class.getResourceAsStream(path)) {
			if (is == null) {
				throw new RuntimeException("Fuente no encontrada: " + path);
			}
			Font font = Font.createFont(Font.TRUETYPE_FONT, is);
			ge.registerFont(font);
			return font;
		} catch (Exception e) {
			e.printStackTrace();
			return systemFont;
		}
	}

	// CONTROL DE FUENTE GLOBAL //

	public static void setCurrentFont(int option) {
		switch (option) {
		case 1:
			currentFont = firaFont;
			break;
		case 2:
			currentFont = rubik;
			break;
		case 3:
			currentFont = spaceMonoFont;
			break;
		default:
			currentFont = systemFont;
			break;
		}
	}
	
	public static float getScaleValue(Scale scale) {
		switch (scale) {
		case SMALL:
			return SCALE_SMALL;
		case NORMAL:
			return SCALE_NORMAL;
		case LARGE:
			return SCALE_LARGE;
		default:
			return SCALE_NORMAL;
		}
	}

	public static Font getCurrentFont() {
		return currentFont;
	}
	
	// ESCALA CON ENUM //
	
	public static void setScale(Scale s) {
		currentScale = s;
		switch (s) {
		case SMALL:
			scale = SCALE_SMALL;
			break;
		case NORMAL:
			scale = SCALE_NORMAL;
			break;
		case LARGE:
			scale = SCALE_LARGE;
			break;
		default:
			scale = SCALE_NORMAL;
			break;
		}
	}

	// ESCALA GLOBAL //

	public static float getScale() {
		return scale;
	}

	// CONSTRUCCIÓN DE FUENTES //

	public static Font build(int style, int baseSize) {
		int finalSize = Math.round(baseSize * scale);
		return currentFont.deriveFont(style, finalSize);
	}

	// RESET //

	public static void reset() {
		scale = SCALE_NORMAL;
		currentFont = firaFont != null ? firaFont : systemFont;
	}

	// GETTERS //
	
	public static Scale getCurrentScale() {
	    return currentScale;
	}

	public static Font getSystemFont() {
		return systemFont;
	}

	public static Font getFiraFont() {
		return firaFont;
	}

	public static Font getRubikFont() {
		return rubik;
	}

	public static Font getSpaceMonoFont() {
		return spaceMonoFont;
	}
	
}