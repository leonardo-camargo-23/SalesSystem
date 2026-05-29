package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.SystemInfoReader;
import com.uptc.camargo.siaucho.view.AboutView;

public class AboutPresenter {

    private AboutModel model;
    private AboutView view;
    private SystemInfoReader reader;

    public AboutPresenter(AboutModel model, AboutView view) {
        this.view = view;
        this.reader = new SystemInfoReader();
        this.model = new AboutModel();

        loadModel();
        updateView();
    }

    /**
     * Paso 1: Cargar datos del archivo al modelo
     */
    private void loadModel() {
        model.setDeveloper(reader.get("developer.name"));
        model.setEmail(reader.get("developer.email"));
        model.setPhone(reader.get("developer.phone"));
        model.setLocation(reader.get("developer.location"));
        model.setYear(reader.get("developer.year"));

        model.setSystemName(reader.get("system.name"));
        model.setVersion(reader.get("system.version"));
        model.setPlatform(reader.get("system.platform"));
        model.setApplicationType(reader.get("system.applicationType"));
        model.setDatabase(reader.get("system.database"));
    }

    /**
     * Paso 2: Pasar datos del modelo a la vista
     */
    private void updateView() {
        view.setDeveloperValue(model.getDeveloper());
        view.setEmailValue(model.getEmail());
        view.setPhoneValue(model.getPhone());
        view.setLocationValue(model.getLocation());
        view.setYearValue(model.getYear());

        view.setSystemNameValue(model.getSystemName());
        view.setVersionValue(model.getVersion());
        view.setPlatformValue(model.getPlatform());
        view.setApplicationTypeValue(model.getApplicationType());
        view.setDatabaseValue(model.getDatabase());
    }

    public void openView() {
        view.setVisible(true);
    }
    
}
