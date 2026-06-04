package com.uptc.camargo.siaucho.runner;

import javax.swing.SwingUtilities;

import com.uptc.camargo.siaucho.model.HomeDashboardModel;
import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.presenter.HomeDashboardPresenter;
import com.uptc.camargo.siaucho.presenter.SplashScreenPresenter;
import com.uptc.camargo.siaucho.service.readerAndWriter.ImageDirectories;
import com.uptc.camargo.siaucho.service.readerAndWriter.PreferencesReader;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.SplashScreenView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class Main {

    public static void main(String[] args) {

        // Ejecuta este bloque en el hilo de eventos de Swing
        // Este hilo es el encargado de dibujar y actualizar la interfaz gráfica
        SwingUtilities.invokeLater(() -> {

            // Inicializa las carpetas donde se almacenarán las imágenes del sistema
            ImageDirectories.initImageFolders();

            // Carga la configuración de la aplicación (archivos, properties, etc.)
            loadConfi();

            // Muestra la pantalla de carga (Splash Screen)
            splashScreen();
        });
    }


    // Método encargado de mostrar la Splash Screen y manejar la carga inicial
    public static void splashScreen() {
        // Creación del patrón MVP (Model - View - Presenter)
        SplashScreenModel model = new SplashScreenModel();   
        SplashScreenView view = new SplashScreenView();       
        SplashScreenPresenter presenter = new SplashScreenPresenter(model, view); 
        // Muestra la ventana del Splash Screen en pantalla
        view.setVisible(true);
        // Se crea un hilo en segundo plano para no congelar la interfaz
        // Este hilo se encarga del proceso de carga
        new Thread(() -> {
            // Ejecuta la lógica de carga (progreso, inicialización, simulación, etc.)
            // Esto no lo pongo en el hilo de Swing porque inicialmente estaba bloqueando la interfaz
            presenter.startLoading();
            // Cuando termina la carga, volvemos al hilo de Swing
            // para abrir la ventana principal de la aplicación
            SwingUtilities.invokeLater(() -> {
                homeDashboardView(); 
            });
        }).start(); // Inicia el hilo
    }

    public static void loadConfi() {
        // Se carga las fuentes disponibles en el sistema
        ManagerFonts.loadFonts();
        // Lee las preferencias guardadas del usuario
        PreferencesReader preferencesReader = new PreferencesReader();
        // Restaura la fuente seleccionada previamente
        if (preferencesReader.getFontFamily().equals("Symbola")) {
            ManagerFonts.setCurrentFont(2);
        } else {
            ManagerFonts.setCurrentFont(1);
        }
        // Restaura la escala de la interfaz
        ManagerFonts.setScale(preferencesReader.getScale());
    }

    public static void homeDashboardView() {
        // Se crean los componentes del dashboard principal (MVP)
        HomeDashboardView view = new HomeDashboardView();
        HomeDashboardModel model = new HomeDashboardModel();
        HomeDashboardPresenter presenter = new HomeDashboardPresenter(model, view);
        // Se conecta la vista con su presenter
        view.setPresenter(presenter);
        // Se muestra la ventana principal
        view.setVisible(true);
    }
    
}
