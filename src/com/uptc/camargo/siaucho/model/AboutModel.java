package com.uptc.camargo.siaucho.model;

public class AboutModel {

    // Información del desarrollador
    private String developer;
    // Correo electrónico
    private String email;
    // Número telefónico
    private String phone;
    // Ubicación
    private String location;
    // Año del proyecto
    private String year;
    // Nombre del sistema
    private String systemName;
    // Versión del sistema
    private String version;
    // Plataforma del sistema
    private String platform;
    // Tipo de aplicación
    private String applicationType;
    // Base de datos utilizada
    private String database;

    public AboutModel(String developer, String email, String phone, String location, String year, String systemName,
                      String version, String platform, String applicationType, String database) {
        this.developer = developer;
        this.email = email;
        this.phone = phone;
        this.location = location;
        this.year = year;
        this.systemName = systemName;
        this.version = version;
        this.platform = platform;
        this.applicationType = applicationType;
        this.database = database;
    }

    public AboutModel() {

    }

    // GETTERS Y SETTERS //

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getDatabase() {
        return database;
    }

    public void setDatabase(String database) {
        this.database = database;
    }

}
