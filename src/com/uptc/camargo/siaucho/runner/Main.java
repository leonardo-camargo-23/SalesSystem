package com.uptc.camargo.siaucho.runner;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.presenter.AboutPresenter;
import com.uptc.camargo.siaucho.presenter.SplashScreenPresenter;
import com.uptc.camargo.siaucho.view.AboutView;
import com.uptc.camargo.siaucho.view.SplashScreenView;

public class Main {

    public static void main(String[] args) {

        /* SplashScreen
         * 
         * SplashScreenModel model = new SplashScreenModel(); SplashScreenView view =
         * new SplashScreenView(); SplashScreenPresenter presenter = new
         * SplashScreenPresenter(model, view); view.setVisible(true);
         * presenter.startLoading();
         */

        // Help window
        AboutView view = new AboutView();
        AboutModel model = new AboutModel();
        AboutPresenter presenter = new AboutPresenter(model, view);
        presenter.openView();

    }

}
