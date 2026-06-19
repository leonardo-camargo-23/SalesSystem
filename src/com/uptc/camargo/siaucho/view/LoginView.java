package com.uptc.camargo.siaucho.view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;

import com.uptc.camargo.siaucho.presenter.LoginPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class LoginView extends JFrame {
    
    private LoginPresenter presenter;

    // Panel contenedor principal de toda la interfaz //
    private JPanel principalPanel;
    // TÍTULO //
    private CustomLabel titleLabel;
    // ETIQUETAS //
    private CustomLabel userLabel;
    private CustomLabel passwordLabel;
    // CAMPOS DE TEXTO //
    private CustomTextField userField;
    private JPasswordField passwordField;
    // BOTÓN //
    private CustomButton loginButton;

    public LoginView() {

        this.initFrame();

        // PANEL PRINCIPAL //

        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBackground(Colors.COLOR_OLIVE_GREEN);
        this.add(principalPanel);
        GridBagConstraints rules;

        titleLabel = new CustomLabel("Iniciar Sesion", ManagerFonts.TITLE, Colors.COLOR_WHITE, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.CENTER;
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        rules.insets = new Insets(0, 10, 50, 10);
        principalPanel.add(titleLabel, rules);
        
        // USUARIO //

        userLabel = new CustomLabel("Nombre:", ManagerFonts.BODY, Colors.COLOR_WHITE, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.NONE;
        rules.anchor = GridBagConstraints.WEST;
        rules.insets = new Insets(0, 10, 5, 10);
        principalPanel.add(userLabel, rules);
        
        userField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_BLACK, Colors.COLOR_WHITE, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.NONE;
        rules.anchor = GridBagConstraints.WEST;
        rules.insets = new Insets(0, 10, 30, 10);
        principalPanel.add(userField, rules);

        // CONTRASEÑA //

        passwordLabel = new CustomLabel("Password:", ManagerFonts.BODY, Colors.COLOR_WHITE, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.NONE;
        rules.anchor = GridBagConstraints.WEST;
        rules.insets = new Insets(0, 10, 5, 10);
        principalPanel.add(passwordLabel, rules);

        passwordField = new JPasswordField();
        passwordField.setBackground(Colors.COLOR_WHITE);
        passwordField.setForeground(Colors.COLOR_BLACK);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.NONE;
        rules.anchor = GridBagConstraints.WEST;
        rules.insets = new Insets(0, 10, 70, 10);
        principalPanel.add(passwordField, rules);

        // BOTÓN //

        loginButton = new CustomButton("Ingresar", ManagerFonts.TITLE, Colors.COLOR_WHITE,
                Colors.COLOR_GOLDEN_YELLOW, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 5;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.NONE;
        rules.anchor = GridBagConstraints.CENTER;
        rules.insets = new Insets(0, 10, 10, 10);
        principalPanel.add(loginButton, rules);
        
        // Ejecuta el proceso de inicio de sesión al presionar el botón
        loginButton.addActionListener(e -> {
            presenter.onClickLogin(
                    // Obtiene el nombre de usuario ingresado
                    userField.getText(),
                    // Convierte la contraseña de char[] a String para su validación
                    new String(passwordField.getPassword()));
        });

        userField.setBorder(BorderFactory.createEmptyBorder());
        passwordField.setBorder(BorderFactory.createEmptyBorder());
        
        userField.setPreferredSize(new Dimension(250, 35));
        passwordField.setPreferredSize(new Dimension(250, 35));
        loginButton.setPreferredSize(new Dimension(250, 45));
        
    }

    public void initFrame() {
        this.setSize(350, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Iniciar sesion");
        this.setResizable(false);
    }
    
    public void setPresenter(LoginPresenter presenter) {
        this.presenter = presenter;
    }
    
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
    }

}
