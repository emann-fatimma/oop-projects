/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agecalculator;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 *
 * @author ooohhh
 */
public class AgeFrame extends JFrame {
    private static double day,month,year,total,current;
    private JLabel label1;
    private JLabel label2;
    private JLabel label3;
    private JLabel label4;
    private JLabel label5;
    private JLabel label6;
    private JLabel label7;
    private JLabel label8;
    private JLabel label9;
    private JTextField field1 ;
    private JTextField field2;
    private JTextField field3;
    private JRadioButton Rbtn;
    private JButton button1;
    private JButton button2;
    private JComboBox combo1;
    private JComboBox combo2;
    private JComboBox combo3;
    private Integer[] Days={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31};
    private Integer[] Months={1,2,3,4,5,6,7,8,9,10,11,12};
    private Integer[] Years={2000,2001,2002,2003,2004,2005,2006,2007,2008,2009,2010,2011,2012,2013,2014,2015,2016,2017,2018,2019,2020,2021,2022,2023};
    
    public AgeFrame(){
        super("AGE CALCULATOR");
        setLayout(new FlowLayout());
        label1=new JLabel("Date of Birth");
        add(label1);
        label2=new JLabel("Day ");
        add(label2);
        combo1=new JComboBox(Days);
        add(combo1);
        label3=new JLabel("Months");
        add(label3);
        combo2=new JComboBox(Months);
        add(combo2);
        label4=new JLabel("Years");
        add(label4);
        combo3=new JComboBox(Years);
        add(combo3);
        label5=new JLabel("To");
        add(label5);
        label6=new JLabel("Day");
        add(label6);
        field1=new JTextField(6);
        add(field1);
        label7=new JLabel("Month");
        add(label7);
        field2=new JTextField(6);
        add(field2);
        label8=new JLabel("Year");
        add(label8);
        field3=new JTextField(6);
        add(field3);
        Rbtn=new JRadioButton("Include end date in calculation");
        add(Rbtn);
        button1=new JButton("Calculate");
        add(button1);
        button2=new JButton("Reset");
        add(button2);
        label9=new JLabel("Your Age");
        add(label9);
       ButtonHandler Handler=new ButtonHandler();
       
       button1.addActionListener(Handler);
       button2.addActionListener(Handler);
        
    }
    public class ButtonHandler implements ActionListener{
 
            @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()==button1){
                day=combo1.getSelectedIndex();
                day++;
                month=combo2.getSelectedIndex();
                month++;
                year=combo3.getSelectedIndex();
                year=year+2000;
                total=day+month*30.4375+year*365.25;
                day=Integer.parseInt(field1.getText());
                month=Integer.parseInt(field2.getText());
                year=Integer.parseInt(field3.getText());
                current=day+month*30.4375+year*365.25;
                total=current-total;
                year=total/365.25;
                month=total%365.25/30.4375;
                day=total%365.25%30.4375;
                label9.setText(String.format("Your Age : %.0f years, %.0f months and %.0f days", year,month,(Rbtn.isSelected()?day:--day)));
            }
            else
            {
                label9.setText("Your Age ");
                field1.setText(" ");
                field2.setText(" ");
                field3.setText(" ");
            }
        }

      
        
    }
    
}
