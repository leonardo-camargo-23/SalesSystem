package com.uptc.camargo.siaucho.runner;

import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.uptc.camargo.siaucho.database.DatabaseInitializer;
import com.uptc.camargo.siaucho.model.HomeDashboardModel;
import com.uptc.camargo.siaucho.model.SplashScreenModel;
import com.uptc.camargo.siaucho.model.UserManagementModel;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.presenter.HomeDashboardPresenter;
import com.uptc.camargo.siaucho.presenter.LoginPresenter;
import com.uptc.camargo.siaucho.presenter.SplashScreenPresenter;
import com.uptc.camargo.siaucho.presenter.UserManagementPresenter;
import com.uptc.camargo.siaucho.service.readerAndWriter.ImageDirectories;
import com.uptc.camargo.siaucho.service.readerAndWriter.PreferencesReader;
import com.uptc.camargo.siaucho.session.Session;
import com.uptc.camargo.siaucho.view.HomeDashboardView;
import com.uptc.camargo.siaucho.view.LoginView;
import com.uptc.camargo.siaucho.view.SplashScreenView;
import com.uptc.camargo.siaucho.view.UserManagementView;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

public class Main {
    
    private static UserManagementPresenter userManagementPresenter;

    public static void main(String[] args) {
   
        //ThemeManager.useLightTheme();
        //ThemeManager.useDarkTheme();
        ThemeManager.useNordTheme();


    	UIManager.put(
    		    "ScrollPane.border",
    		    BorderFactory.createLineBorder(
    		        UIManager.getColor("Component.borderColor")
    		    )
    		);
    	
        // Ejecuta este bloque en el hilo de eventos de Swing
        // Este hilo es el encargado de dibujar y actualizar la interfaz gráfica
        SwingUtilities.invokeLater(() -> {

            // Inicializa las carpetas donde se almacenarán las imágenes del sistema
            ImageDirectories.initImageFolders();
            
            // Inicializa la base de datos.
            // Si no existe, crea las tablas y registra la información inicial.
            DatabaseInitializer.initialize();

            // Carga la configuración de la aplicación (archivos, properties, etc.)
            loadConfi();
            
            // Se inicia el ManagementePresenter para poder validar al usuario.
            userManagementPresenter = initUserManagement();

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
            // Esto no lo pongo en el hilo de Swing porque inicialmente estaba bloqueando la
            // interfaz
            presenter.startLoading();
            // Cuando termina la carga, volvemos al hilo de Swing
            // para abrir la ventana login y luego la ventana principal de la aplicación
            SwingUtilities.invokeLater(() -> {
                view.dispose();
                initLogin();
            });
        }).start(); // Inicia el hilo
    }

    public static void loadConfi() {
        // Se cargan las fuentes disponibles en el sistema
        ManagerFonts.loadFonts();
        // Lee las preferencias guardadas del usuario
        PreferencesReader preferencesReader = new PreferencesReader();
        // Restaura la fuente seleccionada previamente
        switch (preferencesReader.getFontFamily()) {
            case "Fira Code":
                ManagerFonts.setCurrentFont(1);
                break;
            case "Rubik":
                ManagerFonts.setCurrentFont(2);
                break;
            case "Space Mono":
                ManagerFonts.setCurrentFont(3);
                break;
            default:
                ManagerFonts.setCurrentFont(1);
                break;
        }
        // Restaura la escala de la interfaz
        ManagerFonts.setScale(preferencesReader.getScale());
    }

    /**
     * Inicializa y muestra el dashboard principal del sistema.
     *
     * @param user Usuario que ha iniciado sesión.
     */
    public static void homeDashboardView(UserModel user) {
        Session.setCurrentUser(user);
        // Se crean los componentes del dashboard principal (MVP)
        HomeDashboardView view = new HomeDashboardView();
        HomeDashboardModel model = new HomeDashboardModel();
        HomeDashboardPresenter presenter = new HomeDashboardPresenter(model, view);
        // Se conecta la vista con su presenter
        view.setPresenter(presenter);
        presenter.setManagementPresenter(userManagementPresenter);
        // Se muestra la ventana principal
        view.setVisible(true);
    }

    /**
     * Inicializa y muestra la ventana de inicio de sesión.
     */
    public static void initLogin() {
        LoginView view = new LoginView();
        LoginPresenter presenter = new LoginPresenter(view);
        // Se establece la comunicación entre la vista y el presenter
        view.setPresenter(presenter);
        // Se muestra la ventana de inicio de sesión
        view.setVisible(true);
    }

    /**
     * Inicializa el módulo de gestión de usuarios.
     *
     * @return Presenter encargado de la gestión de usuarios.
     */
    public static UserManagementPresenter initUserManagement() {
        UserManagementModel model = new UserManagementModel();
        UserManagementView view = new UserManagementView();
        UserManagementPresenter presenter = new UserManagementPresenter(model, view);
        // Se conecta la vista con su presenter
        view.setPresenter(presenter);
        // Se cargan los usuarios almacenados
        presenter.loadUsers();
        return presenter;
    }

}
