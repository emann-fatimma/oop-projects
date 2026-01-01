/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/*
package com.mycompany.paintapp;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
/**
 *
 * @author ooohhh
 
public class PaintApp {

    public static void main(String[] args) {
        paintFrame paint=new paintFrame();
        paint.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        paint.setSize(800, 600);
        paint.setVisible(true);
        
    }
}
*/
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