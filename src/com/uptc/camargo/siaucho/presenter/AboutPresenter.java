package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.service.readerAndWriter.SystemInfoReader;
import com.uptc.camargo.siaucho.view.AboutView;

public class AboutPresenter {

    // modelo con la información del sistema
    private AboutModel model;

    // vista del "Acerca de"
    private AboutView view;

    // lector de información del sistema (properties o archivo)
    private SystemInfoReader reader;

    public AboutPresenter(AboutModel model, AboutView view) {
        this.model = model;
        this.view = view;
        this.reader = new SystemInfoReader();
        // carga la información al iniciar
        loadModel();
        // actualiza la vista con los datos cargados
        updateView();
    }

    /**
     * carga la información desde el archivo al modelo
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
     * pasa la información del modelo a la vista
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

    /**
     * abre la ventana de "Acerca de"
     */
    public void openView() {
        view.setVisible(true);
    }

}
