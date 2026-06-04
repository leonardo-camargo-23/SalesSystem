package com.uptc.camargo.siaucho.presenter;

import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.view.SplashScreenView;

public class SplashScreenPresenter {

    private SplashScreenModel model;
    private SplashScreenView view;

    public SplashScreenPresenter(SplashScreenModel model, SplashScreenView view) {
        this.model = model;
        this.view = view;
    }

    public void startLoading() {
        // Calcula el tiempo de espera entre cada avance
        // de la barra de progreso
        // para este caso 7000/100
        int delay = model.getLoadingTime() / model.getMaxProgress();
        try {
            // Recorre el progreso desde 0 hasta el máximo
            for (int i = 0; i <= model.getMaxProgress(); i++) {
                // Actualiza el progreso en el modelo
                model.setProgress(i);
                // Actualiza visualmente la barra en la vista
                view.updateProgress(model.getProgress());
                // Pausa el hilo para crear el efecto de carga
                Thread.sleep(delay);
            }
            // Cierra la ventana de carga al terminar
            view.close();
        } catch (InterruptedException e) {
            // Muestra el error en consola si el hilo falla
            e.printStackTrace();
        }
    }

}
