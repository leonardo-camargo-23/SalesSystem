package com.uptc.camargo.siaucho.view.components;

import javax.swing.JMenuItem;

import com.uptc.camargo.siaucho.view.theme.Colors;
import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomJMenuItem extends JMenuItem {

    public CustomJMenuItem(String text, int style, int size) {
        super(text);
        this.setBackground(Colors.COLOR_WHITE);
        setFont(ManagerFonts.build(style, size));;
    }

}
