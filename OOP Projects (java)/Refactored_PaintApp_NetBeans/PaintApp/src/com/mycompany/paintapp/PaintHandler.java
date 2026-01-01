package com.mycompany.paintapp;

import com.mycompany.paintapp.strategy.ColorStrategy;
import com.mycompany.paintapp.strategy.FixedColorStrategy;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseAdapter;
import javax.swing.JButton;

public class PaintHandler extends MouseMotionAdapter implements ActionListener, java.awt.event.MouseListener {
    private DrawingCanvas canvas;
    private int x, y;

    public PaintHandler(DrawingCanvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        canvas.drawLine(e.getX(), e.getY());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ColorStrategy strategy = new FixedColorStrategy(((JButton) e.getSource()).getBackground());
        canvas.changeColor(strategy.getColor());
    }

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) { x = e.getX(); y = e.getY(); }
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}