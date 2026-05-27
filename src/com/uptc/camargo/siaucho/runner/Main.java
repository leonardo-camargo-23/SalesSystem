package com.uptc.camargo.siaucho.runner;

import com.uptc.camargo.siaucho.presenter.AppPresenter;

public class Main {

    public static void main(String[] args) {
        
        AppPresenter presenter = new AppPresenter();
        //presenter.init();
        //presenter.helpWindow();
        presenter.homeDashboardView();

    }
}
