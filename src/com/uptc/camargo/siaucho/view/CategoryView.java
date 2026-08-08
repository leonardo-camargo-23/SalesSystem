package com.uptc.camargo.siaucho.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import com.uptc.camargo.siaucho.enums.CategoryStatus;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.presenter.CategoryPresenter;
import com.uptc.camargo.siaucho.utils.ColorUtils;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

public class CategoryView extends JFrame {

    private CategoryPresenter presenter;

    // Indica si la ventana está en modo edición o creación
    private boolean editMode;

    // PANEL PRINCIPAL //

    // Panel contenedor de todos los componentes de la ventana
    private JPanel principalPanel;

    // ETIQUETAS DEL FORMULARIO //

    // Etiqueta para el identificador de la categoría
    private CustomLabel categoryIdLabel;
    // Etiqueta para el nombre de la categoría
    private CustomLabel categoryNameLabel;
    // Etiqueta para la descripción de la categoría
    private CustomLabel categoryDescriptionLabel;
    // Etiqueta para el color asociado a la categoría
    private CustomLabel categoryColorLabel;
    // Etiqueta para el estado de la categoría
    private CustomLabel categoryStatusLabel;

    // CAMPOS DE TEXTO //

    // Campo para ingresar el identificador de la categoría
    private CustomTextField categoryIdTextField;
    // Campo para ingresar el nombre de la categoría
    private CustomTextField categoryNameTextField;

    // ÁREA DE DESCRIPCIÓN //

    // Área de texto para ingresar una descripción detallada
    private JTextArea categoryDescriptionArea;

    // COMPONENTES DE SELECCIÓN //

    // Lista desplegable para seleccionar el estado de la categoría
    private JComboBox<String> categoryStatusCombo;

    // SELECCIÓN DE COLOR //

    // Botón utilizado para abrir el selector de colores
    private CustomButton colorButton;
    // Color actualmente seleccionado para la categoría
    private Color selectedColor = Color.WHITE;

    // ACCIONES DEL FORMULARIO //

    // Panel que contiene los botones de acción
    private JPanel actionsPanel;
    // Botón para guardar los datos de la categoría
    private CustomButton saveButton;
    // Botón para cancelar la operación y cerrar el formulario
    private CustomButton cancelButton;

    /**
     * Crea la ventana para registrar o editar una categoría.
     *
     * El constructor únicamente coordina la inicialización de la interfaz,
     * delegando la creación de cada sección del formulario en métodos
     * independientes para mantener el código organizado y facilitar su
     * mantenimiento.
     */
    public CategoryView() {

        // Inicializa la configuración general de la ventana.
        initWindow();

        // Crea los componentes correspondientes al identificador.
        initIdComponents();

        // Crea los componentes correspondientes al nombre.
        initNameComponents();

        // Crea los componentes correspondientes a la descripción.
        initDescriptionComponents();

        // Crea los componentes relacionados con el color.
        initColorComponents();

        // Crea los componentes relacionados con el estado.
        initStatusComponents();

        // Crea el panel de acciones y sus botones.
        initActionButtons();

        // Registra todos los eventos de la ventana.
        initEvents();
    }

    /**
     * Inicializa la configuración general de la ventana.
     *
     * Este método crea el panel principal de la vista, establece el administrador
     * de diseño que se utilizará y agrega el panel al contenido de la ventana.
     */
    private void initWindow() {

        // Configura las propiedades básicas de la ventana.
        initVentana();

        // Crea el panel principal utilizando GridBagLayout para
        // organizar todos los componentes del formulario.
        principalPanel = new JPanel(new GridBagLayout());

        // Agrega un margen interno para evitar que los componentes
        // queden pegados a los bordes de la ventana.
        principalPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

        // Agrega el panel principal a la ventana.
        add(principalPanel);
    }

    /**
     * Inicializa los componentes correspondientes al identificador de la categoría.
     *
     * Se crea la etiqueta que identifica el campo y el cuadro de texto donde se
     * mostrará el identificador de la categoría.
     */
    private void initIdComponents() {

        GridBagConstraints rules;

        // ---------- ETIQUETA ----------

        rules = new GridBagConstraints();

        categoryIdLabel = new CustomLabel("Id:", ManagerFonts.BODY, Font.BOLD);

        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 16, 8);

        principalPanel.add(categoryIdLabel, rules);

        // ---------- CAMPO DE TEXTO ----------

        rules = new GridBagConstraints();

        categoryIdTextField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        // Altura fija, igual a la de los botones, para que no se vea más alto que ellos
        categoryIdTextField.setPreferredSize(new Dimension(0, 44));

        rules.gridx = 1;
        rules.gridy = 0;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 0.0;
        // Solo se estira en ancho, respeta la altura fija (44px)
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 0, 16, 0);

        principalPanel.add(categoryIdTextField, rules);
    }

    /**
     * Inicializa los componentes correspondientes al nombre de la categoría.
     *
     * Se crea la etiqueta descriptiva y el campo de texto donde el usuario
     * ingresará el nombre de la categoría.
     */
    private void initNameComponents() {

        GridBagConstraints rules;

        // ---------- ETIQUETA ----------

        rules = new GridBagConstraints();

        categoryNameLabel = new CustomLabel("Nombre:", ManagerFonts.BODY, Font.BOLD);

        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 16, 8);

        principalPanel.add(categoryNameLabel, rules);

        // ---------- CAMPO DE TEXTO ----------

        rules = new GridBagConstraints();

        categoryNameTextField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        // Altura fija, igual a la de los botones
        categoryNameTextField.setPreferredSize(new Dimension(0, 44));

        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 0, 16, 0);

        principalPanel.add(categoryNameTextField, rules);
    }

    /**
     * Inicializa los componentes correspondientes a la descripción de la categoría.
     *
     * Se crea la etiqueta descriptiva y el área de texto donde el usuario puede
     * ingresar información adicional sobre la categoría.
     *
     * A diferencia de los demás campos, este SÍ debe crecer para aprovechar el
     * espacio disponible, ya que es contenido de longitud variable.
     */
    private void initDescriptionComponents() {

        GridBagConstraints rules;

        // ---------- ETIQUETA ----------

        rules = new GridBagConstraints();

        categoryDescriptionLabel = new CustomLabel("Descripción:", ManagerFonts.BODY, Font.BOLD);

        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 0, 8);

        principalPanel.add(categoryDescriptionLabel, rules);

        // ---------- ÁREA DE TEXTO ----------

        categoryDescriptionArea = new JTextArea(4, 15);

        // Padding interno: separa el texto del borde del campo
        categoryDescriptionArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        categoryDescriptionArea.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.CAPTION_LARGE));
        categoryDescriptionArea.setLineWrap(true);
        categoryDescriptionArea.setWrapStyleWord(true);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 3;
        rules.gridheight = 3;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(4, 0, 16, 0); // 4 arriba (separación del label), 16 abajo (separación de sección)

        principalPanel.add(categoryDescriptionArea, rules);
     
    }

    /**
     * Inicializa los componentes correspondientes al color de la categoría.
     *
     * Se crea la etiqueta descriptiva y el botón utilizado para visualizar el color
     * seleccionado.
     */
    private void initColorComponents() {

        GridBagConstraints rules;

        // ---------- ETIQUETA ----------

        rules = new GridBagConstraints();

        categoryColorLabel = new CustomLabel("Color:", ManagerFonts.BODY, Font.BOLD);

        rules.gridx = 0;
        rules.gridy = 6;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 16, 8);

        principalPanel.add(categoryColorLabel, rules);

        // ---------- BOTÓN DE COLOR ----------

        rules = new GridBagConstraints();

        colorButton = new CustomButton("#FFFFFF", 15, Font.BOLD);
        // Mismo alto que el resto de botones del formulario
        colorButton.setPreferredSize(new Dimension(200, 44));

        rules.gridx = 1;
        rules.gridy = 6;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        // Es un botón: respeta su propio tamaño, no se estira como un campo
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 16, 0);

        principalPanel.add(colorButton, rules);
    }

    /**
     * Inicializa los componentes correspondientes al estado de la categoría.
     *
     * Se crea la etiqueta descriptiva y la lista desplegable que permite
     * seleccionar el estado de la categoría.
     */
    private void initStatusComponents() {

        GridBagConstraints rules;

        // ---------- ETIQUETA ----------

        rules = new GridBagConstraints();

        categoryStatusLabel = new CustomLabel("Estado:", ManagerFonts.BODY, Font.BOLD);

        rules.gridx = 0;
        rules.gridy = 7;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 16, 8);

        principalPanel.add(categoryStatusLabel, rules);

        // ---------- LISTA DESPLEGABLE ----------

        rules = new GridBagConstraints();

        String[] statusOptions = { CategoryStatus.ACTIVE.getValue(), CategoryStatus.INACTIVE.getValue() };

        categoryStatusCombo = new JComboBox<>(statusOptions);

        // Configura la fuente utilizada por la lista desplegable.
        categoryStatusCombo.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        // Mismo alto que los botones del formulario, en vez de dejar que crezca
        categoryStatusCombo.setPreferredSize(new Dimension(200, 44));

        rules.gridx = 1;
        rules.gridy = 7;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        // Ya tiene tamaño fijo definido arriba; no necesita estirarse
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(0, 0, 16, 0);

        principalPanel.add(categoryStatusCombo, rules);
    }

    /**
     * Inicializa el panel de acciones del formulario.
     *
     * Este panel contiene los botones utilizados para guardar la información de la
     * categoría o cancelar la operación.
     */
    private void initActionButtons() {

        GridBagConstraints rules = new GridBagConstraints();

        // ---------- PANEL DE ACCIONES ----------

        actionsPanel = new JPanel();
        actionsPanel.setLayout(new GridLayout(1, 2, 10, 0));

        rules.gridx = 0;
        rules.gridy = 8;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(24, 0, 0, 0);

        // ---------- BOTÓN GUARDAR ----------

        saveButton = new CustomButton("Guardar", ManagerFonts.BODY, Font.BOLD);

        saveButton.setIcon(Icons.save(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));

        saveButton.setIconTextGap(10);

        // ---------- BOTÓN CANCELAR ----------

        cancelButton = new CustomButton("Cancelar", ManagerFonts.BODY, Font.BOLD);

        cancelButton.setIcon(Icons.cancel(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));

        cancelButton.setIconTextGap(10);

        // ---------- TAMAÑO DE LOS BOTONES ----------
        // Mismo alto (44) que los campos y combos del formulario

        saveButton.setPreferredSize(new Dimension(200, 44));
        cancelButton.setPreferredSize(new Dimension(200, 44));

        // ---------- AGREGAR BOTONES AL PANEL ----------

        actionsPanel.add(cancelButton);
        actionsPanel.add(saveButton);

        // ---------- AGREGAR PANEL A LA VENTANA ----------

        principalPanel.add(actionsPanel, rules);
    }

	/**
	 * Registra todos los eventos de los componentes de la ventana.
	 *
	 * Este método centraliza la asignación de los ActionListener, manteniendo
	 * separada la creación de los componentes de su comportamiento.
	 */
	private void initEvents() {
		// Evento para seleccionar el color de la categoría.
		colorButton.addActionListener(e -> chooseColor());
		// Evento para guardar la categoría.
		saveButton.addActionListener(e -> saveCategory());
		// Evento para cerrar la ventana sin guardar cambios.
		cancelButton.addActionListener(e -> dispose());
	}

	/**
	 * Abre el selector de colores y actualiza el botón con el color seleccionado
	 * por el usuario.
	 *
	 * Si el usuario cancela la selección, el color actual permanece sin cambios.
	 */
	private void chooseColor() {
		Color color = JColorChooser.showDialog(this, "Selecciona el color de la categoría", selectedColor);
		if (color != null) {
			// Actualiza el color seleccionado.
			selectedColor = color;
			// Cambia el color de fondo del botón.
			colorButton.setBackground(color);
			// Muestra el código hexadecimal del color.
			colorButton.setText(ColorUtils.toHex(color));
		}
	}
    
	/**
	 * Procesa el formulario de la categoría.
	 *
	 * Dependiendo del modo de la ventana, se crea una nueva categoría o se
	 * actualiza una existente.
	 */
    private void saveCategory() {
        if (editMode) {
            presenter.onClickEditCategory(
                    getCategoryId(),
                    getCategoryName(),
                    getCategoryDescription(),
                    selectedColor,
                    getCategoryStatus());
        } else {
            presenter.onClickAddCategory(
                    getCategoryName(),
                    getCategoryDescription(),
                    selectedColor,
                    getCategoryStatus());
        }
    }

	/**
	 * Configura las propiedades básicas de la ventana.
	 *
	 * Se encarga de establecer: - Título de la ventana - Tamaño inicial -
	 * Comportamiento al cerrarse - Posición en pantalla - Restricción de
	 * redimensionamiento
	 */
	public void initVentana() {
		// Título mostrado en la barra de la ventana
		setTitle("Agregar categoría");
		// Tamaño de la ventana (ancho x alto)
		setSize(480, 600);
		// Al cerrar la ventana solo se destruye esta instancia
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		// Impide que el usuario cambie el tamaño de la ventana
		this.setResizable(false);
		// Centra la ventana en la pantalla
		setLocationRelativeTo(null);
	}

	/**
	 * Constructor utilizado para editar una categoría existente. Inicializa la
	 * ventana con la configuración básica, carga los datos de la categoría
	 * seleccionada y adapta la interfaz al modo edición.
	 *
	 * @param category categoría que será editada
	 */
	public CategoryView(CategoryModel category) {
		// Ejecuta la configuración y construcción inicial
		// definida en el constructor principal
		this();
		// Cambiar título de la ventana
		setTitle("Editar categoría");
		// Cargar los datos de la categoría en el formulario
		loadCategoryData(category);
		// Cambiar texto del botón guardar
		saveButton.setText("Actualizar");
		// Activar modo edición
		this.editMode = true;
		// Al cerrar la ventana se libera únicamente esta instancia
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}

	/**
	 * Carga la información de una categoría en el formulario.
	 *
	 * Este método se utiliza cuando la ventana está en modo edición. Los datos de
	 * la categoría seleccionada se muestran en los diferentes componentes del
	 * formulario para que el usuario pueda modificarlos.
	 *
	 * @param category categoría cuyos datos serán cargados
	 */
	private void loadCategoryData(CategoryModel category) {

		// CARGAR DATOS BÁSICOS //

		categoryIdTextField.setText(String.valueOf(category.getId()));
		categoryNameTextField.setText(category.getName());
		categoryDescriptionArea.setText(category.getDescription());
		categoryStatusCombo.setSelectedItem(category.getStatus());

		// CARGAR COLOR DE LA CATEGORÍA //

		selectedColor = category.getColor();
		colorButton.setBackground(selectedColor);
		colorButton.setText(ColorUtils.toHex(selectedColor));

		// BLOQUEAR CAMPO ID //

		categoryIdTextField.setEditable(false);
		categoryIdTextField.setFocusable(false);

		// RESTRICCIONES PARA LA CATEGORÍA GENERAL //

		if ((category.isGeneralCategory())) {

			// El nombre no debe modificarse
			categoryNameTextField.setEditable(false);
			categoryNameTextField.setFocusable(false);

			// El estado no debe modificarse
			categoryStatusCombo.setEnabled(false);

			// Mensaje informativo opcional
			categoryStatusCombo.setToolTipText("La categoría general no puede desactivarse");
		}
	}

	public void setPresenter(CategoryPresenter presenter) {
		this.presenter = presenter;
	}

	public void showMessage(String message) {
		JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
	}

	/**
	 * Obtiene el ID ingresado
	 */
	public String getCategoryId() {
		return categoryIdTextField.getText();
	}

	/**
	 * Obtiene el nombre
	 */
	public String getCategoryName() {
		return categoryNameTextField.getText();
	}

	/**
	 * Obtiene la descripción
	 */
	public String getCategoryDescription() {
		return categoryDescriptionArea.getText();
	}

	/**
	 * Obtiene el color seleccionado
	 */
	public Color getSelectedColor() {
		return selectedColor;
	}

	/**
	 * Obtiene el estado seleccionado
	 */
	public String getCategoryStatus() {
		return categoryStatusCombo.getSelectedItem().toString();
	}

	public CustomButton getSaveButton() {
		return saveButton;
	}

	/**
	 * actualiza el identificador mostrado en el formulario y bloquea su edición
	 * porque es generado automáticamente por el sistema
	 *
	 * @param id identificador de la categoría
	 */
	public void setCategoryId(int id) {
		categoryIdTextField.setText(String.valueOf(id));
		// El ID no debe modificarse
		categoryIdTextField.setEditable(false);
		// Evitar foco
		categoryIdTextField.setFocusable(false);
	}

	/**
	 * Limpia el campo de ID cuando se crea una nueva categoría. El valor será
	 * generado automáticamente por SQLite.
	 */
	public void clearCategoryId() {
		categoryIdTextField.setText("Automático");
		categoryIdTextField.setEditable(false);
		categoryIdTextField.setFocusable(false);
	}

}
