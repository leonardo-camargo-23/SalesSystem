package com.uptc.camargo.siaucho.interfaces;

import java.util.ArrayList;

// Interfaz base para formularios
public interface BaseFormInterface {

    // Valida los datos del formulario
    public boolean validate();

    // Devuelve la lista de errores encontrados en la validación
    public ArrayList<String> getErrors();

}
