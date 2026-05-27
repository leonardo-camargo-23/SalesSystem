package com.uptc.camargo.siaucho.view.components;

import javax.swing.JMenuItem;

import com.uptc.camargo.siaucho.view.theme.ManagerFonts;

public class CustomJMenuItem extends JMenuItem {

    public CustomJMenuItem(String text, int style, float size) {
        super(text);
        setFont(ManagerFonts.getCurrentFont().deriveFont(style, size));
    }

}
