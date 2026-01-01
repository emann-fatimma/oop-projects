package com.mycompany.paintapp;

import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        PaintFrame frame = new PaintFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setVisible(true);
    }
}