package com.mycompany.paintapp;

import com.mycompany.paintapp.strategy.FixedColorStrategy;
import com.mycompany.paintapp.strategy.ColorStrategy;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.FlowLayout;

public class PaintFrame extends javax.swing.JFrame {
    private DrawingCanvas canvas;
    private JPanel panel1;

    public PaintFrame() {
        super("PAINT APP");
        setLayout(new BorderLayout());

        canvas = new DrawingCanvas();
        PaintHandler handler = new PaintHandler(canvas);
        
        panel1 = UIFactory.createColorButtonPanel(handler);
        add(panel1, BorderLayout.NORTH);
        
        add(canvas, BorderLayout.CENTER);

        canvas.addMouseMotionListener(handler);
        canvas.addMouseListener(handler);
    }
}