package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.model.CategoryFormModel;
import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.view.AboutView;
import com.uptc.camargo.siaucho.view.CategoryFormView;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.SplashScreenView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class AppPresenter {

    public AppPresenter() {
        ManagerFonts.loadFonts();
        ManagerFonts.setCurrentFont(2);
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

    public void addCategoryView() {
        CategoryFormModel model = new CategoryFormModel();
        CategoryFormView view = new CategoryFormView();
        CategoryFormPresenter presenter = new CategoryFormPresenter(model,view);
        view.setPresenter(presenter);
        view.setVisible(true);  
    }
    
    public void editCategoryView(CategoryFormModel category) {
        CategoryFormModel model = new CategoryFormModel();
        CategoryFormView view = new CategoryFormView(category);
        CategoryFormPresenter presenter = new CategoryFormPresenter(model,view);
        view.setPresenter(presenter);
        view.setVisible(true);   
    }

    public void init() {
        this.splashScreen();
    }

}
