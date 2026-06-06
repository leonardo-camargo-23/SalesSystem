package com.uptc.camargo.siaucho.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;

import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.presenter.UserPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class UserView extends JFrame {
    
    private UserPresenter presenter;

    // Indica si la ventana está en modo edición o creación
    private boolean editMode;

    // PANEL PRINCIPAL //

    // Panel contenedor de todos los componentes de la ventana
    private JPanel principalPanel;

    // ETIQUETAS DEL FORMULARIO //

    // Etiqueta para el nombre del usuario
    private CustomLabel userNameLabel;
    // Campo para ingresar el nombre del usuario
    private CustomTextField userNameTextField;

    // Etiqueta para la contraseña del usuario
    private CustomLabel passwordLabel;
    // Campo para ingresar la contraseña del usuario
    private JPasswordField passwordField;

    // Etiqueta para el estado del usuario
    private CustomLabel userStatusLabel;
    // Lista desplegable para seleccionar el estado del usuario
    private JComboBox<String> userStatusCombo;

    // Etiqueta para el rol del usuario
    private CustomLabel userRoleLabel;
    // Lista desplegable para seleccionar el rol del usuario
    private JComboBox<String> userRoleCombo;

    // ACCIONES DEL FORMULARIO //

    // Panel que contiene los botones de acción
    private JPanel actionsPanel;
    // Botón para guardar los datos de la categoría
    private CustomButton saveButton;
    // Botón para cancelar la operación y cerrar el formulario
    private CustomButton cancelButton;

    public UserView() {
        
        // Configuración básica de la ventana
        initVentana();
        // Panel principal con GridBagLayout
        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        principalPanel.setBackground(Colors.COLOR_CREAM);
        this.add(principalPanel);
        GridBagConstraints rules;

        // ----Nombre---- //
        
        rules = new GridBagConstraints();
        userNameLabel = new CustomLabel("Nombre de usuario:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 10, 0, 10);
        principalPanel.add(userNameLabel, rules);
        
        rules = new GridBagConstraints();
        userNameTextField = new CustomTextField(ManagerFonts.BODY,Colors.COLOR_BLACK,Colors.COLOR_WHITE,Font.PLAIN);
        userNameTextField.setPreferredSize(new Dimension(280, 35));
        userNameTextField.setMinimumSize(new Dimension(280, 35));
        userNameTextField.setMaximumSize(new Dimension(280, 35));
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(10, 10, 10, 10);
        principalPanel.add(userNameTextField, rules);
        
        // ----Contraseña---- //
        
        rules = new GridBagConstraints();
        passwordLabel = new CustomLabel("Password:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 10, 0, 10);
        principalPanel.add(passwordLabel, rules);
        
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(280, 35));
        passwordField.setMinimumSize(new Dimension(280, 35));
        passwordField.setMaximumSize(new Dimension(280, 35));
        passwordField.setBackground(Colors.COLOR_WHITE);
        passwordField.setForeground(Colors.COLOR_BLACK);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.WEST;
        rules.insets = new Insets(10, 10, 40, 10);
        principalPanel.add(passwordField, rules);
        
        // ----Perfil---- //
        
        rules = new GridBagConstraints();
        userRoleLabel = new CustomLabel("Perfil:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(10, 10, 5, 0);
        principalPanel.add(userRoleLabel, rules);
        
        rules = new GridBagConstraints();
        String[] roleOptions = {"Administracion", "Ventas"};
        userRoleCombo = new JComboBox<>(roleOptions);
        userRoleCombo.setFont(
            ManagerFonts.build(Font.BOLD,ManagerFonts.BODY)
        );
        userRoleCombo.setForeground(Colors.COLOR_BLACK);
        userRoleCombo.setBackground(Colors.COLOR_WHITE);
        
        userRoleCombo.setPreferredSize(new Dimension(180, 40));
        userRoleCombo.setMinimumSize(new Dimension(180, 40));
        userRoleCombo.setMaximumSize(new Dimension(180, 40));
        
        rules.gridx = 0;
        rules.gridy = 5;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 10, 10, 10);
        principalPanel.add(userRoleCombo, rules);
              
        // ----ESTADO---- //
        
        rules = new GridBagConstraints();
        userStatusLabel = new CustomLabel("Estado:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 1;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(10, 10, 5, 10);
        principalPanel.add(userStatusLabel, rules);
        
        rules = new GridBagConstraints();
        String[] statusOptions = {"Activo", "Inactivo"};
        userStatusCombo = new JComboBox<>(statusOptions);
        userStatusCombo.setFont(
            ManagerFonts.build(Font.BOLD,ManagerFonts.BODY)
        );
        userStatusCombo.setForeground(Colors.COLOR_BLACK);
        userStatusCombo.setBackground(Colors.COLOR_WHITE);
        
        userStatusCombo.setPreferredSize(new Dimension(130, 40));
        userStatusCombo.setMinimumSize(new Dimension(130, 40));
        userStatusCombo.setMaximumSize(new Dimension(130, 40));
        
        rules.gridx = 1;
        rules.gridy = 5;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 10, 10, 10);
        principalPanel.add(userStatusCombo, rules);

         // Panel botones (Procesar y salir) //
        
         rules = new GridBagConstraints();
         this.actionsPanel = new JPanel();
         this.actionsPanel.setLayout(new GridLayout(1, 2, 10, 0));
         rules.gridx = 0;
         rules.gridy = 8;
         rules.gridwidth = 2;
         rules.gridheight = 1;
         rules.weightx = 0.0;
         rules.weighty = 0.0;
         rules.fill = GridBagConstraints.BOTH;
         rules.insets = new Insets(70, 10, 10, 10);
         
         saveButton = new CustomButton(
                 "💾  Guardar",
                 ManagerFonts.BODY,
                 Colors.COLOR_WHITE,
                 Colors.COLOR_OLIVE_GREEN,
                 Font.BOLD
             );
         cancelButton = new CustomButton( 
               "✖  Cancelar",
               ManagerFonts.BODY,
               Colors.COLOR_WHITE,
               Colors.COLOR_CHARCOAL_GRAY,
               Font.BOLD
          );
         
         this.saveButton.addActionListener(e -> {
             if (editMode) {
                 presenter.onClickEditUser(
                     getUserName(),
                     getPassword(),
                     getRole(),
                     getStatus()
                 );
             } else {
                 presenter.onClickAddUser(
                     getUserName(),
                     getPassword(),
                     getRole(),
                     getStatus()
                 );
             }
         });
         
         this.cancelButton.addActionListener(e -> {
             this.dispose();
         });
         
         this.actionsPanel.setBackground(Colors.COLOR_CREAM);
         this.actionsPanel.add(cancelButton);
         this.actionsPanel.add(saveButton);
         principalPanel.add(actionsPanel, rules);

    }

    /**
     * Configura las propiedades básicas de la ventana.
     *
     * Se encarga de establecer:
     * - Título de la ventana
     * - Tamaño inicial
     * - Comportamiento al cerrarse
     * - Posición en pantalla
     * - Restricción de redimensionamiento
     */
    public void initVentana() {
        // Título mostrado en la barra de la ventana
        setTitle("Agregar Usuario");
        // Tamaño de la ventana (ancho x alto)
        setSize(450, 550);
        // Al cerrar la ventana solo se destruye esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Impide que el usuario cambie el tamaño de la ventana
        this.setResizable(false);
        // Centra la ventana en la pantalla
        setLocationRelativeTo(null);
    }

    /**
     * Constructor utilizado para editar un usuario existente.
     * Inicializa la ventana con la configuración básica,
     * carga los datos del usuario seleccionada y adapta
     * la interfaz al modo edición.
     *
     * @param user usuario que será editado
     */
    public UserView(UserModel user) {
        // Ejecuta la configuración y construcción inicial
        // definida en el constructor principal
        this();
        // Cambiar título de la ventana
        setTitle("Editar Usuario");
        // Cargar los datos del usuario en el formulario
        loadUserData(user);
        // Cambiar texto del botón guardar
        saveButton.setText("✎  Actualizar");
        // Activar modo edición
        this.editMode = true;
        // Al cerrar la ventana se libera únicamente esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    /**
     * Carga la información de un usuario en el formulario.
     *
     * Este método se utiliza cuando la ventana está en modo edición.
     * Los datos del usuario seleccionado se muestran en los
     * componentes del formulario para que puedan ser modificados.
     *
     * @param user usuario cuyos datos serán cargados
     */
    private void loadUserData(UserModel user) {

        // CARGAR DATOS BÁSICOS //

        // Mostrar el nombre de usuario (NO editable en edición)
        userNameTextField.setText(user.getUserName());

        // Mostrar la contraseña
        passwordField.setText(user.getPassword());

        // Seleccionar el rol del usuario
        userRoleCombo.setSelectedItem(user.getRole());

        // Seleccionar el estado del usuario
        userStatusCombo.setSelectedItem(user.getStatus());

        // BLOQUEAR USERNAME EN EDICIÓN //

        // El username no debe modificarse
        userNameTextField.setEditable(false);

        // Cambiar apariencia para indicar bloqueo
        userNameTextField.setBackground(new Color(230, 230, 230));
        userNameTextField.setForeground(Color.DARK_GRAY);

        // Evitar foco
        userNameTextField.setFocusable(false);
    }
    
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public String getUserName() {
        return userNameTextField.getText();
    }

    public void setUserName(String userName) {
        this.userNameTextField.setText(userName);
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void setPassword(String password) {
        this.passwordField.setText(password);
    }

    public String getRole() {
        return (String) userRoleCombo.getSelectedItem();
    }

    public void setRole(String role) {
        this.userRoleCombo.setSelectedItem(role);
    }

    public String getStatus() {
        return (String) userStatusCombo.getSelectedItem();
    }

    public void setStatus(String status) {
        this.userStatusCombo.setSelectedItem(status);
    }

    public void setPresenter(UserPresenter presenter) {
        this.presenter = presenter;
    }   

}
