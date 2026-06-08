package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import com.uptc.camargo.siaucho.presenter.PreferencesPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class PreferencesView extends JFrame{
    
    private PreferencesPresenter presenter;

    // Panel principal de la ventana de preferencias
    private JPanel mainPanel;
    // Panel central que contiene las secciones
    private JPanel contentPanel;
    // Panel de acciones (Guardar, Cancelar, Restablecer)
    private JPanel buttonPanel;

    // Panel superior de información
    private JPanel headerPanel;
    // Título de la sección
    private CustomLabel titleLabel;
    // Descripción de la ventana
    private CustomLabel descriptionLabel;
 
    // Panel para la configuración de fuentes
    private JPanel fontPanel;
    // FUENTE //
    private CustomLabel fontTitleLabel;
    private CustomLabel fontTypeLabel;
    private JComboBox<String> fontComboBox;
    private CustomLabel previewLabel;
    
    // Panel para la configuración del tamaño de letra
    private JPanel fontSizePanel;
    // TAMAÑO DE LETRA //
    private CustomLabel fontSizeTitleLabel;
    private CustomLabel fontSizeLabel;
    private JComboBox<Integer> fontSizeComboBox;
    private CustomLabel previewLabelSize;
    
    // Mensaje para el usuario
    private JPanel panelLabelInfo;
    private CustomLabel labelInfo;

    // BOTONES //
    private CustomButton resetButton;
    private CustomButton cancelButton;
    private CustomButton saveButton;

    public PreferencesView() {
        
        initFrame();
        createMainPanel();
        createHeaderPanel();
        createContentPanel();
        createFontPanel();
        createFontSizePanel();
        createLabelInfoPanel();
        createButtonPanel();
        listeners();
        
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(fontPanel);
        contentPanel.add(Box.createVerticalStrut(20));

        contentPanel.add(fontSizePanel);
        contentPanel.add(panelLabelInfo);
        contentPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
    
    /**
     * Crea y configura el panel principal de la ventana.
     */
    private void createMainPanel() {
        // Panel principal de la vista
        mainPanel = new JPanel(new BorderLayout(0, 0));
        // Color de fondo de la ventana
        mainPanel.setBackground(Colors.COLOR_WHITE);
        // Margen interno
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));
    }
    
    private void createContentPanel() {
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Colors.COLOR_WHITE);
    }
    
    /**
     * Crea el encabezado de la ventana de preferencias.
     */
    private void createHeaderPanel() {
    
        // Panel principal del encabezado
        headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Colors.COLOR_WHITE);
        headerPanel.setBorder(
                BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Colors.COLOR_WHITE),
                        BorderFactory.createEmptyBorder(0, 15, 15, 15)));

        // TÍTULO //
        titleLabel = new CustomLabel(
                "Apariencia",
                ManagerFonts.TITLE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        // DESCRIPCIÓN //
        descriptionLabel = new CustomLabel(
                "Personaliza la fuente y la escala de la fuente de la aplicacion.",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );

        // Alinear componentes a la izquierda
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Agregar componentes verticalmente
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(descriptionLabel);

        // Alinear el panel dentro del contentPanel
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
    }
    
    /**
     * Crea la sección de configuración de fuente.
     */
    private void createFontPanel() {
        // Panel principal de la sección
        fontPanel = new JPanel(new GridBagLayout());
        GridBagConstraints rules;
        fontPanel.setBackground(Colors.COLOR_CREAM);
        fontPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Colors.COLOR_CHARCOAL_GRAY
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );

        // TÍTULO //
        fontTitleLabel = new CustomLabel(
                "Fuente",
                ManagerFonts.SUBTITLE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 5, 10, 5);
        fontPanel.add(fontTitleLabel, rules);

        // TIPO DE FUENTE //
        fontTypeLabel = new CustomLabel(
                "Tipo de fuente:",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 5);
        fontPanel.add(fontTypeLabel, rules);

        // Combo de fuentes
        fontComboBox = new JComboBox<>();
        fontComboBox.addItem("Segoe UI Symbol");
        fontComboBox.addItem("Symbola");
        //fontComboBox.addItem("Fira Code");
        fontComboBox.setSelectedItem(
                ManagerFonts.getCurrentFont().getFamily()
        );
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 1.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 35, 10, 5);
        fontPanel.add(fontComboBox, rules);

        // VISTA PREVIA //
        previewLabel = new CustomLabel(
                "El veloz murcielago hindu comia feliz cardillo y kiwi. 1234567890",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        previewLabel.setOpaque(true);
        previewLabel.setBackground(Colors.COLOR_WHITE);
        previewLabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Colors.COLOR_CHARCOAL_GRAY
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weighty = 0.3;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 5);
        fontPanel.add(previewLabel, rules);
    }
    
    /**
     * Crea la sección de configuración del tamaño de letra.
     */
    private void createFontSizePanel() {
        // Panel principal de la sección
        fontSizePanel = new JPanel(new GridBagLayout());
        GridBagConstraints rules;
        fontSizePanel.setBackground(Colors.COLOR_CREAM);
        fontSizePanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Colors.COLOR_CHARCOAL_GRAY
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );

        // TÍTULO //
        fontSizeTitleLabel = new CustomLabel(
                "Escala de fuente",
                ManagerFonts.SUBTITLE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 5, 10, 5);
        fontSizePanel.add(fontSizeTitleLabel, rules);

        // ETIQUETA TAMAÑO //
        fontSizeLabel = new CustomLabel(
                "Escala:",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.2;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 5, 10, 5);
        fontSizePanel.add(fontSizeLabel, rules);

        // COMBO DE TAMAÑOS //
        fontSizeComboBox = new JComboBox<>();
        for (int i = 10; i <= 15; i++) {
            fontSizeComboBox.addItem(i);
        }
        int value = Math.round(
                (ManagerFonts.getScale() - 1.0f) / 0.05f
        ) + 10;
        fontSizeComboBox.setSelectedItem(value);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 1.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 5);
        fontSizePanel.add(fontSizeComboBox, rules);
        
        // VISTA PREVIA //
        previewLabelSize = new CustomLabel(
                "El veloz murcielago hindu comia feliz cardillo y kiwi. 1234567890",
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN
        );
        previewLabelSize.setOpaque(true);
        previewLabelSize.setBackground(Colors.COLOR_WHITE);
        previewLabelSize.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Colors.COLOR_CHARCOAL_GRAY
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 3;
        rules.gridheight = 1;
        rules.weighty = 0.3;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 5, 10, 5);
        fontSizePanel.add(previewLabelSize, rules);
    }
    
    public void createLabelInfoPanel() {
        // Panel principal de la sección
        panelLabelInfo = new JPanel(new GridBagLayout());
        GridBagConstraints rules;
        panelLabelInfo.setBackground(Colors.COLOR_WHITE);
        panelLabelInfo.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Colors.COLOR_WHITE
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 0, 15
                        )
                )
        );
        // LABEL DE INFORMACION //
        labelInfo = new CustomLabel("ⓘ Los cambios se aplicaran al reiniciar el sistema",
                ManagerFonts.BODY, 
                      Colors.COLOR_OLIVE_GREEN, 
               Font.BOLD);
        labelInfo.setAlignmentX(Component.LEFT_ALIGNMENT); 
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 1.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 0, 5);
        panelLabelInfo.add(labelInfo, rules);
    }
    
    private void createButtonPanel() {
        // Panel principal de la sección
        buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setBackground(Colors.COLOR_WHITE);

        // BOTONES //

        resetButton = new CustomButton(
                "↺  Restablecer",
                ManagerFonts.SUBTITLE,
                Colors.COLOR_WHITE,
                Colors.COLOR_CHARCOAL_GRAY,
                Font.BOLD
        );
        cancelButton = new CustomButton(
                "✕  Cancelar",
                ManagerFonts.SUBTITLE,
                Colors.COLOR_WHITE,
                Colors.COLOR_INTENSE_RED,
                Font.BOLD
        );
        saveButton = new CustomButton(
                "✓  Guardar",
                ManagerFonts.SUBTITLE,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        
        // Tamaños //
        
        resetButton.setPreferredSize(
                new Dimension(170, 50)
        );
        cancelButton.setPreferredSize(
                new Dimension(135, 50)
        );
        saveButton.setPreferredSize(
                new Dimension(170, 50)
        );

        // Panel derecho
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightPanel.setOpaque(false);

        rightPanel.add(cancelButton);
        rightPanel.add(Box.createHorizontalStrut(15));
        rightPanel.add(saveButton);

        // Agregar componentes
        buttonPanel.add(resetButton, BorderLayout.WEST);
        buttonPanel.add(rightPanel, BorderLayout.EAST);
    }
    
    /**
     * Registra los eventos de los componentes de la ventana.
     * Cada interacción del usuario es delegada al presenter,
     * quien se encarga de procesar la lógica correspondiente.
     */
    public void listeners() {
        // Cambio de fuente seleccionada
        fontComboBox.addActionListener(e -> {
            presenter.onFontChanged(
                    (String) fontComboBox.getSelectedItem()
            );
        });
        // Cambio de escala seleccionada
        fontSizeComboBox.addActionListener(e -> {
            Integer selected = (Integer) fontSizeComboBox.getSelectedItem();
            if (selected != null) {
                presenter.onFontSizeChanged(selected);
            }
        });
        // Cerrar ventana sin guardar cambios
        cancelButton.addActionListener(e -> {
            dispose();
        });
        // Restaurar valores predeterminados
        resetButton.addActionListener(e -> {
            presenter.onReset();
        });
        // Guardar preferencias seleccionadas
        saveButton.addActionListener(e -> {
            presenter.onSave();
        });
    }
    
    /**
     * Actualiza la vista previa de la fuente seleccionada.
     *
     * @param font fuente que se mostrará en el preview de fuente
     */
    public void updateFontPreview(Font font) {
        previewLabel.setFont(font);
    }

    /**
     * Actualiza la vista previa de la escala seleccionada.
     *
     * @param font fuente con el tamaño calculado según la escala
     */
    public void updateSizePreview(Font font) {
        previewLabelSize.setFont(font);
    }

    public void setPresenter(PreferencesPresenter presenter) {
        this.presenter = presenter;
    }

    /**
     * Retorna el combo de selección de fuente.
     */
    public JComboBox<String> getFontComboBox() {
        return fontComboBox;
    }

    /**
     * Retorna el combo de selección de escala.
     */
    public JComboBox<Integer> getFontSizeComboBox() {
        return fontSizeComboBox;
    }

    // CONFIGURACION BASICA DE LA VENTANA //
    public void initFrame() {
        this.setSize(800, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Preferencias - Sistema de Inventario y Ventas");
        this.setResizable(false);
    }
    
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(
                null,
                       message,
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Los eventos se implementan mediante expresiones lambda.
     *
     * Este enfoque reemplaza las clases anónimas tradicionales de Swing,
     * reduciendo la cantidad de código y mejorando la legibilidad.
     *
     * Por ejemplo, en lugar de:
     *
     * button.addActionListener(new ActionListener() {
     *     @Override
     *     public void actionPerformed(ActionEvent e) {
     *         presenter.onSave();
     *     }
     * });
     *
     * se utiliza:
     *
     * button.addActionListener(e -> presenter.onSave());
     *
     * donde 'e' representa el ActionEvent generado por el componente.
     * En este caso no se utiliza directamente el evento, por lo que solo
     * sirve para cumplir la firma del método actionPerformed().
     */
    
}
