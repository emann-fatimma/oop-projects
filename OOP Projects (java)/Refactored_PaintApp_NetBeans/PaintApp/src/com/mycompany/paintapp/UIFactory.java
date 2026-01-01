package com.mycompany.paintapp;

import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionListener;

public class UIFactory {
    public static JPanel createColorButtonPanel(ActionListener handler) {
        JPanel panel = new JPanel(new FlowLayout());
        Color[] colors = {Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.PINK, Color.MAGENTA};

        for (Color color : colors) {
            JButton button = new JButton();
            button.setBackground(color);
            button.addActionListener(handler);
            panel.add(button);
        }

        return panel;
    }
}