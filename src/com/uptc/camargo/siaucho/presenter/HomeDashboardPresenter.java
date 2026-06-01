package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.HomeDashboardModel;
import com.uptc.camargo.siaucho.model.PreferencesModel;
import com.uptc.camargo.siaucho.view.AboutView;
import com.uptc.camargo.siaucho.view.CategoryManagementView;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.PreferencesView;

public class HomeDashboardPresenter {
    
    private HomeDashboardModel model;
    private HomeDashboardView vieww;

    public HomeDashboardPresenter() {
        
    }
    
    public HomeDashboardPresenter(HomeDashboardModel model, HomeDashboardView vieww) {
        this.model = model;
        this.vieww = vieww;
    }

    public void openAbout() {
        AboutView view = new AboutView();
        AboutModel model = new AboutModel();
        AboutPresenter presenter = new AboutPresenter(model, view);
        presenter.openView();
    }
    
    public void openCategoryManagement() {
        CategoryManagementModel model = new CategoryManagementModel();
        CategoryManagementView view = new CategoryManagementView();
        CategoryManagementPresenter presenter = new CategoryManagementPresenter(model,view);
        presenter.loadCategories();
        view.setPresenter(presenter);
        view.setVisible(true);
    }
    
    public void openPreferences() {
        PreferencesModel model = new PreferencesModel();
        PreferencesView view = new PreferencesView();
        PreferencesPresenter presenter = new PreferencesPresenter(model, view);
        view.setPresenter(presenter);
        view.setVisible(true);
    }

}
