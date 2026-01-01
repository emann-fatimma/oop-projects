/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.textfieldframe;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
/**
 *
 * @author ooohhh
 */
public class field extends JFrame{
    private JTextField textfield;
    private JButton Button;
    private JLabel label1;
    private JLabel label2;
    private JPasswordField passwordfield;
    
    public field(){
        super("My GUI");
        setLayout(new FlowLayout());
        Button=new JButton("Button Button...");
        add(Button);
        label1=new JLabel("Username:");
        add(label1);
        textfield=new JTextField(15);
        add(textfield);
        label2=new JLabel("Password:");
        add(label2);
        passwordfield=new JPasswordField("Hidden Text");
        add(passwordfield);
        TextFieldHandler Handler=new TextFieldHandler();
        Button.addActionListener(Handler);
        
    }
    public class TextFieldHandler implements ActionListener{
        public void actionPerformed(ActionEvent event){
            String string="";
            string = String.format("/t%s/n/t&s", textfield.getText(),passwordfield.getText());
            JOptionPane.showMessageDialog(null, string);
        }
    } 
   
    
}
