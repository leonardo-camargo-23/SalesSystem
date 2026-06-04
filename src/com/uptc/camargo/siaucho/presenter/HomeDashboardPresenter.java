package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.AboutModel;
import com.uptc.camargo.siaucho.model.CategoryManagementModel;
import com.uptc.camargo.siaucho.model.HomeDashboardModel;
import com.uptc.camargo.siaucho.model.PreferencesModel;
import com.uptc.camargo.siaucho.model.ProductManagementModel;
import com.uptc.camargo.siaucho.view.AboutView;
import com.uptc.camargo.siaucho.view.CategoryManagementView;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.PreferencesView;
import com.uptc.camargo.siaucho.view.ProductManagementView;

public class HomeDashboardPresenter {
    
    private ProductManagementView productView;
    private ProductManagementModel productModel;
    private ProductManagementPresenter productPresenter;
    
    private CategoryManagementView categoryView;
    private CategoryManagementModel categoryModel;
    private CategoryManagementPresenter categoryPresenter;
    
    private HomeDashboardModel model;
    private HomeDashboardView vieww;

    public HomeDashboardPresenter() {
        
    }
    
    public HomeDashboardPresenter(HomeDashboardModel model, HomeDashboardView vieww) {
        this.model = model;
        this.vieww = vieww;
        this.initCategoryManagement();
        this.initProductManagement();
    }

    public void openAbout() {
        AboutView view = new AboutView();
        AboutModel model = new AboutModel();
        AboutPresenter presenter = new AboutPresenter(model, view);
        presenter.openView();
    }

    public void openPreferences() {
        PreferencesModel model = new PreferencesModel();
        PreferencesView view = new PreferencesView();
        PreferencesPresenter presenter = new PreferencesPresenter(model, view);
        view.setPresenter(presenter);
        view.setVisible(true);
    }
    
    public void initProductManagement() {
        productModel = new ProductManagementModel();
        productView = new ProductManagementView();
        productPresenter = new ProductManagementPresenter(productModel, productView, categoryModel);
        productView.setPresenter(productPresenter);
        productPresenter.loadProducts();
    }
    
    public void initCategoryManagement() {
        categoryModel = new CategoryManagementModel();
        categoryView = new CategoryManagementView();
        categoryPresenter = new CategoryManagementPresenter(categoryModel, categoryView);
        categoryView.setPresenter(categoryPresenter);
        categoryPresenter.loadCategories();
    }
    
    public void openProductManagement() {
        productView.setVisible(true);
    }
    
    public void openCategoryManagement() {
        categoryView.setVisible(true);
    }

}
