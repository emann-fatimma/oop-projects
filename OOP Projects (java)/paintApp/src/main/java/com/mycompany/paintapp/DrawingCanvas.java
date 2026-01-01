package com.mycompany.paintapp;

import com.mycompany.paintapp.observer.CanvasObserver;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class DrawingCanvas extends JPanel {
    private int x, y;
    private Color currentColor = Color.BLACK;
    private final List<CanvasObserver> observers = new ArrayList<>();

    public DrawingCanvas() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.WHITE);
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
            }
        });
    }

    public void drawLine(int newX, int newY) {
        Graphics g = getGraphics();
        g.setColor(currentColor);
        g.drawLine(x, y, newX, newY);
        x = newX;
        y = newY;
    }

    public void changeColor(Color c) {
        this.currentColor = c;
        notifyColorChange();
    }

    public void addObserver(CanvasObserver o) {
        observers.add(o);
    }

    private void notifyColorChange() {
        for (CanvasObserver o : observers) {
            o.onColorChange(currentColor);
        }
    }
}