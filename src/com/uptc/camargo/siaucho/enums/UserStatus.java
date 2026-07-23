package com.uptc.camargo.siaucho.enums;

public enum UserStatus {

	ACTIVE("Activo"), INACTIVE("Inactivo");

	private final String value;

	UserStatus(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
	
}
