package com.uptc.camargo.siaucho.view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;

import com.uptc.camargo.siaucho.presenter.LoginPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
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

		// Inicializa la configuración general de la ventana.
		initWindow();

		// Crea los componentes correspondientes al título.
		initTitleComponents();

		// Crea los componentes correspondientes al usuario.
		initUserComponents();

		// Crea los componentes correspondientes a la contraseña.
		initPasswordComponents();

		// Crea el botón para iniciar sesión.
		initLoginButton();

		// Registra todos los eventos de la ventana.
		initEvents();
		
		userField.requestFocusInWindow();
		
		getRootPane().setDefaultButton(loginButton);
	}

	/**
	 * Inicializa la configuración general de la ventana.
	 *
	 * Se encarga de establecer las propiedades básicas de la ventana, crear el
	 * panel principal y asignarlo como contenedor de todos los componentes del
	 * formulario.
	 */
	private void initWindow() {

		setTitle("Iniciar sesión");
		setSize(400, 550);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);

		principalPanel = new JPanel(new GridBagLayout());

		add(principalPanel);
	}

	/**
	 * Crea los componentes correspondientes al título.
	 *
	 * Inicializa la etiqueta principal del formulario y la agrega al panel
	 * principal. Esta etiqueta indica al usuario que se encuentra en la ventana de
	 * inicio de sesión.
	 */
	private void initTitleComponents() {

		GridBagConstraints rules = new GridBagConstraints();

		titleLabel = new CustomLabel("Iniciar Sesión", ManagerFonts.TITLE, Font.BOLD);
		titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

		rules.gridx = 0;
		rules.gridy = 0;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.anchor = GridBagConstraints.CENTER;
		rules.insets = new Insets(0, 10, 80, 10);

		principalPanel.add(titleLabel, rules);
	}

	/**
	 * Crea los componentes correspondientes al usuario.
	 *
	 * Inicializa la etiqueta y el campo de texto donde el usuario ingresará su
	 * nombre de usuario, y los agrega al panel principal utilizando GridBagLayout.
	 */
	private void initUserComponents() {

		GridBagConstraints rules;

		// ETIQUETA //

		userLabel = new CustomLabel("Nombre:", ManagerFonts.BODY, Font.BOLD);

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

		// CAMPO DE TEXTO //

		userField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
		userField.setPreferredSize(new Dimension(250, 45));

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 2;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.anchor = GridBagConstraints.WEST;
		rules.insets = new Insets(0, 10, 30, 10);

		principalPanel.add(userField, rules);
	}

	/**
	 * Crea los componentes correspondientes a la contraseña.
	 *
	 * Inicializa la etiqueta y el campo de contraseña donde el usuario ingresará su
	 * clave de acceso, y los agrega al panel principal utilizando GridBagLayout.
	 */
	private void initPasswordComponents() {

		GridBagConstraints rules;

		// ETIQUETA //

		passwordLabel = new CustomLabel("Contraseña:", ManagerFonts.BODY, Font.BOLD);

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

		// CAMPO DE CONTRASEÑA //

		passwordField = new JPasswordField();
		passwordField.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));
		passwordField.setMargin(new Insets(5, 10, 5, 10));
		passwordField.setPreferredSize(new Dimension(250, 45));

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 4;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.anchor = GridBagConstraints.WEST;
		rules.insets = new Insets(0, 10, 80, 10);

		principalPanel.add(passwordField, rules);
	}

	/**
	 * Crea el botón para iniciar sesión.
	 *
	 * Inicializa el botón utilizado para autenticar al usuario, configura su tamaño
	 * y lo agrega al panel principal utilizando GridBagLayout.
	 */
	private void initLoginButton() {

		GridBagConstraints rules = new GridBagConstraints();

		loginButton = new CustomButton("Ingresar", ManagerFonts.SUBTITLE, Font.BOLD);
		loginButton.setPreferredSize(new Dimension(250, 45));

		rules.gridx = 0;
		rules.gridy = 5;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weightx = 0.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.anchor = GridBagConstraints.CENTER;
		rules.insets = new Insets(0, 10, 10, 10);

		principalPanel.add(loginButton, rules);
	}

	/**
	 * Registra los eventos de los componentes de la ventana.
	 *
	 * Permite iniciar sesión tanto al presionar el botón "Ingresar" como al
	 * presionar la tecla Enter desde cualquiera de los campos del formulario.
	 */
	private void initEvents() {
		loginButton.addActionListener(e -> {
			if (presenter != null) {
				presenter.onClickLogin();
			}
		});
	}

	/**
	 * Obtiene el nombre de usuario ingresado.
	 *
	 * @return nombre de usuario.
	 */
	public String getUserName() {
		return userField.getText().trim();
	}

	/**
	 * Obtiene la contraseña ingresada.
	 *
	 * @return contraseña.
	 */
	public String getPassword() {
		return new String(passwordField.getPassword());
	}

	/**
	 * Asigna el presenter encargado de la lógica de la ventana.
	 *
	 * @param presenter presenter del inicio de sesión.
	 */
	public void setPresenter(LoginPresenter presenter) {
		this.presenter = presenter;
	}

	/**
	 * Muestra un mensaje informativo al usuario.
	 *
	 * @param message mensaje que será mostrado.
	 */
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message, "Inicio de sesión", JOptionPane.INFORMATION_MESSAGE);
	}

}
