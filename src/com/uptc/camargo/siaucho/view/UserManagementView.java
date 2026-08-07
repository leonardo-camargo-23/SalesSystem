package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.presenter.UserManagementPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;
import com.uptc.camargo.siaucho.view.theme.ThemeManager;

public class UserManagementView extends JFrame {

    // Presenter encargado de la lógica de usuarios
    private UserManagementPresenter presenter;

    // PANELES PRINCIPALES //

    private JPanel principalPanel;
    private JPanel topPanel;
    private JPanel leftPanel;

    // COMPONENTES DE BÚSQUEDA //

    private CustomTextField searchField;
    private CustomButton searchButton;
    private CustomButton addButton;

    // TABLA DE USUARIOS //

    private JTable userTable;
    private JScrollPane scrollPane;

    public UserManagementView() {

        initVentana();

        // PANEL PRINCIPAL //

        principalPanel = new JPanel(new BorderLayout(15, 15));
        principalPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // PANEL SUPERIOR //

        topPanel = new JPanel(new BorderLayout(10, 10));

        // SEARCH FIELD //

        searchField = new CustomTextField(ManagerFonts.BODY, Font.PLAIN);
        searchField.setPreferredSize(new Dimension(260, 44));

        // BOTÓN AGREGAR //

        addButton = new CustomButton("Agregar usuario", ManagerFonts.BODY, Font.BOLD);
        addButton.setIcon(Icons.addUser(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        addButton.setIconTextGap(10);
        addButton.setPreferredSize(new Dimension(270, 44));

        // BOTÓN BUSCAR //

        searchButton = new CustomButton("", ManagerFonts.BODY, Font.BOLD);
        searchButton.setIcon(Icons.search(ThemeManager.getColors().getButtonForegroundColor(), ManagerFonts.SUBTITLE));
        searchButton.setPreferredSize(new Dimension(60, 44));

        // PANEL IZQUIERDO //

        leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

        leftPanel.add(searchField);
        leftPanel.add(searchButton);

        // ORGANIZACIÓN //

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(addButton, BorderLayout.EAST);

        principalPanel.add(topPanel, BorderLayout.NORTH);

        // TABLA //

        this.createTable();

        // EVENTOS //

        this.initListeners();

        principalPanel.add(scrollPane, BorderLayout.CENTER);

        add(principalPanel);
    }

	/**
	 * Configura las propiedades principales de la ventana.
	 *
	 * Define el título, tamaño, posición, comportamiento al cerrarse y evita que el
	 * usuario pueda redimensionarla.
	 */
    public void initVentana() {
        setTitle("Gestión de usuarios");
        setSize(1000, 700);
        setMinimumSize(new Dimension(800, 500));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(true);
        setLocationRelativeTo(null);
    }

	/**
	 * Crea la tabla de usuarios.
	 *
	 * La tabla muestra la información básica de los usuarios. Internamente almacena
	 * el identificador (ID) de cada usuario, el cual permanece oculto y se utiliza
	 * para operaciones como edición y eliminación.
	 */
	public void createTable() {

		String[] columns = { "ID", "Usuario", "Rol", "Estado" };

		DefaultTableModel model = new DefaultTableModel(columns, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		userTable = new JTable(model);
		userTable.setRowHeight(50);

		// FUENTES //

		userTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
		userTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));

		// OCULTAR COLUMNA ID //

		userTable.getColumnModel().getColumn(0).setMinWidth(0);
		userTable.getColumnModel().getColumn(0).setMaxWidth(0);
		userTable.getColumnModel().getColumn(0).setWidth(0);

		// ANCHOS //

		userTable.getColumnModel().getColumn(1).setPreferredWidth(300); // Usuario
		userTable.getColumnModel().getColumn(2).setPreferredWidth(180); // Rol
		userTable.getColumnModel().getColumn(3).setPreferredWidth(120); // Estado

		scrollPane = new JScrollPane(userTable);
	}

	/**
	 * Carga la información de los usuarios en la tabla.
	 *
	 * El identificador de cada usuario se almacena en una columna oculta para
	 * facilitar operaciones posteriores como edición o eliminación.
	 *
	 * @param users lista de usuarios a mostrar.
	 */
	public void loadTable(ArrayList<UserModel> users) {

	    DefaultTableModel model = (DefaultTableModel) userTable.getModel();
	    model.setRowCount(0);

	    for (UserModel user : users) {
	        model.addRow(new Object[] {
	                user.getId(),
	                user.getUserName(),
	                user.getRole(),
	                user.getStatus()
	        });
	    }
	}
	
	/**
	 * Registra todos los eventos de la ventana.
	 *
	 * Se encarga de asociar las acciones de los botones, la búsqueda de usuarios y
	 * la apertura del formulario de edición mediante doble clic sobre la tabla.
	 */
    public void initListeners() {

        // AGREGAR USUARIO
        addButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.addUserView();
            }
        });

        // BUSCAR USUARIO
        searchButton.addActionListener(e -> {
            if (presenter != null) {
                presenter.searchUser();
            }
        });

        // DOBLE CLICK PARA EDITAR
        userTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = userTable.getSelectedRow();
                    if (row != -1) {
                        int id = (Integer) userTable.getValueAt(row, 0);
                        presenter.editUser(id);
                    }
                }
            }
        });
        
        //ENTER PARA BUSCAR
        searchField.addActionListener(e -> {
            if (presenter != null) {
                presenter.searchUser();
            }
        });
        
    }

    public String getSearchText() {
        return searchField.getText().trim();
    }

    public void setPresenter(UserManagementPresenter presenter) {
        this.presenter = presenter;
    }

}
