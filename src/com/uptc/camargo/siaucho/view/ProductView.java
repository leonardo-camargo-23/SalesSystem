package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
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

import com.uptc.camargo.siaucho.enums.ProductStatus;
import com.uptc.camargo.siaucho.model.CategoryModel;
import com.uptc.camargo.siaucho.model.ProductModel;
import com.uptc.camargo.siaucho.presenter.ProductManagementPresenter;
import com.uptc.camargo.siaucho.presenter.ProductPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomLabel;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

/**
 * Ventana encargada de crear y editar productos.
 *
 * Esta vista contiene todos los componentes gráficos necesarios para registrar
 * la información de un producto, como nombre, categoría, precios, existencias,
 * imagen y descripción.
 *
 * La misma ventana se utiliza tanto para agregar como para editar productos. El
 * comportamiento depende del modo indicado por el ProductPresenter.
 */
public class ProductView extends JFrame {

    // Indica si la ventana se encuentra en modo edición.
    //
    // true -> Se está modificando un producto existente.
    // false -> Se está registrando un nuevo producto.
    private boolean editMode;

    // Presenter encargado de la lógica del formulario.
    //
    // Actúa como intermediario entre la vista y el modelo del producto.
    private ProductPresenter presenter;

    // Presenter encargado de la gestión de productos.
    //
    // Se utiliza para obtener información auxiliar, como la lista
    // de categorías disponibles.
    private ProductManagementPresenter presenterManagement;

    // Panel principal de la ventana.
    //
    // Contiene todos los componentes gráficos del formulario.
    private JPanel mainPanel;

    // Etiqueta y campo del código del producto.
    //
    // El código es generado automáticamente por la base de datos
    // y se muestra únicamente como información.
    private CustomLabel codeLabel;
    private CustomTextField codeField;

    // Etiqueta y campo del nombre del producto.
    private CustomLabel nameLabel;
    private CustomTextField nameField;

    // Etiqueta y selector de categoría.
    private CustomLabel categoryLabel;
    private JComboBox<CategoryModel> categoryComboBox;

    // Etiqueta y campo de la marca del producto.
    private CustomLabel brandLabel;
    private CustomTextField brandField;

    // Etiqueta y selector del estado del producto.
    private CustomLabel statusLabel;
    private JComboBox<ProductStatus> statusComboBox;

    // Etiqueta y campo del precio de compra.
    private CustomLabel purchasePriceLabel;
    private CustomTextField purchasePriceField;

    // Etiqueta y campo del precio de venta.
    private CustomLabel salePriceLabel;
    private CustomTextField salePriceField;

    // Etiqueta y campo de la fecha de ingreso.
    //
    // En modo creación se establece automáticamente con la fecha actual.
    private CustomLabel entryDateLabel;
    private CustomTextField entryDateField;

    // Etiqueta y campo del stock actual.
    private CustomLabel currentStockLabel;
    private CustomTextField currentStockField;

    // Etiqueta y campo del stock mínimo.
    private CustomLabel minimumStockLabel;
    private CustomTextField minimumStockField;

    // Panel que contiene la imagen del producto.
    //
    // Mantiene un tamaño fijo para evitar que la interfaz cambie
    // cuando se cargan imágenes de diferentes dimensiones.
    private JPanel imageContainer;

    // Componente donde se muestra la imagen del producto.
    private JLabel imageLabel;

    // Imagen original cargada.
    //
    // Se conserva para poder redimensionarla sin perder calidad
    // cuando cambie el tamaño del componente.
    private Image originalImage;

    // Ruta de la imagen almacenada en el sistema.
    private String imagePath;

    // Archivo de imagen seleccionado por el usuario.
    //
    // Solo contiene un valor cuando el usuario selecciona una
    // nueva imagen desde el explorador de archivos.
    private File selectedImageFile;

    // Botón para seleccionar una imagen del producto.
    private CustomButton selectImageButton;

    // Etiqueta y área de descripción detallada del producto.
    private CustomLabel detailedDescriptionLabel;
    private JTextArea detailedDescriptionArea;

    // Panel que contiene los botones de acción del formulario.
    private JPanel buttonPanel;

    // Botón para cancelar la operación y cerrar la ventana.
    private CustomButton cancelButton;

    // Botón para guardar el producto.
    //
    // Su comportamiento depende del modo del formulario:
    // crear un nuevo producto o actualizar uno existente.
    private CustomButton saveButton;

    /**
     * Construye la ventana para crear o editar un producto.
     *
     * Si el producto recibido es null, el formulario se configura en modo creación.
     * En caso contrario, carga la información del producto y habilita el modo
     * edición.
     *
     * @param product   producto a editar o null para crear uno nuevo.
     * @param presenter presenter encargado de la gestión de productos.
     */
    public ProductView(ProductModel product, ProductManagementPresenter presenter) {

        // Guarda la referencia al presenter de gestión
        this.presenterManagement = presenter;

        // Inicializa la ventana
        initVentana();

        // Crea el panel principal
        initMainPanel();

        // Inicializa los componentes relacionados con la imagen
        initImageButton();
        initImagePanel();

        // Inicializa el formulario
        initFormComponents();

        // Inicializa el panel de acciones
        initActionsPanel();

        // Registra los eventos
        initListeners();

        // Agrega el panel principal a la ventana
        add(mainPanel);

        // Configura el formulario según el modo de uso
        if (product == null) {
            // Modo creación
            setAutomaticCode();
        } else {
            // Modo edición
            setTitle("Editar Producto");
            loadProductData(product);
            saveButton.setText("Actualizar");
            editMode = true;
        }
    }

    /**
     * Configura las propiedades básicas de la ventana.
     */
    private void initVentana() {

        // Título de la ventana
        setTitle("Agregar Productos");

        // Al cerrar la ventana solo se libera esta instancia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Tamaño fijo de la ventana
        setSize(1200, 700);
        
		// Impide que el usuario cambie el tamaño de la ventana
		setResizable(false);

        // Centra la ventana en la pantalla
        setLocationRelativeTo(null);
    }

    /**
     * Crea y configura el panel principal de la ventana.
     */
    private void initMainPanel() {

        // Panel principal que contiene todos los componentes
        mainPanel = new JPanel(new GridBagLayout());

        // Agrega un margen interno para mejorar la distribución
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
    }

    /**
     * Crea y posiciona el botón que permite seleccionar una imagen para el
     * producto.
     */
    private void initImageButton() {

        // Crear botón para seleccionar una imagen
        selectImageButton = new CustomButton("Seleccionar imagen", ManagerFonts.BODY, Font.PLAIN);
        selectImageButton.setIcon(
                Icons.cameraOutline(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        selectImageButton.setIconTextGap(10);

        // Definir tamaño preferido del botón
        selectImageButton.setPreferredSize(new Dimension(240, 40));

        // Configurar posición dentro del GridBagLayout
        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 1;
        rules.gridwidth = 2;
        rules.weightx = 0.30;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.NORTH;
        rules.insets = new Insets(5, 20, 15, 5);

        // Agregar el botón al panel principal
        mainPanel.add(selectImageButton, rules);
    }

    /**
     * Crea el contenedor donde se visualizará la imagen del producto.
     *
     * La imagen se ajusta automáticamente al tamaño disponible dentro del
     * contenedor conservando una visualización uniforme.
     */
    private void initImagePanel() {

        // =========================================================
        // CONTENEDOR DE LA IMAGEN
        // =========================================================

        // Crear el panel que contendrá la imagen
        imageContainer = new JPanel(new BorderLayout());

        // Definir un tamaño fijo para el contenedor
        Dimension imgSize = new Dimension(240, 320);
        imageContainer.setPreferredSize(imgSize);
        imageContainer.setMinimumSize(imgSize);

        // =========================================================
        // ETIQUETA DE LA IMAGEN
        // =========================================================

        // Crear el componente donde se mostrará la imagen
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Agregar la etiqueta al contenedor
        imageContainer.add(imageLabel, BorderLayout.CENTER);

        // =========================================================
        // IMAGEN POR DEFECTO
        // =========================================================

        // Cargar la imagen predeterminada del sistema
        ImageIcon icon = new ImageIcon(getClass().getResource("/sistemImages/ImageDefect.jpg"));
        originalImage = icon.getImage();

        // =========================================================
        // POSICIÓN EN EL PANEL PRINCIPAL
        // =========================================================

        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 2;
        rules.gridwidth = 2;
        rules.gridheight = 6;
        rules.weightx = 0.30;
        rules.fill = GridBagConstraints.BOTH;
        rules.anchor = GridBagConstraints.NORTH;
        rules.insets = new Insets(0, 20, 5, 5);

        // Agregar el contenedor al formulario
        mainPanel.add(imageContainer, rules);

        // =========================================================
        // ESCALADO AUTOMÁTICO
        // =========================================================

        // Actualizar el tamaño de la imagen cuando cambie el tamaño
        // del contenedor.
        imageLabel.addComponentListener(new ComponentAdapter() {

            @Override
            public void componentResized(ComponentEvent e) {

                // Si no existe una imagen cargada no hay nada que escalar
                if (originalImage == null) {
                    return;
                }

                int width = imageLabel.getWidth();
                int height = imageLabel.getHeight();

                // Escalar únicamente cuando el componente tenga dimensiones válidas
                if (width > 0 && height > 0) {
                    Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                    imageLabel.setIcon(new ImageIcon(scaledImage));
                }
            }
        });
    }

    /**
     * Actualiza la imagen mostrada en el formulario.
     *
     * Si la ruta recibida es nula o vacía, se utiliza la imagen predeterminada del
     * sistema.
     *
     * @param path ruta de la imagen del producto
     */
    public void setProductImage(String path) {

        // =========================================================
        // CARGAR LA IMAGEN
        // =========================================================

        // Si no existe una ruta válida, utilizar la imagen por defecto
        if (path == null || path.isEmpty()) {
            ImageIcon icon = new ImageIcon(getClass().getResource("/sistemImages/ImageDefect.jpg"));
            originalImage = icon.getImage();
            imagePath = "/sistemImages/ImageDefect.jpg";
        } else {
            // Cargar la imagen seleccionada por el usuario
            ImageIcon icon = new ImageIcon(path);
            originalImage = icon.getImage();
            imagePath = path;
        }

        // =========================================================
        // ACTUALIZAR LA VISTA
        // =========================================================

        // Obtener el tamaño actual del contenedor
        int width = imageLabel.getWidth();
        int height = imageLabel.getHeight();

        // Mostrar la imagen únicamente cuando el componente ya fue renderizado
        if (width > 0 && height > 0) {
            Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
        }
    }
    
    /**
     * Inicializa todos los componentes del formulario de productos, configura sus
     * propiedades y los agrega al panel principal.
     */
    private void initFormComponents() {

        GridBagConstraints rules;

        // =========================================================
        // NOMBRE
        // =========================================================

        nameLabel = new CustomLabel("Nombre:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 0;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(nameLabel, rules);

        nameField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 1;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 10, 5);
        mainPanel.add(nameField, rules);

        // =========================================================
        // MARCA
        // =========================================================

        brandLabel = new CustomLabel("Marca:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 0;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 0, 5);
        mainPanel.add(brandLabel, rules);

        brandField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 1;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 10, 5);
        mainPanel.add(brandField, rules);

        // =========================================================
        // ESTADO
        // =========================================================

        statusLabel = new CustomLabel("Estado:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 2;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 0, 5);
        mainPanel.add(statusLabel, rules);

        statusComboBox = new JComboBox<>(ProductStatus.values());
        statusComboBox.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 3;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 10, 5);
        mainPanel.add(statusComboBox, rules);

        // =========================================================
        // CATEGORÍA
        // =========================================================

        categoryLabel = new CustomLabel("Categoría:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 2;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(categoryLabel, rules);

        ArrayList<CategoryModel> categories = presenterManagement.getActiveCategories();

        categoryComboBox = new JComboBox<>();

        for (CategoryModel c : categories) {
            categoryComboBox.addItem(c);
        }

        categoryComboBox.setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 3;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 10, 5);
        mainPanel.add(categoryComboBox, rules);

        // =========================================================
        // DESCRIPCIÓN DETALLADA
        // =========================================================

        detailedDescriptionLabel = new CustomLabel("Descripción detallada:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 4;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(10, 5, 5, 5);
        mainPanel.add(detailedDescriptionLabel, rules);

        detailedDescriptionArea = new JTextArea();
        // Padding interno: separa el texto del borde del campo
        detailedDescriptionArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        detailedDescriptionArea.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.CAPTION_LARGE));
        detailedDescriptionArea.setRows(4);
        detailedDescriptionArea.setLineWrap(true);
        detailedDescriptionArea.setWrapStyleWord(true);

        JScrollPane scrollDescription = new JScrollPane(detailedDescriptionArea);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 5;
        rules.gridwidth = 2;
        rules.weightx = 0.50;
        rules.weighty = 1.0; // solo la descripción crece verticalmente
        rules.fill = GridBagConstraints.BOTH;
        rules.insets = new Insets(0, 5, 15, 5);

        mainPanel.add(scrollDescription, rules);

        // =========================================================
        // PRECIO DE COMPRA
        // =========================================================

        purchasePriceLabel = new CustomLabel("Precio de compra:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 6;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(purchasePriceLabel, rules);

        purchasePriceField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 7;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 10, 5);
        mainPanel.add(purchasePriceField, rules);

        // =========================================================
        // PRECIO DE VENTA
        // =========================================================

        salePriceLabel = new CustomLabel("Precio de venta:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 6;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 0, 5);
        mainPanel.add(salePriceLabel, rules);

        salePriceField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 7;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 10, 5);
        mainPanel.add(salePriceField, rules);

        // =========================================================
        // STOCK ACTUAL
        // =========================================================

        currentStockLabel = new CustomLabel("Stock actual:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 8;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 0, 5);
        mainPanel.add(currentStockLabel, rules);

        currentStockField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 9;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 5, 10, 5);
        mainPanel.add(currentStockField, rules);

        // =========================================================
        // STOCK MÍNIMO
        // =========================================================

        minimumStockLabel = new CustomLabel("Stock mínimo:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 8;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 0, 5);
        mainPanel.add(minimumStockLabel, rules);

        minimumStockField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 1;
        rules.gridy = 9;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 10, 5);
        mainPanel.add(minimumStockField, rules);
        
        // =========================================================
        // FECHA DE INGRESO
        // =========================================================

        entryDateLabel = new CustomLabel("Fecha de ingreso:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 8;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 0, 5);
        mainPanel.add(entryDateLabel, rules);

        entryDateField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 2;
        rules.gridy = 9;
        rules.weightx = 0.35;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 20, 0, 5);
        mainPanel.add(entryDateField, rules);
        
        // =========================================================
        // CÓDIGO
        // =========================================================

        codeLabel = new CustomLabel("Código:", ManagerFonts.BODY, Font.BOLD);

        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 8;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.anchor = GridBagConstraints.WEST;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(5, 20, 0, 5);
        mainPanel.add(codeLabel, rules);

        codeField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);

        rules = new GridBagConstraints();
        rules.gridx = 3;
        rules.gridy = 9;
        rules.weightx = 0.0;
        rules.weighty = 0.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.insets = new Insets(0, 20, 0, 5);
        mainPanel.add(codeField, rules);

        // =========================================================
        // TAMAÑOS PREFERIDOS
        // =========================================================

        Dimension fieldSize = new Dimension(220, 40);

        nameField.setPreferredSize(fieldSize);
        codeField.setPreferredSize(fieldSize);
        brandField.setPreferredSize(fieldSize);

        categoryComboBox.setPreferredSize(fieldSize);
        statusComboBox.setPreferredSize(fieldSize);
        
        categoryComboBox.setMinimumSize(fieldSize);
        statusComboBox.setMinimumSize(fieldSize);

        purchasePriceField.setPreferredSize(fieldSize);
        salePriceField.setPreferredSize(fieldSize);

        currentStockField.setPreferredSize(fieldSize);
        minimumStockField.setPreferredSize(fieldSize);
        entryDateField.setPreferredSize(fieldSize);

    }

    /**
     * Crea el panel que contiene los botones de acción del formulario.
     *
     * Incluye los botones para guardar o cancelar la operación.
     */
    private void initActionsPanel() {

        // =========================================================
        // PANEL DE BOTONES
        // =========================================================

        // Crear el panel que contendrá los botones de acción
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));

        // =========================================================
        // BOTÓN CANCELAR
        // =========================================================

        // Crear el botón para cancelar la operación
        cancelButton = new CustomButton("Cancelar", ManagerFonts.BODY, Font.PLAIN);
        cancelButton.setIcon(Icons.cancel(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        cancelButton.setIconTextGap(10);

        // =========================================================
        // BOTÓN GUARDAR
        // =========================================================

        // Crear el botón para guardar el producto
        saveButton = new CustomButton("Guardar", ManagerFonts.BODY, Font.BOLD);
        saveButton.setIcon(Icons.save(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        saveButton.setIconTextGap(10);

        // =========================================================
        // AGREGAR BOTONES AL PANEL
        // =========================================================

        buttonPanel.add(cancelButton);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(saveButton);

        // =========================================================
        // UBICAR EL PANEL EN EL FORMULARIO
        // =========================================================

        GridBagConstraints rules = new GridBagConstraints();
        rules.gridx = 0;
        rules.gridy = 12;
        rules.gridwidth = 4;
        rules.weightx = 1.0;
        rules.fill = GridBagConstraints.HORIZONTAL;
        rules.anchor = GridBagConstraints.EAST;
        rules.insets = new Insets(32, 5, 0, 5);

        // Agregar el panel de botones al panel principal
        mainPanel.add(buttonPanel, rules);

        // =========================================================
        // CONFIGURAR TAMAÑO DE LOS BOTONES
        // =========================================================

        Dimension buttonSize = new Dimension(222, 44);

        cancelButton.setPreferredSize(buttonSize);
        saveButton.setPreferredSize(buttonSize);
    }

    /**
     * Inicializa todos los eventos de la interfaz.
     *
     * Configura las acciones para seleccionar una imagen, guardar el producto y
     * cancelar la operación.
     */
    private void initListeners() {

        // =========================================================
        // EVENTO: SELECCIONAR IMAGEN
        // =========================================================

        selectImageButton.addActionListener(e -> {

            // Crear el selector de archivos
            JFileChooser fileChooser = new JFileChooser();

            // Permitir únicamente archivos de imagen
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Imágenes", "jpg", "png", "jpeg");
            fileChooser.setFileFilter(filter);

            // Mostrar el diálogo de selección
            int result = fileChooser.showOpenDialog(selectImageButton);

            // Si el usuario seleccionó una imagen
            if (result == JFileChooser.APPROVE_OPTION) {

                // Obtener el archivo seleccionado
                selectedImageFile = fileChooser.getSelectedFile();

                // Mostrar la vista previa de la imagen
                setProductImage(selectedImageFile.getAbsolutePath());
            } else {
                // Si el usuario canceló, limpiar la selección
                selectedImageFile = null;
                
                // Mostrar nuevamente la imagen por defecto
                setProductImage(null);
            }
        });

        // =========================================================
        // EVENTO: GUARDAR PRODUCTO
        // =========================================================

        saveButton.addActionListener(e -> {
            // Si el formulario está en modo edición
            if (editMode) {
                presenter.onClickEditProduct(
                        getProductName(),
                        getProductCategoryId(),
                        getProductBrand(),
                        getProductStatus(),
                        getPurchasePrice(),
                        getSalePrice(),
                        getCurrentStock(),
                        getMinimumStock(),
                        getEntryDate(),
                        selectedImageFile,
                        getProductDescription());
            } else {
                // Crear un nuevo producto
                presenter.onClickAddProduct(
                        getProductName(),
                        getProductCategoryId(),
                        getProductBrand(),
                        getProductStatus(),
                        getPurchasePrice(),
                        getSalePrice(),
                        getCurrentStock(),
                        getMinimumStock(),
                        getEntryDate(),
                        selectedImageFile,
                        getProductDescription());
            }
        });

        // =========================================================
        // EVENTO: CANCELAR
        // =========================================================

        cancelButton.addActionListener(e -> dispose());
    }
    
    /**
     * Indica que el código del producto será generado automáticamente por la base
     * de datos.
     */
    public void setAutomaticCode() {
        codeField.setText("Automático");
        codeField.setEditable(false);
        codeField.setFocusable(false);
    }

    /**
     * Muestra la fecha de ingreso en el formulario y bloquea el campo para evitar
     * modificaciones por parte del usuario.
     *
     * @param entryDate fecha que se mostrará en el campo
     */
    public void setEntryDate(String entryDate) {
        // 1. MOSTRAR FECHA
        entryDateField.setText(entryDate);
        // 2. BLOQUEAR EDICIÓN
        entryDateField.setEditable(false);
        // 3. EVITAR QUE RECIBA EL FOCO
        entryDateField.setFocusable(false);
    }

    /**
     * Carga la información de un producto en el formulario.
     *
     * Este método se utiliza cuando la ventana está en modo edición. Los datos del
     * producto seleccionado se muestran en los diferentes componentes del
     * formulario para que el usuario pueda modificarlos.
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
        categoryComboBox.setSelectedItem(presenterManagement.getCategoryById(product.getCategory()));
        // Mostrar la marca
        brandField.setText(product.getBrand());
        // Seleccionar el estado actual
        statusComboBox.setSelectedItem(ProductStatus.fromValue(product.getStatus()));
        // CARGAR PRECIOS
        // Mostrar precio de compra
        purchasePriceField.setText(String.valueOf(product.getPurchasePrice()));
        // Mostrar precio de venta
        salePriceField.setText(String.valueOf(product.getSalePrice()));
        // CARGAR INVENTARIO
        // Mostrar stock actual
        currentStockField.setText(String.valueOf(product.getCurrentStock()));
        // Mostrar stock mínimo
        minimumStockField.setText(String.valueOf(product.getMinimumStock()));
        // CARGAR FECHA DE INGRESO
        // Mostrar fecha de ingreso
        entryDateField.setText(String.valueOf(product.getEntryDate()));
        // CARGAR DESCRIPCIÓN
        // Mostrar descripción detallada
        detailedDescriptionArea.setText(product.getDetailedDescription());
        // CARGAR IMAGEN
        // Mostrar imagen del producto
        setProductImage(product.getImagePath());
        // BLOQUEAR CAMPO CÓDIGO
        // El código no debe modificarse durante la edición
        codeField.setEditable(false);
        // Evitar que el usuario lo seleccione
        codeField.setFocusable(false);
        // BLOQUEAR FECHA DE INGRESO
        entryDateField.setEditable(false);
        // Evitar que el usuario lo seleccione
        entryDateField.setFocusable(false);
    }
    
    public boolean isEditMode() {
        return editMode;
    }

    public void setPresenter(ProductPresenter presenter) {
        this.presenter = presenter;
    };
    

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
    }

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
        return ((ProductStatus) statusComboBox.getSelectedItem()).getValue();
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

}
