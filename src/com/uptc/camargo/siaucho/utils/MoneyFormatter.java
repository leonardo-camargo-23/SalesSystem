package com.uptc.camargo.siaucho.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class MoneyFormatter {

	// Formato colombiano: 70.000 / 1.500.000
	private static final NumberFormat FORMATTER = NumberFormat.getNumberInstance(Locale.of("es", "CO"));

	/**
	 * Formatea números tipo dinero para UI Ej: 70000 -> 70.000
	 */
	public static String format(double value) {
		return FORMATTER.format(value);
	}

	/**
	 * Formato con símbolo de peso colombiano Ej: 70000 -> $ 70.000
	 */
	public static String formatCurrency(double value) {
		return "$ " + FORMATTER.format(value);
	}

	/**
	 * Convierte texto formateado a número Ej: "70.000" -> 70000
	 */
	public static double parse(String value) {
		try {
			if (value == null || value.isEmpty())
				return 0;

			String clean = value.replace(".", "").replace(",", ".");
			return Double.parseDouble(clean);

		} catch (Exception e) {
			return 0;
		}
	}

}
