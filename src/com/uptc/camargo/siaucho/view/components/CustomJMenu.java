package com.uptc.camargo.siaucho.view.components;

import javax.swing.JMenu;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomJMenu extends JMenu {

    public CustomJMenu(String text, int style, int size) {
        super(text);
        this.setForeground(Colors.COLOR_WHITE);
        setFont(ManagerFonts.getCurrentFont().deriveFont(style, (float) size));
    }

}
