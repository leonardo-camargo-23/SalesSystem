package com.uptc.camargo.siaucho.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.FiraFont;

/**
 * Ventana de carga inicial del sistema. 
 * Muestra el logo, un texto de carga y
 * una barra de progreso.
 */
public class SplashScreenView extends JFrame {
    // Panel principal de la ventana
    private JPanel panel;
    // Barra de progreso de carga
    private JProgressBar progressBar;
    // Icono del logo
    private ImageIcon logoIcon;
    // Etiqueta que contiene el logo
    private JLabel logoLabel;
    // Texto mostrado debajo del logo
    private CustomLabel text;
    // Imagen escalada del logo
    private Image image;

    public SplashScreenView() {

        // Configuración básica de la ventana
        this.initialConfiguration();
        
        // Creación del panel principal
        panel = new JPanel();
        // Color de fondo del panel
        
        // Organización vertical de componentes
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // ----- LOGO -----//
        // Carga el logo desde resources
        logoIcon = new ImageIcon(getClass().getResource("/sistemImages/LOGO-MARKET.png"));
        // Escala la imagen del logo
        image = logoIcon.getImage().getScaledInstance(280, 280, Image.SCALE_SMOOTH);
        // Convierte la imagen escalada nuevamente en icono
        ImageIcon resizedIcon = new ImageIcon(image);
        // Crea la etiqueta que mostrará el logo
        logoLabel = new JLabel(resizedIcon);

        // Centra horizontalmente el logo
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Texto de carga del sistema
        text = new CustomLabel("Cargando sistema ...", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);

        // -----PROGRESSBAR ----- //

        // Creación de la barra de progreso
        progressBar = new JProgressBar();
        // Color de fondo de la barra
        // progressBar.setBackground(Colors.COLOR_WHITE);
        // Color de la carga
        // progressBar.setForeground(Colors.COLOR_OLIVE_GREEN);
        // Oculta el borde de la barra
        // progressBar.setBorderPainted(false);
        
        // progressBar.setForeground(new Color(50, 75, 27));

        // Fuente del porcentaje
        progressBar.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        // Tamaño preferido de la barra
        progressBar.setPreferredSize(new Dimension(350, 28));
        // Tamaño máximo para evitar expansión
        progressBar.setMaximumSize(new Dimension(350, 28));
        // Valor mínimo de progreso
        progressBar.setMinimum(0);
        // Valor máximo de progreso
        progressBar.setMaximum(100);
        // Muestra el porcentaje en la barra
        progressBar.setStringPainted(true);

        // Centra horizontalmente los componentes
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        text.setAlignmentX(Component.CENTER_ALIGNMENT);
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Espacio superior
        panel.add(Box.createVerticalStrut(55));
        // Agrega el logo
        panel.add(logoLabel);
        // Espacio entre componentes
        panel.add(Box.createVerticalStrut(25));
        // Agrega la barra de progreso
        panel.add(progressBar);
        // Espacio entre componentes
        panel.add(Box.createVerticalStrut(15));
        // Agrega el texto
        panel.add(text);

        // Agrega el panel a la ventana
        this.add(panel);
    }

    public void initialConfiguration() {
        setSize(700, 500);
        setLocationRelativeTo(null);
        setUndecorated(true);
    }

    /**
     * Actualiza el valor de la barra de progreso.
     *
     * @param value Nuevo valor del progreso.
     */
    public void updateProgress(int value) {
        progressBar.setValue(value);
    }

    /**
     * Cierra la ventana Splash Screen.
     */
    public void close() {
        dispose();
    }

}