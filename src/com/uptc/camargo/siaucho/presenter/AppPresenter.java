package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.view.AboutView;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.SplashScreenView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class AppPresenter {

    public AppPresenter() {
        ManagerFonts.loadFonts();
        ManagerFonts.setCurrentFont(1);
    }

    public void splashScreen() {
        SplashScreenModel model = new SplashScreenModel();
        SplashScreenView view = new SplashScreenView();
        SplashScreenPresenter presenter = new SplashScreenPresenter(model, view);
        view.setVisible(true);
        presenter.startLoading();
    }

    public void helpWindow() {
        AboutView view = new AboutView();
        AboutModel model = new AboutModel();
        AboutPresenter presenter = new AboutPresenter(model, view);
        presenter.openView();
    }

    public void homeDashboardView() {
        HomeDashboardView view = new HomeDashboardView();
        view.setVisible(true);
    }

    public void init() {
        this.splashScreen();
    }

}
