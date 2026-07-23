package com.uptc.camargo.siaucho.enums;

public enum CategoryStatus {

	ACTIVE("Activa"), INACTIVE("Inactiva");

	private final String value;

	CategoryStatus(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
}
