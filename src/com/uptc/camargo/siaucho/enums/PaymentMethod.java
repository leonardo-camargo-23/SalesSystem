package com.uptc.camargo.siaucho.enums;

/**
 * Representa los métodos de pago disponibles dentro del sistema.
 *
 * Permite evitar el uso de cadenas de texto literales ("Efectivo",
 * "Transferencia") a lo largo de la aplicación, facilitando el mantenimiento y
 * reduciendo errores por escritura.
 */
public enum PaymentMethod {

	// Pago realizado en efectivo.
	CASH("Efectivo"),

	// Pago realizado mediante transferencia bancaria.
	TRANSFER("Transferencia");

	// Valor textual que será mostrado al usuario y almacenado en la base de datos.
	private final String value;

	/**
	 * Crea un nuevo método de pago.
	 *
	 * @param value representación textual del método de pago.
	 */
	PaymentMethod(String value) {
		this.value = value;
	}

	/**
	 * Obtiene la representación textual del método de pago.
	 *
	 * @return valor del método de pago.
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Obtiene el método de pago correspondiente a una representación textual.
	 *
	 * Si el valor recibido no coincide con ningún método registrado, se retorna
	 * {@link #CASH} como valor por defecto.
	 *
	 * @param value representación textual del método de pago.
	 * @return método de pago correspondiente.
	 */
	public static PaymentMethod fromValue(String value) {
		for (PaymentMethod method : values()) {
			if (method.getValue().equalsIgnoreCase(value)) {
				return method;
			}
		}
		return CASH;
	}

	/**
	 * Retorna la representación textual del método de pago.
	 *
	 * Permite que el valor mostrado en componentes como JComboBox sea el texto
	 * amigable para el usuario.
	 *
	 * @return representación textual del método de pago.
	 */
	@Override
	public String toString() {
		return value;
	}

}
