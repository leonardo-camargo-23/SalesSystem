package com.uptc.camargo.siaucho.view;

import java.awt.Color;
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
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class AboutView extends JFrame {

    // Panel contenedor principal de toda la interfaz
    private JPanel principalPanel;
    // Panel encargado de mostrar el logo de la aplicación
    private JPanel panelLogo;
    // Panel que contiene toda la información mostrada al usuario
    private JPanel panelInfo;

    // SECCIÓN: INFORMACIÓN DEL DESARROLLADOR //

    // Título de la sección de información del desarrollador
    private CustomLabel developerInfoTitle;
    // Etiqueta y valor del nombre del desarrollador
    private CustomLabel developerLabel;
    private CustomLabel developerValue;
    // Etiqueta y valor del correo electrónico
    private CustomLabel emailLabel;
    private CustomLabel emailValue;
    // Etiqueta y valor del número de teléfono
    private CustomLabel phoneLabel;
    private CustomLabel phoneValue;
    // Etiqueta y valor de la ubicación del desarrollador
    private CustomLabel locationLabel;
    private CustomLabel locationValue;
    // Etiqueta y valor del año o fecha de desarrollo
    private CustomLabel yearLabel;
    private CustomLabel yearValue;

    // SECCIÓN: INFORMACIÓN DEL SISTEMA //

    // Título de la sección de información del sistema
    private CustomLabel systemInfoTitle;
    // Etiqueta y valor del nombre del sistema
    private CustomLabel systemNameLabel;
    private CustomLabel systemNameValue;
    // Etiqueta y valor de la versión de la aplicación
    private CustomLabel versionLabel;
    private CustomLabel versionValue;
    // Etiqueta y valor de la plataforma donde se ejecuta
    private CustomLabel platformLabel;
    private CustomLabel platformValue;
    // Etiqueta y valor del tipo de aplicación
    private CustomLabel applicationTypeLabel;
    private CustomLabel applicationTypeValue;
    // Etiqueta y valor de la base de datos utilizada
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

        // Configuración básica de la ventana
        initFrame();

        // Panel principal con GridBagLayout
        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBorder(new EmptyBorder(5, 10, 5, 10));
        this.add(principalPanel);
        GridBagConstraints rules;

        // ----- LOGO -----//

        // Carga el logo desde resources
        logoIcon = new ImageIcon(getClass().getResource("/sistemImages/Logo.png"));
        // Escala la imagen del logo
        image = logoIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        // Convierte la imagen escalada nuevamente en icono
        ImageIcon resizedIcon = new ImageIcon(image);
        // Crea la etiqueta que mostrará el logo
        logoLabel = new JLabel(resizedIcon);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // =========================================================
        // PANEL DEL LOGO E INFORMACIÓN GENERAL
        // =========================================================

        // Crear panel que contendrá el logo y la información descriptiva
        Color panelColor = UIManager.getColor("Panel.background");

        panelLogo = new JPanel();
        panelLogo.setBackground(new Color(
            Math.max(panelColor.getRed() - 10, 0),
            Math.max(panelColor.getGreen() - 10, 0),
            Math.max(panelColor.getBlue() - 10, 0)
        ));

        // Espacio superior para separar el contenido del borde
        panelLogo.add(Box.createVerticalStrut(30));

        // Organiza los componentes verticalmente
        panelLogo.setLayout(new BoxLayout(panelLogo, BoxLayout.Y_AXIS));

        // Color de fondo del panel
        //panelLogo.setBackground(Colors.COLOR_CREAM);

        // Centrar el logo horizontalmente dentro del panel
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Agregar logo al panel
        panelLogo.add(logoLabel);

        // TÍTULO O NOMBRE DEL SISTEMA //

        // Nombre principal de la aplicación mostrado debajo del logo
        infoLogo = new CustomLabel(
                "<html><center>Sistema de<br>Inventario y Ventas</center></html>",
                ManagerFonts.SUBTITLE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );

        // Centrar el componente dentro del BoxLayout
        infoLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Centrar el texto dentro del JLabel
        infoLogo.setHorizontalAlignment(SwingConstants.CENTER);
        // Agregar título al panel
        panelLogo.add(infoLogo);

        // INFORMACIÓN LEGAL / DERECHOS DE AUTOR //

		infoDe = new CustomLabel(
				"<html>"
				+ "<center>Todos los derechos reservados.<br>" 
						+ "Este sistema está protegido por leyes<br>"
						+ "de derechos de autor.</center></html>",
				ManagerFonts.CAPTION, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

        // Centrar el componente dentro del panel
        infoDe.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Centrar el contenido del texto
        infoDe.setHorizontalAlignment(SwingConstants.CENTER);
        // Espacio vertical entre el título y el texto legal
        panelLogo.add(Box.createVerticalStrut(110));
        // Agregar texto legal al panel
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
        
        this.initInfonLabels();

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
        this.setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Acerca de - Sistema de Inventario y Ventas");
        this.setResizable(false);
    }
    
    public void initInfonLabels() {
        
        // ----- DEVELOPER INFO ----- //
        
		developerInfoTitle = new CustomLabel("Developer Information", ManagerFonts.SUBTITLE,
				Colors.COLOR_OLIVE_GREEN, Font.BOLD);
		developerLabel = new CustomLabel("Desarrollador:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY,
				Font.BOLD);
		Color flatColor = UIManager.getColor("Label.foreground");
		developerLabel.setIcon(Icons.developer(flatColor, ManagerFonts.BODY));
		developerLabel.setIconTextGap(20);

		developerValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		emailLabel = new CustomLabel("Email:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		emailLabel.setIcon(Icons.email(flatColor, ManagerFonts.BODY));
		emailLabel.setIconTextGap(20);

		emailValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		phoneLabel = new CustomLabel("Teléfono:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		phoneLabel.setIcon(Icons.phone(flatColor, ManagerFonts.BODY));
		phoneLabel.setIconTextGap(20);

		phoneValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		locationLabel = new CustomLabel("Ubicación:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		locationLabel.setIcon(Icons.location(flatColor, ManagerFonts.BODY));
		locationLabel.setIconTextGap(22);

		locationValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		yearLabel = new CustomLabel("Fecha:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		yearLabel.setIcon(Icons.date(flatColor, ManagerFonts.BODY));
		yearLabel.setIconTextGap(23);

		yearValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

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

		systemInfoTitle = new CustomLabel("System Information", ManagerFonts.SUBTITLE, Colors.COLOR_OLIVE_GREEN,
				Font.BOLD);
		systemNameLabel = new CustomLabel("Nombre del sistema:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY,
				Font.BOLD);
		systemNameLabel.setIcon(Icons.systemName(flatColor, ManagerFonts.BODY));
		systemNameLabel.setIconTextGap(20);

		systemNameValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		versionLabel = new CustomLabel("Versión:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		versionLabel.setIcon(Icons.version(flatColor, ManagerFonts.BODY));
		versionLabel.setIconTextGap(20);

		versionValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		platformLabel = new CustomLabel("Plataforma:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		platformLabel.setIcon(Icons.system(flatColor, ManagerFonts.BODY));
		platformLabel.setIconTextGap(20);

		platformValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		applicationTypeLabel = new CustomLabel("Tipo de aplicación:", ManagerFonts.BODY,
				Colors.COLOR_CHARCOAL_GRAY, Font.BOLD);
		applicationTypeLabel.setIcon(Icons.applicationType(flatColor, ManagerFonts.BODY));
		applicationTypeLabel.setIconTextGap(20);

		applicationTypeValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

		databaseLabel = new CustomLabel("Base de datos:", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY,
				Font.BOLD);
		databaseLabel.setIcon(Icons.database(flatColor, ManagerFonts.BODY));
		databaseLabel.setIconTextGap(24);

		databaseValue = new CustomLabel("", ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Font.PLAIN);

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
