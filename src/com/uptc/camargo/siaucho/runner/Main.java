package com.uptc.camargo.siaucho.runner;

import java.awt.Color;

import com.uptc.camargo.siaucho.model.CategoryFormModel;
import com.uptc.camargo.siaucho.presenter.AppPresenter;

public class Main {

    public static void main(String[] args) {
        
        AppPresenter presenter = new AppPresenter();
        //presenter.init();
        //presenter.helpWindow();
        //presenter.homeDashboardView();
        //presenter.addCategoryView();
        CategoryFormModel category = new CategoryFormModel(1,"sdafsd","sdfasdfas",new Color(0x4CAF50),"activa");
        presenter.editCategoryView(category);
    }
}
