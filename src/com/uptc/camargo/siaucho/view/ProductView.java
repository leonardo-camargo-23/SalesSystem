package com.uptc.camargo.siaucho.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.File;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.presenter.ProductManagementPresenter;
import com.uptc.camargo.siaucho.presenter.ProductPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class ProductView extends JFrame {

    // Indica si la ventana está en modo edición o creación
    private boolean editMode;
    
    // Presenter
    private ProductPresenter presenter;
    
    private ProductManagementPresenter presenterMangement;
    
    // Panel principal de la ventana
    private JPanel mainPanel;

    // Etiqueta y campo de código
    private CustomLabel codeLabel;
    private CustomTextField codeField;

    // Etiqueta y campo de nombre
    private CustomLabel nameLabel;
    private CustomTextField nameField;

    // Etiqueta y selector de categoría
    private CustomLabel categoryLabel;
    private JComboBox<CategoryModel> categoryComboBox;

    // Etiqueta y campo de marca
    private CustomLabel brandLabel;
    private CustomTextField brandField;

    // Etiqueta y selector de estado
    private CustomLabel statusLabel;
    private JComboBox<String> statusComboBox;

    // Etiqueta y campo de precio de compra
    private CustomLabel purchasePriceLabel;
    private CustomTextField purchasePriceField;

    // Etiqueta y campo de precio de venta
    private CustomLabel salePriceLabel;
    private CustomTextField salePriceField;

    // Etiqueta y campo de fecha de ingreso
    private CustomLabel entryDateLabel;
    private CustomTextField entryDateField;

    // Etiqueta y campo de stock actual
    private CustomLabel currentStockLabel;
    private CustomTextField currentStockField;

    // Etiqueta y campo de stock mínimo
    private CustomLabel minimumStockLabel;
    private CustomTextField minimumStockField;

    // Panel de imagen
    private JLabel imageLabel;

    private Image originalImage;
    
    private String imagePath;
    
    private File selectedImageFile;

    // Botón para seleccionar imagen
    private CustomButton selectImageButton;

    // Etiqueta y área de descripción detallada
    private CustomLabel detailedDescriptionLabel;
    private JTextArea detailedDescriptionArea;

    // BOTONES //

    // Panel de acciones
    private JPanel buttonPanel;
    // Botón cancelar
    private CustomButton cancelButton;
    // Botón guardar
    private CustomButton saveButton;

    public ProductView(ProductManagementPresenter presenter) {

        this.presenterMangement = presenter;
        initVentana();
        createMainPanel();
        imagenButton();
        image();
        GridBagConstraints rules;
        
        // NOMBRE //
        nameLabel = new CustomLabel("Nombre:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(nameLabel, rules);
        
        nameField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(nameField, rules);
        
        // CÓDIGO //
        codeLabel = new CustomLabel("Codigo:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 35, 0, 5);
        mainPanel.add(codeLabel, rules);
        
        codeField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 35, 5, 5);
        mainPanel.add(codeField, rules);
         
        // CATEGORÍA //
        categoryLabel = new CustomLabel("Categoria:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(categoryLabel, rules);
        
        ArrayList<CategoryModel> categories = presenterMangement.getActiveCategories();
        categoryComboBox = new JComboBox<>();
        for (CategoryModel c : categories) {
            categoryComboBox.addItem(c);
        }
        categoryComboBox.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(categoryComboBox, rules);

        // MARCA //
        brandLabel = new CustomLabel("Marca:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 2;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 35, 0, 5);
        mainPanel.add(brandLabel, rules);
        
        brandField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE, Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 3;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 35, 5, 5);
        mainPanel.add(brandField, rules);
        
        // DESCRIPCIÓN DETALLADA //
        detailedDescriptionLabel = new CustomLabel(
                "Descripcion detallada:",
                ManagerFonts.BODY,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(15, 5, 0, 5);
        mainPanel.add(detailedDescriptionLabel, rules);

        detailedDescriptionArea = new JTextArea();
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 5;
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weighty = 0.5;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 5, 15, 5);
        
        detailedDescriptionArea.setRows(6);
        detailedDescriptionArea.setLineWrap(true);
        detailedDescriptionArea.setWrapStyleWord(true);
        
        JScrollPane scrollDescription = new JScrollPane(detailedDescriptionArea);
        mainPanel.add(scrollDescription, rules);
        
        // PRECIO DE COMPRA //

        purchasePriceLabel = new CustomLabel("Precio de compra:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN,
                Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 6;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(purchasePriceLabel, rules);

        purchasePriceField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE,
                Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 7;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(purchasePriceField, rules);

        // PRECIO DE VENTA //

        salePriceLabel = new CustomLabel("Precio de venta:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 6;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(5, 35, 0, 5);
        mainPanel.add(salePriceLabel, rules);
        
        salePriceField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE,
                Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 7;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 35, 5, 5);
        mainPanel.add(salePriceField, rules);

        // STOCK ACTUAL //
        
        currentStockLabel = new CustomLabel("Stock actual:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 8;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(10, 5, 0, 5);
        mainPanel.add(currentStockLabel, rules);

        currentStockField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE,
                Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 9;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 5, 0, 5);
        mainPanel.add(currentStockField, rules);

        // STOCK MÍNIMO //

        minimumStockLabel = new CustomLabel("Stock minimo:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 8;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(10, 35, 0, 5);
        mainPanel.add(minimumStockLabel, rules);

        minimumStockField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE,
                Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 9;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 35, 0, 5);
        mainPanel.add(minimumStockField, rules);
        
        // ESTADO //

        statusLabel = new CustomLabel("Estado:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 10;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(10, 5, 0, 5);
        mainPanel.add(statusLabel, rules);
        
        statusComboBox = new JComboBox<>();
        String[] statusOptions = {"Activo", "Inactivo"};
        statusComboBox = new JComboBox<>(statusOptions);
        statusComboBox.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 11;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weighty = 0.0;
        rules.weightx = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(statusComboBox, rules);

        // FECHA DE INGRESO //

        entryDateLabel = new CustomLabel("Fecha de ingreso:", ManagerFonts.BODY, Colors.COLOR_OLIVE_GREEN, Font.BOLD);
        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 8;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.NONE;
        rules.insets = new Insets(10, 35, 0, 5);
        mainPanel.add(entryDateLabel, rules);

        entryDateField = new CustomTextField(ManagerFonts.BODY, Colors.COLOR_CHARCOAL_GRAY, Colors.COLOR_WHITE,
                Font.PLAIN);
        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 9;
        rules.gridwidth = 1;
        rules.gridheight = 1;
        rules.weightx = 0.0;
        rules.weighty = 0.5;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 35, 5, 5);
        mainPanel.add(entryDateField, rules);
        
        
        codeField.setPreferredSize(new Dimension(220, 35));
        nameField.setPreferredSize(new Dimension(220, 35));
        brandField.setPreferredSize(new Dimension(220, 35));
        categoryComboBox.setPreferredSize(new Dimension(220, 35));
        
        statusComboBox.setPreferredSize(new Dimension(220, 35));
        purchasePriceField.setPreferredSize(new Dimension(220, 35));
        salePriceField.setPreferredSize(new Dimension(220, 35));

        entryDateField.setPreferredSize(new Dimension(220, 35));
        currentStockField.setPreferredSize(new Dimension(220, 35));
        minimumStockField.setPreferredSize(new Dimension(220, 35));
        
        actionsPanel();
        this.listener();
        this.add(mainPanel);

    }
   
    public void initVentana() {
        setTitle("Agregar Productos");
        // Al cerrar la ventana se libera únicamente esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Tamaño fijo (ejemplo)
        setSize(1200, 700);
        // Centrar en pantalla
        setLocationRelativeTo(null);
        // Evitar que se pueda redimensionar
        setResizable(false);
    }
    
    /**
     * Crea y configura el panel principal de la ventana.
     */
    private void createMainPanel() {
        // Panel principal de la vista
        mainPanel = new JPanel(new GridBagLayout());
        // Color de fondo
        mainPanel.setBackground(Colors.COLOR_CREAM);
        // Margen interno de la ventana
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 30, 0, 30
                )
        );
    }
    
    public void actionsPanel() {

        // PANEL PRINCIPAL DE BOTONES (HORIZONTAL DERECHA)

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 5));
        buttonPanel.setBackground(Colors.COLOR_CREAM);

        // BOTÓN CANCELAR
        cancelButton = new CustomButton("✖ Cancelar", ManagerFonts.BODY, Colors.COLOR_WHITE, Colors.COLOR_CHARCOAL_GRAY,
                Font.PLAIN);
        // BOTÓN GUARDAR
        saveButton = new CustomButton("💾 Guardar", ManagerFonts.BODY, Colors.COLOR_WHITE, Colors.COLOR_OLIVE_GREEN,
                Font.BOLD);
        // AGREGAR BOTONES
        buttonPanel.add(cancelButton);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(saveButton);
        
        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 12; 
        rules.gridwidth = 4;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 5, 20, 0);

        mainPanel.add(buttonPanel, rules);

        Dimension buttonSize = new Dimension(150, 50);

        cancelButton.setPreferredSize(buttonSize);
        saveButton.setPreferredSize(buttonSize);
    }

    public void imagenButton() {

        // BOTÓN SELECCIONAR IMAGEN //

        selectImageButton = new CustomButton(
                "📸    Seleccionar Imagen    📸",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.PLAIN
        );
        selectImageButton.setPreferredSize(new Dimension(350, 35));
        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 2;      
        rules.gridy = 1;      
        rules.gridwidth = 2;
        rules.gridheight = 1;
        rules.weightx = 1.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(5, 35, 10, 5);

        mainPanel.add(selectImageButton, rules);
    }
    
    public void image() {
        // ===================== IMAGEN ===================== //

        GridBagConstraints rules = new GridBagConstraints();
        // JLabel que actuará como contenedor de la imagen
        imageLabel = new JLabel();
        // Inicialmente se usa una imagen por defecto
        ImageIcon icon = new ImageIcon(getClass().getResource("/sistemImages/ImageDefect.jpg"));
        originalImage = icon.getImage();

        // Tamaño inicial sugerido 
        imageLabel.setPreferredSize(new Dimension(100, 150));
        // Borde visual para ver claramente el área del JLabel
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        rules.gridx = 2;
        rules.gridy = 2;
        rules.gridwidth = 2;
        rules.gridheight = 6;
        rules.weightx = 0.5;
        rules.weighty = 1.0;
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 35, 5, 5);

        mainPanel.add(imageLabel, rules);

        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);

        // ================= RESPONSIVE ================= //
        /*
         * Este listener detecta cuando el JLabel cambia de tamaño. (por ejemplo: cuando
         * se redimensiona la ventana) Cada vez que eso ocurre: 
         * 1. Se obtiene el nuevo ancho y alto 
         * 2. Se escala la imagen a ese tamaño 
         * 3. Se asigna como icono
         */
        imageLabel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (originalImage == null)
                    return;
                int w = imageLabel.getWidth();
                int h = imageLabel.getHeight();
                if (w > 0 && h > 0) {
                    // Se escala la imagen al tamaño actual del JLabel
                    Image scaled = originalImage.getScaledInstance(w, h, Image.SCALE_SMOOTH);
                    // Se actualiza el icono con la nueva imagen escalada
                    imageLabel.setIcon(new ImageIcon(scaled));
                }
            }
        });
    }
    
    public void setProductImage(String path) {
        // 1. DETERMINAR QUÉ IMAGEN USAR //
        // Si no se recibe ruta válida se usa imagen por defecto
        if (path == null || path.isEmpty()) {
            // Cargar imagen por defecto desde recursos del proyecto
            ImageIcon icon = new ImageIcon(
                    getClass().getResource("/sistemImages/ImageDefect.jpg")
            );
            imagePath = "/sistemImages/ImageDefect.jpg";
            // Guardar imagen original (sin escalar)
            originalImage = icon.getImage();
        } else {
            // Cargar imagen desde la ruta seleccionada por el usuario
            ImageIcon icon = new ImageIcon(path);
            // Guardar imagen original (sin escalar)
            originalImage = icon.getImage();
            imagePath = path;
        }
        // 2. OBTENER TAMAÑO DEL LABEL CONTENEDOR
        int w = imageLabel.getWidth();
        int h = imageLabel.getHeight();
        // 3. VALIDAR QUE EL COMPONENTE YA TIENE TAMAÑO
        if (w > 0 && h > 0) {
            // 4. ESCALAR IMAGEN AL TAMAÑO DEL LABEL
            Image scaled = originalImage.getScaledInstance(
                    w,
                    h,
                    Image.SCALE_SMOOTH
            );
            imageLabel.setIcon(new ImageIcon(scaled));
        }
    }
    
    public void listener() {
        this.selectImageButton.addActionListener(e -> {
            // 1. CREAR SELECTOR DE ARCHIVOS
            JFileChooser fileChooser = new JFileChooser();
            // 2. FILTRAR SOLO ARCHIVOS DE IMAGEN
            FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imágenes", "jpg", "png", "jpeg");
            fileChooser.setFileFilter(filtro);
            // 3. ABRIR VENTANA DE SELECCIÓN
            // Retorna:
            // - APPROVE_OPTION si el usuario selecciona un archivo
            // - CANCEL_OPTION si el usuario cancela
            int resultado = fileChooser.showOpenDialog(selectImageButton);
            // 4. SI EL USUARIO SELECCIONA UNA IMAGEN
            if (resultado == JFileChooser.APPROVE_OPTION) {
                // Archivo seleccionado desde el sistema
                File archivo = fileChooser.getSelectedFile();
                // Se guarda la referencia del archivo seleccionado
                selectedImageFile = archivo;
                // Mostrar preview de la imagen seleccionada
                setProductImage(archivo.getAbsolutePath());
            } else {
                // 5. SI EL USUARIO CANCELA
                // Limpiar selección y mostrar imagen por defecto
                selectedImageFile = null;
                setProductImage(null);
            }
        });
        
        this.saveButton.addActionListener(e -> {
            // 1. VALIDAR SI ESTAMOS EN MODO EDICIÓN O CREACIÓN
            if (editMode) {
                // 2. ACTUALIZAR PRODUCTO EXISTENTE
                presenter.onClickEditProduct(
                        getProductCode(),
                        getProductName(),
                        getProductCategoryId(),
                        getProductBrand(),
                        getProductStatus(),
                        getPurchasePrice(),
                        getSalePrice(),
                        getCurrentStock(),
                        getMinimumStock(),
                        getEntryDate(),
                        // Imagen seleccionada (puede ser null si no cambió)
                        selectedImageFile,
                        getProductDescription()
                );
            } else {
                // 3. CREAR NUEVO PRODUCTO
                presenter.onClickAddProduct(
                        getProductCode(),
                        getProductName(),
                        getProductCategoryId(),
                        getProductBrand(),
                        getProductStatus(),
                        getPurchasePrice(),
                        getSalePrice(),
                        getCurrentStock(),
                        getMinimumStock(),
                        getEntryDate(),
                        // Imagen seleccionada (File, no ruta)
                        selectedImageFile,
                        getProductDescription()
                );
            }
        });
        
        this.cancelButton.addActionListener(e -> {
            this.dispose();
        });
        
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(
                null,
                       message,
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Muestra la fecha de ingreso en el formulario y bloquea
     * el campo para evitar modificaciones por parte del usuario.
     *
     * @param entryDate fecha que se mostrará en el campo
     */
    public void setEntryDate(String entryDate) {
        // 1. MOSTRAR FECHA
        entryDateField.setText(entryDate);
        // 2. BLOQUEAR EDICIÓN
        entryDateField.setEditable(false);
        // 3. INDICAR VISUALMENTE QUE ESTÁ BLOQUEADO
        entryDateField.setBackground(new Color(230, 230, 230));
        entryDateField.setForeground(Color.DARK_GRAY);
        // 4. EVITAR QUE RECIBA EL FOCO
        entryDateField.setFocusable(false);
    }

    public boolean isEditMode() {
        return editMode;
    }
    
    /**
     * Constructor utilizado para editar un producto existente.
     *
     * Inicializa la ventana con la configuración básica,
     * carga los datos del producto seleccionado y adapta
     * la interfaz al modo edición.
     *
     * @param product producto que será editado
     */
    public ProductView(ProductModel product, ProductManagementPresenter presenter) {
        // Ejecuta la configuración y construcción inicial
        // definida en el constructor principal
        this(presenter);
        // Cambiar título de la ventana
        setTitle("Editar Producto");
        // Cargar los datos del producto en el formulario
        loadProductData(product);
        // Cambiar texto del botón guardar
        saveButton.setText("✎ Actualizar");
        // Activar modo edición
        this.editMode = true;
        // Al cerrar la ventana se libera únicamente esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    
    /**
     * Carga la información de un producto en el formulario.
     *
     * Este método se utiliza cuando la ventana está en modo edición.
     * Los datos del producto seleccionado se muestran en los diferentes
     * componentes del formulario para que el usuario pueda modificarlos.
     *
     * @param product producto cuyos datos serán cargados
     */
    private void loadProductData(ProductModel product) {
        // CARGAR DATOS BÁSICOS //
        
        // Mostrar el código del producto
        codeField.setText(String.valueOf(product.getCode()));
        // Mostrar el nombre del producto
        nameField.setText(product.getName());
        // Seleccionar la categoría actual
        categoryComboBox.setSelectedItem(presenterMangement.getCategoryById(product.getCategory()));
        // Mostrar la marca
        brandField.setText(product.getBrand());
        // Seleccionar el estado actual
        statusComboBox.setSelectedItem(product.getStatus());
        // CARGAR PRECIOS
        // Mostrar precio de compra
        purchasePriceField.setText(
                String.valueOf(product.getPurchasePrice())
        );
        // Mostrar precio de venta
        salePriceField.setText(
                String.valueOf(product.getSalePrice())
        );
        // CARGAR INVENTARIO
        // Mostrar stock actual
        currentStockField.setText(
                String.valueOf(product.getCurrentStock())
        );
        // Mostrar stock mínimo
        minimumStockField.setText(
                String.valueOf(product.getMinimumStock())
        );
        // CARGAR FECHA DE INGRESO
        // Mostrar fecha de ingreso
        entryDateField.setText(
                String.valueOf(product.getEntryDate())
        );
        // CARGAR DESCRIPCIÓN
        // Mostrar descripción detallada
        detailedDescriptionArea.setText(
                product.getDetailedDescription()
        );
        // CARGAR IMAGEN
        // Mostrar imagen del producto
        setProductImage(product.getImagePath());
        // BLOQUEAR CAMPO CÓDIGO
        // El código no debe modificarse durante la edición
        codeField.setEditable(false);
        // Cambiar color de fondo para indicar que está bloqueado
        codeField.setBackground(new Color(230, 230, 230));
        // Color del texto
        codeField.setForeground(Color.DARK_GRAY);
        // Evitar que el usuario lo seleccione
        codeField.setFocusable(false);
        // BLOQUEAR FECHA DE INGRESO
        entryDateField.setEditable(false);
        // Cambiar color de fondo para indicar que está bloqueado
        entryDateField.setBackground(new Color(230, 230, 230));
        // Color del texto
        entryDateField.setForeground(Color.DARK_GRAY);
        // Evitar que el usuario lo seleccione
        entryDateField.setFocusable(false);
    }
    
    public void setPresenter(ProductPresenter presenter) {
        this.presenter = presenter;
    };
    
    public String getProductCode() {
        return codeField.getText().trim();
    }

    public String getProductName() {
        return nameField.getText().trim();
    }

    // OBTIENE EL ID DE LA CATEGORÍA SELECCIONADA EN EL COMBOBOX
    public String getProductCategoryId() {
        // Se obtiene el objeto CategoryModel seleccionado en el JComboBox
        CategoryModel selected = (CategoryModel) categoryComboBox.getSelectedItem();
        // Si hay una categoría seleccionada, se retorna su ID como String
        if (selected != null) {
            return "" + selected.getId();
        }
        // Si no hay selección, se retorna un String vacío
        return "";
    }

    public String getProductBrand() {
        return brandField.getText().trim();
    }

    public String getProductStatus() {
        return (String) statusComboBox.getSelectedItem();
    }

    public String getPurchasePrice() {
        return purchasePriceField.getText().trim();
    }

    public String getSalePrice() {
        return salePriceField.getText().trim();
    }

    public String getCurrentStock() {
        return currentStockField.getText().trim();
    }

    public String getMinimumStock() {
        return minimumStockField.getText().trim();
    }

    public String getEntryDate() {
        return entryDateField.getText().trim();
    }

    public String getProductDescription() {
        return detailedDescriptionArea.getText().trim();
    }
    
    public String getImagePath() {
        return imagePath;
    }
    
    /**
     * actualiza el código mostrado en el formulario
     * y bloquea su edición porque es generado
     * automáticamente por el sistema
     *
     * @param code código del producto
     */
	public void setProductCode(int code) {
		codeField.setText(String.valueOf(code));

		// El código no debe modificarse
		codeField.setEditable(false);

		// Cambiar apariencia para indicar bloqueo
		codeField.setBackground(new Color(230, 230, 230));
		codeField.setForeground(Color.DARK_GRAY);

		// Evitar foco
		codeField.setFocusable(false);
	}

}

