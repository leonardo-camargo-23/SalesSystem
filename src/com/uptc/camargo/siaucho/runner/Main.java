package com.uptc.camargo.siaucho.runner;

import com.uptc.camargo.siaucho.model.HomeDashboardModel;
import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.presenter.HomeDashboardPresenter;
import com.uptc.camargo.siaucho.presenter.SplashScreenPresenter;
import com.uptc.camargo.siaucho.service.readerAndWriter.PreferencesReader;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.SplashScreenView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class Main {

    public static void main(String[] args) {
        
        loadConfi();
        //splashScreen();
        homeDashboardView();

    }

    public static void loadConfi() {
        ManagerFonts.loadFonts();
        // Leer preferencias guardadas
        PreferencesReader preferencesReader = new PreferencesReader();
        // Restaurar fuente
        if (preferencesReader.getFontFamily().equals("Symbola")) {
            ManagerFonts.setCurrentFont(2);
        } else {
            ManagerFonts.setCurrentFont(1);
        }
        // Restaurar escala
        ManagerFonts.setScale(preferencesReader.getScale());
    }
    
    public static void splashScreen() {
        SplashScreenModel model = new SplashScreenModel();
        SplashScreenView view = new SplashScreenView();
        SplashScreenPresenter presenter = new SplashScreenPresenter(model, view);
        view.setVisible(true);
        presenter.startLoading();
    }

    public static void homeDashboardView() {
        HomeDashboardView view = new HomeDashboardView();
        HomeDashboardModel model = new HomeDashboardModel();
        HomeDashboardPresenter presenter = new HomeDashboardPresenter(model,view);
        view.setPresenter(presenter);
        view.setVisible(true);
    }

}
