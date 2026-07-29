package com.uptc.camargo.siaucho.enums;

/**
 * Representa los posibles estados de un producto dentro del sistema.
 *
 * Permite evitar el uso de cadenas de texto literales ("Activo", "Inactivo") a
 * lo largo de la aplicación, facilitando el mantenimiento y reduciendo errores
 * por escritura.
 */
public enum ProductStatus {

	// Producto disponible para su comercialización.
	ACTIVE("Activo"),

	// Producto deshabilitado o fuera de uso.
	INACTIVE("Inactivo");

	// Valor textual que será almacenado en la base de datos
	// y mostrado al usuario.
	private final String value;

	/**
	 * Crea un nuevo estado de producto.
	 *
	 * @param value representación textual del estado.
	 */
	ProductStatus(String value) {
		this.value = value;
	}

	/**
	 * Obtiene la representación textual del estado.
	 *
	 * @return valor del estado.
	 */
	public String getValue() {
		return value;
	}
	
	/**
	 * Obtiene el estado del producto correspondiente al valor recibido.
	 *
	 * Recorre todos los estados definidos en el enum y devuelve aquel cuya
	 * representación textual coincide con el valor indicado. Si no encuentra
	 * ninguna coincidencia, retorna el estado ACTIVO por defecto.
	 *
	 * @param value representación textual del estado.
	 * @return estado del producto correspondiente al valor recibido o
	 *         {@code ACTIVE} si no existe coincidencia.
	 */
	public static ProductStatus fromValue(String value) {
		for (ProductStatus status : values()) {
			if (status.getValue().equalsIgnoreCase(value)) {
				return status;
			}
		}
		return ACTIVE;
	}

	/**
	 * Devuelve la representación textual del estado.
	 *
	 * Este método permite que componentes como JComboBox muestren el texto amigable
	 * en lugar del nombre del enum.
	 *
	 * @return representación textual del estado.
	 */
	@Override
	public String toString() {
		return value;
	}

}
