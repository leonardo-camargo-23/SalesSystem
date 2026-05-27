package com.uptc.camargo.siaucho.view;

import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.theme.Colors;

public class AboutView extends JFrame {

    private JPanel principalPanel;
    private JPanel panelLogo;
    private JPanel panelInfo;

    private CustomLabel developerInfoTitle;
    private CustomLabel developerLabel;
    private CustomLabel developerValue;
    private CustomLabel emailLabel;
    private CustomLabel emailValue;
    private CustomLabel phoneLabel;
    private CustomLabel phoneValue;
    private CustomLabel locationLabel;
    private CustomLabel locationValue;
    private CustomLabel yearLabel;
    private CustomLabel yearValue;

    private CustomLabel systemInfoTitle;
    private CustomLabel systemNameLabel;
    private CustomLabel systemNameValue;
    private CustomLabel versionLabel;
    private CustomLabel versionValue;
    private CustomLabel platformLabel;
    private CustomLabel platformValue;
    private CustomLabel applicationTypeLabel;
    private CustomLabel applicationTypeValue;
    private CustomLabel databaseLabel;
    private CustomLabel databaseValue;

    // Icono del logo
    private ImageIcon logoIcon;
    // Etiqueta que contiene el logo
    private JLabel logoLabel;
    // Imagen escalada del logo
    private Image image;

    private CustomLabel infoLogo;
    private CustomLabel infoDe;

    public AboutView() {

        initFrame();

        // Panel principal con GridBagLayout
        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBorder(new EmptyBorder(5, 10, 5, 10));
        principalPanel.setBackground(Colors.COLOR_WHITE);
        this.add(principalPanel);
        GridBagConstraints rules;

        // ----- LOGO -----//

        // Carga el logo desde resources
        logoIcon = new ImageIcon(getClass().getResource("/sistemImages/logoProyecto.png"));
        // Escala la imagen del logo
        image = logoIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        // Convierte la imagen escalada nuevamente en icono
        ImageIcon resizedIcon = new ImageIcon(image);
        // Crea la etiqueta que mostrará el logo
        logoLabel = new JLabel(resizedIcon);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panelLogo = new JPanel();
        panelLogo.add(Box.createVerticalStrut(30));
        panelLogo.setLayout(new BoxLayout(panelLogo, BoxLayout.Y_AXIS));
        panelLogo.setBackground(Colors.COLOR_CREAM);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelLogo.add(logoLabel);

        // InfoLogo e InfoDe

        infoLogo = new CustomLabel("<html><center>Sistema de<br>Inventario y Ventas</center></html>", 20,
                Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        infoLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoLogo.setHorizontalAlignment(SwingConstants.CENTER);

        panelLogo.add(infoLogo);

        infoDe = new CustomLabel(
                "<html><center>© Todos los derechos reservados.<br>Este sistema esta protegido por leyes<br>"
                        + "de derechos de autor.</center></html>",
                10, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        infoDe.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoDe.setHorizontalAlignment(SwingConstants.CENTER);

        panelLogo.add(Box.createVerticalStrut(110));
        panelLogo.add(infoDe);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 2;
        rules.weighty = 1.0;
        rules.weightx = 1.0;
        rules.anchor = GridBagConstraints.CENTER;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 5, 5);
        principalPanel.add(panelLogo, rules);

        // ----- PANEL INFO ----- //

        panelInfo = new JPanel(new GridLayout(13, 2));
        panelInfo.setBackground(Colors.COLOR_WHITE);

        // ----- DEVELOPER INFO ----- //

        developerInfoTitle = new CustomLabel("Informacion del Desarrollador", 20, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        developerLabel = new CustomLabel("👤     Desarrollador:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        developerValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        emailLabel = new CustomLabel("✉     Email:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        emailValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        phoneLabel = new CustomLabel("☎     Telefono:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        phoneValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        locationLabel = new CustomLabel("📍     Ubicion:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        locationValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        yearLabel = new CustomLabel("📆     Fecha:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        yearValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

        // ----- ADD COMPONENTS ----- //
        
        // Primera fila: título
        panelInfo.add(developerInfoTitle);
        panelInfo.add(new JLabel());
        
        // Información
        panelInfo.add(developerLabel);
        panelInfo.add(developerValue);
        
        panelInfo.add(emailLabel);
        panelInfo.add(emailValue);
        
        panelInfo.add(phoneLabel);
        panelInfo.add(phoneValue);
        
        panelInfo.add(locationLabel);
        panelInfo.add(locationValue);
        
        panelInfo.add(yearLabel);
        panelInfo.add(yearValue);

        // ----- SISTEM INFO ----- //

        systemInfoTitle = new CustomLabel("Informacion del Sistema", 20, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        systemNameLabel = new CustomLabel("🌐     Nombre del sistema:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        systemNameValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        versionLabel = new CustomLabel("🛠     Version:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        versionValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        platformLabel = new CustomLabel("💻     Plataforma:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        platformValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        applicationTypeLabel = new CustomLabel("📦     Tipo de Aplicacion:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        applicationTypeValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);
        databaseLabel = new CustomLabel("📁     Base de Datos:", 15, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
        databaseValue = new CustomLabel("", 15, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

        // ----- ADD COMPONENTS ----- //

        // Primera fila: título
        panelInfo.add(new JLabel());
        panelInfo.add(new JLabel());
        panelInfo.add(systemInfoTitle);
        panelInfo.add(new JLabel());

        // Información
        panelInfo.add(systemNameLabel);
        panelInfo.add(systemNameValue);

        panelInfo.add(versionLabel);
        panelInfo.add(versionValue);

        panelInfo.add(platformLabel);
        panelInfo.add(platformValue);

        panelInfo.add(applicationTypeLabel);
        panelInfo.add(applicationTypeValue);

        panelInfo.add(databaseLabel);
        panelInfo.add(databaseValue);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.gridwidth = 2;
        rules.gridheight = 2;
        rules.weighty = 1.0;
        rules.weightx = 1.0;
        rules.anchor = GridBagConstraints.CENTER;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 30, 5, 5);
        principalPanel.add(panelInfo, rules);

    }

    public void initFrame() {
        this.setSize(850, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Acerca de - Sistema de Inventario y Ventas");
        this.setResizable(false);
    }

    public void setDeveloperValue(String developerValue) {
        this.developerValue.setText(developerValue);
    }

    public void setEmailValue(String emailValue) {
        this.emailValue.setText(emailValue);
    }

    public void setPhoneValue(String phoneValue) {
        this.phoneValue.setText(phoneValue);
    }

    public void setLocationValue(String locationValue) {
        this.locationValue.setText(locationValue);
    }

    public void setYearValue(String yearValue) {
        this.yearValue.setText(yearValue);
    }

    public void setSystemNameValue(String systemNameValue) {
        this.systemNameValue.setText(systemNameValue);
    }

    public void setVersionValue(String versionValue) {
        this.versionValue.setText(versionValue);
    }

    public void setPlatformValue(String platformValue) {
        this.platformValue.setText(platformValue);
    }

    public void setApplicationTypeValue(String applicationTypeValue) {
        this.applicationTypeValue.setText(applicationTypeValue);
    }

    public void setDatabaseValue(String databaseValue) {
        this.databaseValue.setText(databaseValue);
    }

}
