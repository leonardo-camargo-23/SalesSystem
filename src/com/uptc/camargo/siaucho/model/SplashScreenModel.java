package com.uptc.camargo.siaucho.model;

public class SplashScreenModel {

    // Valor actual del progreso de la barra de carga
    private int progress;
    // Valor máximo que puede alcanzar la barra
    private int maxProgress;
    // Tiempo total de carga en milisegundos
    private int loadingTime;

    public SplashScreenModel() {
        // Valor inicial del progreso
        progress = 0;
        // Porcentaje máximo de la barra
        maxProgress = 100;
        // Tiempo total de carga (7 segundos)
        loadingTime = 7000;
    }

    // Retorna el valor actual del progreso
    public int getProgress() {
        return progress;
    }

    // Actualiza el valor actual del progreso
    public void setProgress(int progress) {
        this.progress = progress;
    }

    // Retorna el valor máximo de la barra
    public int getMaxProgress() {
        return maxProgress;
    }

    // Retorna el tiempo total de carga
    public int getLoadingTime() {
        return loadingTime;
    }

}
