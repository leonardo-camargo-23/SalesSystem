package com.uptc.camargo.siaucho.view;

import java.awt.Color;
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

import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.presenter.CategoryPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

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

    public CategoryView() {
        
        // Configuración básica de la ventana
        initVentana();
        // Panel principal con GridBagLayout
        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        principalPanel.setBackground(Colors.COLOR_CREAM);
        this.add(principalPanel);
        GridBagConstraints rules;

        // ----ID---- //
        rules = new GridBagConstraints();
        categoryIdLabel = new CustomLabel("Id:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.1;
        rules.weightx = 0.0;
        //rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 5, 10, 0);
        principalPanel.add(categoryIdLabel, rules);
        
        rules = new GridBagConstraints();
        categoryIdTextField = new CustomTextField(ManagerFonts.BODY,Colors.COLOR_BLACK,Colors.COLOR_WHITE,Font.PLAIN);
        rules.gridx = 1;
        rules.gridy = 0;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(10, 0, 10, 5);
        principalPanel.add(categoryIdTextField, rules);
        
        // ----NOMBRE---- //
        rules = new GridBagConstraints();
        categoryNameLabel = new CustomLabel("Nombre:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.1;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 0);
        principalPanel.add(categoryNameLabel, rules);
        
        rules = new GridBagConstraints();
        categoryNameTextField = new CustomTextField(ManagerFonts.BODY,Colors.COLOR_BLACK,Colors.COLOR_WHITE,Font.PLAIN);
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 0, 10, 5);
        principalPanel.add(categoryNameTextField, rules);

        // ----DESCRIPCION---- //
        rules = new GridBagConstraints();
        categoryDescriptionLabel = new CustomLabel("Descripcion:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.2;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 0, 5);
        principalPanel.add(categoryDescriptionLabel, rules);
        
        // ÁREA DE DESCRIPCIÓN //

        // Área de texto donde el usuario puede ingresar una descripción detallada de la categoría
        categoryDescriptionArea = new JTextArea(4, 15);
        // Fuente utilizada en el área de descripción
        categoryDescriptionArea.setFont(
                ManagerFonts.build(
                        Font.BOLD,
                        ManagerFonts.BODY
                        )
        );
        // Color del texto
        categoryDescriptionArea.setForeground(
                Colors.COLOR_BLACK
        );
        // Color de fondo del componente
        categoryDescriptionArea.setBackground(
                Colors.COLOR_WHITE
        );
        // Borde simple alrededor del área de texto
        categoryDescriptionArea.setBorder(
                BorderFactory.createLineBorder(
                        Colors.COLOR_CHARCOAL_GRAY
                )
        );
        // Permite que el texto pase automáticamente a la siguiente línea
        // cuando alcanza el límite horizontal del componente
        categoryDescriptionArea.setLineWrap(true);
        // Evita cortar palabras a la mitad al realizar el salto de línea
        categoryDescriptionArea.setWrapStyleWord(true);
        
        // GridBagConstraints
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 3;
        rules.gridheight = 3;
        rules.weightx = 1.0;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 5, 15, 5);
        principalPanel.add(categoryDescriptionArea, rules);
   
        // ----COLOR---- //
        rules = new GridBagConstraints();
        categoryColorLabel = new CustomLabel("Color:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 6;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.5;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 0);
        principalPanel.add(categoryColorLabel, rules);
        
        rules = new GridBagConstraints();
        colorButton = new CustomButton("#FFFFFF", 15, Colors.COLOR_BLACK, Colors.COLOR_WHITE, Font.BOLD);
        colorButton.addActionListener(e -> {
            Color color = JColorChooser.showDialog(null, "Selecciona el color de la categoría", selectedColor);
            if (color != null) {
                selectedColor = color;
                // Cambia fondo
                colorButton.setBackground(color);
                // Convertir a HEX
                String hex = String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
                // Mostrar HEX en el botón
                colorButton.setText(hex);
            }
        });
            
        rules.anchor = GridBagConstraints.WEST;
        rules.gridx = 1;
        rules.gridy = 6;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 0, 10, 150);
        principalPanel.add(colorButton, rules);
              
        // ----ESTADO---- //
        rules = new GridBagConstraints();
        categoryStatusLabel = new CustomLabel("Estado:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 7;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.5;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 0);
        principalPanel.add(categoryStatusLabel, rules);
        
        rules = new GridBagConstraints();
        String[] statusOptions = {"Activa", "Inactiva"};
        categoryStatusCombo = new JComboBox<>(statusOptions);
        categoryStatusCombo.setFont(
            ManagerFonts.build(Font.BOLD,ManagerFonts.BODY)
        );
        categoryStatusCombo.setForeground(Colors.COLOR_BLACK);
        categoryStatusCombo.setBackground(Colors.COLOR_WHITE);
        
        rules.gridx = 1;
        rules.gridy = 7;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.3;
        rules.weightx = 0.5;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 0, 10, 150);
        principalPanel.add(categoryStatusCombo, rules);

         // Panel botones (Procesar y salir)
         rules = new GridBagConstraints();
         this.actionsPanel = new JPanel();
         this.actionsPanel.setLayout(new GridLayout(1, 2, 10, 0));
         rules.gridx = 0;
         rules.gridy = 8;
         rules.gridwidth = 3;
         rules.gridheight = 1;
         rules.weightx = 0.0;
         rules.weighty = 0.0;
         rules.fill = GridBagConstraints.BOTH;
         rules.insets = new Insets(20, 5, 10, 5);
         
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
                 presenter.onClickEditCategory(
                     getCategoryId(),
                     getCategoryName(),
                     getCategoryDescription(),
                     selectedColor,
                     getCategoryStatus()
                 );
             } else {
                 presenter.onClickAddCategory(
                     getCategoryId(),
                     getCategoryName(),
                     getCategoryDescription(),
                     selectedColor,
                     getCategoryStatus()
                 );
             }
         });
         
         this.cancelButton.addActionListener(e -> {
             this.dispose();
         });
         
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
        setTitle("Agregar Categoria");
        // Tamaño de la ventana (ancho x alto)
        setSize(500, 550);
        // Al cerrar la ventana solo se destruye esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Impide que el usuario cambie el tamaño de la ventana
        this.setResizable(false);
        // Centra la ventana en la pantalla
        setLocationRelativeTo(null);
    }

    /**
     * Constructor utilizado para editar una categoría existente.
     * Inicializa la ventana con la configuración básica,
     * carga los datos de la categoría seleccionada y adapta
     * la interfaz al modo edición.
     *
     * @param category categoría que será editada
     */
    public CategoryView(CategoryModel category) {
        // Ejecuta la configuración y construcción inicial
        // definida en el constructor principal
        this();
        // Cambiar título de la ventana
        setTitle("Editar Categoria");
        // Cargar los datos de la categoría en el formulario
        loadCategoryData(category);
        // Cambiar texto del botón guardar
        saveButton.setText("✎  Actualizar");
        // Activar modo edición
        this.editMode = true;
        // Al cerrar la ventana se libera únicamente esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    /**
     * Carga la información de una categoría en el formulario.
     *
     * Este método se utiliza cuando la ventana está en modo edición.
     * Los datos de la categoría seleccionada se muestran en los
     * diferentes componentes del formulario para que el usuario
     * pueda modificarlos.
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
		String hex = String.format("#%02X%02X%02X", selectedColor.getRed(), selectedColor.getGreen(),
				selectedColor.getBlue());
		colorButton.setText(hex);

		// BLOQUEAR CAMPO ID //

		categoryIdTextField.setEditable(false);
		categoryIdTextField.setBackground(new Color(230, 230, 230));
		categoryIdTextField.setForeground(Color.DARK_GRAY);
		categoryIdTextField.setFocusable(false);

		// RESTRICCIONES PARA LA CATEGORÍA GENERAL //

		if ((category.isGeneralCategory())) {

			// El nombre no debe modificarse
			categoryNameTextField.setEditable(false);
			categoryNameTextField.setBackground(new Color(230, 230, 230));
			categoryNameTextField.setForeground(Color.DARK_GRAY);
			categoryNameTextField.setFocusable(false);

			// El estado no debe modificarse
			categoryStatusCombo.setEnabled(false);
			categoryStatusCombo.setBackground(new Color(230, 230, 230));
			categoryStatusCombo.setForeground(Colors.COLOR_BLACK);

			// Mensaje informativo opcional
			categoryStatusCombo.setToolTipText("La categoría General no puede desactivarse");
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
     * actualiza el identificador mostrado en el formulario
     * y bloquea su edición porque es generado
     * automáticamente por el sistema
     *
     * @param id identificador de la categoría
     */
	public void setCategoryId(int id) {
		categoryIdTextField.setText(String.valueOf(id));

		// El ID no debe modificarse
		categoryIdTextField.setEditable(false);

		// Cambiar apariencia para indicar bloqueo
		categoryIdTextField.setBackground(new Color(230, 230, 230));
		categoryIdTextField.setForeground(Color.DARK_GRAY);

		// Evitar foco
		categoryIdTextField.setFocusable(false);
	}

}
