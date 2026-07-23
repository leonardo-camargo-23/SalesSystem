package com.uptc.camargo.siaucho.enums;

public enum UserRole {

	ADMINISTRATOR("Administrador"), EMPLOYEE("Empleado");

	private final String value;

	UserRole(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
	
}
