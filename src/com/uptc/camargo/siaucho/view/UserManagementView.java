package com.uptc.camargo.siaucho.view;

import java.awt.BorderLayout;
import java.awt.Color;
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
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import com.uptc.camargo.siaucho.model.UserModel;
import com.uptc.camargo.siaucho.presenter.UserManagementPresenter;
import com.uptc.camargo.siaucho.view.components.CustomButton;
import com.uptc.camargo.siaucho.view.components.CustomTextField;
import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.Icons;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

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
        principalPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // PANEL SUPERIOR //

        topPanel = new JPanel(new BorderLayout(10, 10));

        // SEARCH FIELD //

        searchField = new CustomTextField(
                ManagerFonts.BODY,
                Colors.COLOR_CHARCOAL_GRAY,
                Colors.COLOR_WHITE,
                Font.PLAIN
        );
        searchField.setPreferredSize(new Dimension(250, 40));

        Color iconColor = UIManager.getColor("Button.foreground");
        // BOTÓN AGREGAR //

        addButton = new CustomButton(
                "Agregar usuario",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        addButton.setIcon(Icons.addUser(iconColor, ManagerFonts.BODY));
        addButton.setIconTextGap(10);
        addButton.setPreferredSize(new Dimension(250, 40));

        // BOTÓN BUSCAR //

        searchButton = new CustomButton(
                "",
                ManagerFonts.BODY,
                Colors.COLOR_WHITE,
                Colors.COLOR_OLIVE_GREEN,
                Font.BOLD
        );
        searchButton.setIcon(Icons.search(iconColor, ManagerFonts.BODY));
        searchButton.setPreferredSize(new Dimension(60, 40));

        // PANEL IZQUIERDO //

        leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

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

    public void initVentana() {
        setTitle("Gestión de usuarios");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);
        setLocationRelativeTo(null);
    }

    public void createTable() {
        String[] columns = {
                "Usuario",
                "Contraseña",
                "Rol",
                "Estado"
        };
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);
        userTable.setRowHeight(50);

        // FUENTES //

        userTable.getTableHeader().setFont(ManagerFonts.build(Font.BOLD, ManagerFonts.BODY));
        userTable.setFont(ManagerFonts.build(Font.PLAIN, ManagerFonts.BODY));

        // ANCHOS //

        userTable.getColumnModel().getColumn(0).setPreferredWidth(200); // username
        userTable.getColumnModel().getColumn(1).setPreferredWidth(200); // password
        userTable.getColumnModel().getColumn(2).setPreferredWidth(120); // role
        userTable.getColumnModel().getColumn(3).setPreferredWidth(100); // status

        scrollPane = new JScrollPane(userTable);
        
    }

    /**
     * carga usuarios en la tabla
     */
    public void loadTable(ArrayList<UserModel> users) {
        DefaultTableModel model = (DefaultTableModel) userTable.getModel();
        model.setRowCount(0);
        for (UserModel user : users) {
            model.addRow(new Object[]{
                    user.getUserName(),
                    user.getPassword(),
                    user.getRole(),
                    user.getStatus()
            });
        }
    }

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
                        String userName = (String) userTable.getValueAt(row, 0);
                        presenter.editUser(userName);
                    }
                }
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
