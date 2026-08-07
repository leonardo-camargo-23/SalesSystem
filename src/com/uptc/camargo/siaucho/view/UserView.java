package com.uptc.camargo.siaucho.view;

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

import com.uptc.camargo.siaucho.enums.UserRole;
import com.uptc.camargo.siaucho.enums.UserStatus;
import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.presenter.UserPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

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
	// Mensaje informativo sobre la contraseña
	private CustomLabel passwordInfoLabel;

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
	
    private Dimension fieldHeight = new Dimension(0, 44);

	public UserView() {

		// Inicializa la configuración general de la ventana.
		initWindow();

		// Crea los componentes correspondientes al nombre de usuario.
		initUserNameComponents();

		// Crea los componentes correspondientes a la contraseña.
		initPasswordComponents();

		// Crea los componentes correspondientes al rol.
		initRoleComponents();

		// Crea los componentes correspondientes al estado.
		initStatusComponents();

		// Crea el panel de acciones y sus botones.
		initActionButtons();

		// Registra todos los eventos de la ventana.
		initEvents();

	}

	/**
	 * Constructor utilizado para editar un usuario existente.
	 *
	 * Inicializa la ventana utilizando el constructor principal, carga la
	 * información del usuario seleccionado y configura la interfaz en modo edición.
	 *
	 * @param user usuario que será editado.
	 */
	public UserView(UserModel user) {
		this();

		// Carga la información del usuario.
		loadUserData(user);

		// Configura la vista en modo edición.
		configureEditMode();
	}

	/**
	 * Inicializa la configuración general de la ventana.
	 *
	 * Se encarga de establecer las propiedades básicas de la ventana, crear el
	 * panel principal y asignarlo como contenedor de todos los componentes del
	 * formulario.
	 */
	private void initWindow() {
		setTitle("Agregar usuario");
		setSize(400, 540);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setLocationRelativeTo(null);

		principalPanel = new JPanel(new GridBagLayout());
		principalPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

		add(principalPanel);
	}

	/**
	 * Crea los componentes correspondientes al nombre de usuario.
	 *
	 * Inicializa la etiqueta y el campo de texto donde se ingresará el nombre de
	 * usuario, además de agregarlos al panel principal utilizando GridBagLayout.
	 */
	private void initUserNameComponents() {
		GridBagConstraints rules;

		rules = new GridBagConstraints();
		userNameLabel = new CustomLabel("Nombre de usuario:", ManagerFonts.BODY, Font.BOLD);
		rules.gridx = 0;
		rules.gridy = 0;
		rules.gridwidth = 2;
		rules.gridheight = 1;
		rules.weighty = 0.1;
		rules.weightx = 0.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(0, 0, 0, 0);
		principalPanel.add(userNameLabel, rules);

		rules = new GridBagConstraints();
		userNameTextField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
	    userNameTextField.setPreferredSize(fieldHeight);
		rules.gridx = 0;
		rules.gridy = 1;
		rules.gridwidth = 2;
		rules.gridheight = 1;
		rules.weightx = 1.0;
		rules.weighty = 0.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(4, 0, 16, 0);
		principalPanel.add(userNameTextField, rules);
	}

	/**
	 * Crea los componentes correspondientes a la contraseña.
	 *
	 * Inicializa la etiqueta y el campo de contraseña donde se ingresará la clave
	 * del usuario, además de agregarlos al panel principal utilizando
	 * GridBagLayout.
	 */
	private void initPasswordComponents() {
		GridBagConstraints rules;

		rules = new GridBagConstraints();
		passwordLabel = new CustomLabel("Contraseña:", ManagerFonts.BODY, Font.BOLD);
		rules.gridx = 0;
		rules.gridy = 2;
		rules.gridwidth = 2;
		rules.gridheight = 1;
		rules.weighty = 0.1;
		rules.weightx = 0.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(0, 0, 0, 0);
		principalPanel.add(passwordLabel, rules);

		passwordField = new JPasswordField();
		passwordField.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));
		passwordField.setMargin(new Insets(5, 10, 5, 10));
		passwordField.setPreferredSize(fieldHeight);

		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 3;
		rules.gridwidth = 2;
		rules.gridheight = 1;
		rules.weightx = 1.0;
		rules.weighty = 0.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(4, 0, 4, 0);
		principalPanel.add(passwordField, rules);
		
		passwordInfoLabel = new CustomLabel("",
				ManagerFonts.CAPTION, Font.PLAIN);
		rules = new GridBagConstraints();
		rules.gridx = 0;
		rules.gridy = 4;
		rules.gridwidth = 2;
		rules.weightx = 1.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(0, 0, 16, 0);
		principalPanel.add(passwordInfoLabel, rules);
	}

	/**
	 * Crea los componentes correspondientes al rol del usuario.
	 *
	 * Inicializa la etiqueta y la lista desplegable que permite seleccionar el rol
	 * del usuario. Las opciones se cargan automáticamente a partir de los valores
	 * definidos en la enumeración {@code UserRole}.
	 */
	private void initRoleComponents() {
		GridBagConstraints rules;

		rules = new GridBagConstraints();
		userRoleLabel = new CustomLabel("Perfil:", ManagerFonts.BODY, Font.BOLD);
		rules.gridx = 0;
		rules.gridy = 5;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weighty = 0.1;
		rules.weightx = 0.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(0, 0, 4, 20);
		principalPanel.add(userRoleLabel, rules);

		userRoleCombo = new JComboBox<>();
		for (UserRole role : UserRole.values()) {
			userRoleCombo.addItem(role.getValue());
		}
		userRoleCombo.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
		userRoleCombo.setPreferredSize(fieldHeight);

		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 5;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weighty = 0.0;
		rules.weightx = 0.5;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(0, 0, 4, 0);
		principalPanel.add(userRoleCombo, rules);
	}

	/**
	 * Crea los componentes correspondientes al estado del usuario.
	 *
	 * Inicializa la etiqueta y la lista desplegable que permite seleccionar el
	 * estado del usuario. Las opciones se cargan automáticamente a partir de los
	 * valores definidos en la enumeración {@code UserStatus}.
	 */
	private void initStatusComponents() {
		GridBagConstraints rules;

		rules = new GridBagConstraints();
		userStatusLabel = new CustomLabel("Estado:", ManagerFonts.BODY, Font.BOLD);
		rules.gridx = 0;
		rules.gridy = 6;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weighty = 0.1;
		rules.weightx = 0.0;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.NONE;
		rules.insets = new Insets(16, 0, 4, 20);
		principalPanel.add(userStatusLabel, rules);

		userStatusCombo = new JComboBox<>();
		for (UserStatus status : UserStatus.values()) {
			userStatusCombo.addItem(status.getValue());
		}
		userStatusCombo.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
		userStatusCombo.setPreferredSize(fieldHeight);
		
		rules = new GridBagConstraints();
		rules.gridx = 1;
		rules.gridy = 6;
		rules.gridwidth = 1;
		rules.gridheight = 1;
		rules.weighty = 0.0;
		rules.weightx = 0.5;
		rules.anchor = GridBagConstraints.WEST;
		rules.fill = GridBagConstraints.HORIZONTAL;
		rules.insets = new Insets(16, 0, 4, 0);
		principalPanel.add(userStatusCombo, rules);
	}

	/**
	 * Crea el panel de acciones y sus botones.
	 *
	 * Inicializa los botones para guardar y cancelar la operación, configura su
	 * apariencia y los agrega al panel de acciones, el cual posteriormente se
	 * incorpora al formulario.
	 */
	private void initActionButtons() {
		GridBagConstraints rules = new GridBagConstraints();

		actionsPanel = new JPanel(new GridLayout(1, 0, 10, 0));

		rules.gridx = 0;
		rules.gridy = 7;
		rules.gridwidth = 2;
		rules.gridheight = 1;
		rules.weightx = 0.0;
		rules.weighty = 0.0;
		rules.fill = GridBagConstraints.BOTH;
		rules.insets = new Insets(24, 0, 0, 0);

		saveButton = new CustomButton("Guardar", ManagerFonts.BODY, Font.BOLD);
		saveButton.setIcon(Icons.save(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
		saveButton.setIconTextGap(10);

		cancelButton = new CustomButton("Cancelar", ManagerFonts.BODY, Font.BOLD);
		cancelButton.setIcon(Icons.cancel(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
		cancelButton.setIconTextGap(10);

		saveButton.setPreferredSize(new Dimension(150, 46));
		cancelButton.setPreferredSize(new Dimension(150, 46));

		actionsPanel.add(cancelButton);
		actionsPanel.add(saveButton);

		principalPanel.add(actionsPanel, rules);
	}

	/**
	 * Registra los eventos de los componentes del formulario.
	 *
	 * Asocia las acciones correspondientes a los botones del formulario. El botón
	 * Guardar crea o actualiza un usuario según el modo de la ventana, mientras que
	 * el botón Cancelar cierra el formulario.
	 */
	private void initEvents() {
		saveButton.addActionListener(e -> {
			if (editMode) {
				presenter.onClickEditUser(getUserName(), getPassword(), getRole(), getStatus());
			} else {
				presenter.onClickAddUser(getUserName(), getPassword(), getRole(), getStatus());
			}
		});
		cancelButton.addActionListener(e -> dispose());
	}

	/**
	 * Configura la ventana para trabajar en modo edición.
	 *
	 * Actualiza el título de la ventana, activa el modo edición y bloquea la
	 * modificación del nombre de usuario para conservar su identidad dentro del
	 * sistema.
	 */
	private void configureEditMode() {
		editMode = true;
		setTitle("Editar usuario");
		userNameTextField.setEditable(false);
		userNameTextField.setFocusable(false);
		passwordInfoLabel.setText("* Dejar vacía para conservar la contraseña.");
	}

	/**
	 * Carga la información de un usuario en el formulario.
	 *
	 * Este método se utiliza cuando la ventana se encuentra en modo edición. Los
	 * datos del usuario seleccionado se muestran en los componentes del formulario
	 * para que puedan ser modificados, excepto la contraseña, que por seguridad no
	 * se carga y deberá ingresarse nuevamente si se desea cambiar.
	 *
	 * @param user usuario cuyos datos serán cargados.
	 */
	private void loadUserData(UserModel user) {
		userNameTextField.setText(user.getUserName());
		passwordField.setText("");
		userRoleCombo.setSelectedItem(user.getRole());
		userStatusCombo.setSelectedItem(user.getStatus());
	}

	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message, "Información", JOptionPane.INFORMATION_MESSAGE);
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
