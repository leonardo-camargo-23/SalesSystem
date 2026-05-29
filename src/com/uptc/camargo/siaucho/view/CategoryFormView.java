package com.uptc.camargo.siaucho.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import com.uptc.camargo.siaucho.model.CategoryFormModel;
import com.uptc.camargo.siaucho.presenter.CategoryFormPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CategoryFormView extends JFrame {
    
    private CategoryFormPresenter presenter;
    private boolean editMode;

    private JPanel principalPanel;

    private CustomLabel categoryIdLabel;
    private CustomLabel categoryNameLabel;
    private CustomLabel categoryDescriptionLabel;
    private CustomLabel categoryColorLabel;
    private CustomLabel categoryStatusLabel;
    
    private CustomTextField categoryIdTextField;
    private CustomTextField categoryNameTextField; 
    
    private JTextArea categoryDescriptionArea;
    
    private JComboBox<String> categoryStatusCombo;
    
    private CustomButton colorButton;
    private Color selectedColor = Color.WHITE;
    
    private JPanel actionsPanel;
    private CustomButton saveButton;
    private CustomButton cancelButton;

    public CategoryFormView() {
        
        initVentana();
        // Panel principal con GridBagLayout
        principalPanel = new JPanel(new GridBagLayout());
        principalPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        principalPanel.setBackground(Colors.COLOR_CREAM);
        this.add(principalPanel);
        GridBagConstraints rules;

        // ----ID---- //
        rules = new GridBagConstraints();
        categoryIdLabel = new CustomLabel("Id:", 18, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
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
        categoryIdTextField = new CustomTextField(18,Colors.COLOR_BLACK,Colors.COLOR_WHITE,Font.PLAIN);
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
        categoryNameLabel = new CustomLabel("Nombre:", 18, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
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
        categoryNameTextField = new CustomTextField(18,Colors.COLOR_BLACK,Colors.COLOR_WHITE,Font.PLAIN);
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
        categoryDescriptionLabel = new CustomLabel("Descripcion:", 18, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.2;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 0, 5);
        principalPanel.add(categoryDescriptionLabel, rules);
        
        categoryDescriptionArea = new JTextArea(4, 15);
        categoryDescriptionArea.setFont(
            ManagerFonts.getCurrentFont().deriveFont(Font.PLAIN, 18f)
        );
        categoryDescriptionArea.setForeground(Colors.COLOR_BLACK);
        categoryDescriptionArea.setBackground(Colors.COLOR_WHITE);
        categoryDescriptionArea.setBorder(
                BorderFactory.createLineBorder(Colors.COLOR_CHARCOAL_GRAY)
            );
        categoryDescriptionArea.setLineWrap(true);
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
        categoryColorLabel = new CustomLabel("Color:", 18, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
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
        colorButton = new CustomButton(
                "#FFFFFF",
                15,
                Colors.COLOR_BLACK,
                Colors.COLOR_WHITE,
                Font.BOLD
            );
            colorButton.addActionListener(e -> {
                Color color = JColorChooser.showDialog(
                    null,
                    "Selecciona el color de la categoría",
                    selectedColor
                );
                if (color != null) {
                    selectedColor = color;
                    // Cambia fondo
                    colorButton.setBackground(color);
                    // Convertir a HEX
                    String hex = String.format(
                        "#%02X%02X%02X",
                        color.getRed(),
                        color.getGreen(),
                        color.getBlue()
                    );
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
        categoryStatusLabel = new CustomLabel("Estado:", 18, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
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
            ManagerFonts.getCurrentFont().deriveFont(Font.BOLD, 15f)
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
                 "💾 Guardar",
                 18f,
                 Colors.COLOR_WHITE,
                 Colors.COLOR_OLIVE_GREEN,
                 Font.BOLD
             );
         cancelButton = new CustomButton( 
               "✖ Cancelar",
               18f,
               Colors.COLOR_CHARCOAL_GRAY,
               Colors.COLOR_WHITE,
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
         
         this.actionsPanel.add(saveButton);
         this.actionsPanel.add(cancelButton);
         principalPanel.add(actionsPanel, rules);

    }

    public void initVentana() {
        setTitle("Agregar Categoria");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        setLocationRelativeTo(null);
    }
     
    public CategoryFormView(CategoryFormModel category) {
        this(); // llama al constructor principal
        setTitle("Editar Categoria");
        loadCategoryData(category);
        saveButton.setText("✎ Actualizar");
        this.editMode = true;
    }

    private void loadCategoryData(CategoryFormModel category) {
        categoryIdTextField.setText(String.valueOf(category.getId()));
        categoryNameTextField.setText(category.getName());
        categoryDescriptionArea.setText(category.getDescription());
        categoryStatusCombo.setSelectedItem(category.getStatus());
        // color
        selectedColor = category.getColor();
        colorButton.setBackground(selectedColor);
        String hex = String.format("#%02X%02X%02X", selectedColor.getRed(), selectedColor.getGreen(),
                selectedColor.getBlue());
        colorButton.setText(hex);
        // bloquear ID
        categoryIdTextField.setEditable(false);
        categoryIdTextField.setBackground(
            new Color(230, 230, 230)
        );
        categoryIdTextField.setForeground(
            Color.DARK_GRAY
        );
        categoryIdTextField.setFocusable(false);
    }
    
    public void setPresenter(CategoryFormPresenter presenter) {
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

}
