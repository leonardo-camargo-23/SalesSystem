package com.uptc.camargo.siaucho.forms;

import java.util.ArrayList;

import com.uptc.camargo.siaucho.interfaces.BaseFormInterface;

public class LoginForm implements BaseFormInterface {

    // Datos Recibidos //
    private String userName;
    private String password;

    // VALIDACIÓN //
    private ArrayList<String> errors;
    private boolean valid;

    public LoginForm(String userName, String password) {
        this.userName = cleanUserName(userName);
        this.password = cleanPassword(password);
        this.valid = true;
        this.errors = new ArrayList<>();
    }

    /**
     * Valida los campos del formulario
     */
    @Override
    public boolean validate() {

        // Limpiar errores anteriores
        this.errors.clear();

        // Reiniciar estado
        this.valid = true;

        // ---- USERNAME ---- //
        if (this.userName.isBlank()) {
            this.errors.add("El nombre de usuario es obligatorio");
            this.valid = false;
        }
        // ---- PASSWORD ---- //
        if (this.password.isBlank()) {
            this.errors.add("La contraseña es obligatoria");
            this.valid = false;
        }
        return this.valid;
    }

    // ---------- CLEAN METHODS ---------- //

    public String cleanUserName(String userName) {
        return userName == null ? "" : userName.trim();
    }

    public String cleanPassword(String password) {
        return password == null ? "" : password.trim();
    }

    // ---------- GETTERS & SETTERS ---------- //

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public void setErrors(ArrayList<String> errors) {
        this.errors = errors;
    }

    @Override
    public ArrayList<String> getErrors() {
        return this.errors;
    }
    
}