/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelapp;
import javax.swing.ImageIcon;
import java.awt.event.ItemListener;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionEvent;
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
/**
 *
 * @author ooohhh
 */
public class TravelAppFrame extends JFrame {
    private JLabel DCity;
    private JLabel Class;
    private JLabel ACity;
    private JLabel seats;
    private JTextField field1;
    private JTextField field2;
    private JTextField field3;
    private JButton compute;
    private JRadioButton economy;
    private JRadioButton AC;
    private ButtonGroup group;
    private JComboBox<String>cities;
    private DefaultComboBoxModel model1;
    private DefaultComboBoxModel model2;
    private String[] ac={"Islamabad","Muree","Multan"};
    private String[] Economy={"Gujrat","Gujranwala","Faisalabad"};
    
    public TravelAppFrame(){
    setLayout(new FlowLayout());
    DCity=new JLabel("Departure City:");
    add(DCity);
    field1=new JTextField("Lahore");
    field1.setEditable(false);
    add(field1);
    Class=new JLabel("Class");
    add(Class);
    economy=new JRadioButton("Economy",false);
    add(economy);
    AC=new JRadioButton("AC",false);
    add(AC);
    group=new ButtonGroup();
    group.add(economy);
    group.add(AC);
    ACity=new JLabel("Arrival City:");
    add(ACity);
     cities=new JComboBox<>();
    add(cities);
    seats=new JLabel("Total Seats:");
    add(seats);
    field2=new JTextField(4);
    add(field2);
    compute=new JButton("Compute Fare");
    add(compute);
    field3=new JTextField(10);
    add(field3);
    
    
    ButtonHandler Handler=new ButtonHandler();
    economy.addItemListener(Handler);
    AC.addItemListener(Handler);
    compute.addActionListener(Handler);
}
    
    public class ButtonHandler implements ActionListener,ItemListener{

       
        public void actionPerformed(ActionEvent event) {
            int fare;
            if(cities.getModel()==model1){
            if(cities.getSelectedIndex()==0){
                fare=500;
            }
            else if(cities.getSelectedIndex()==1)
                fare=700;
            else 
                fare=1000;
                
        }
            else{
                 if(cities.getSelectedIndex()==0){
                fare=300;
            }
            else if(cities.getSelectedIndex()==1)
                fare=600;
            else 
                fare=900;

            }
            fare=fare*Integer.parseInt(field2.getText());
            field3.setText(String.format("%d", fare));
        }

        @Override
        public void itemStateChanged(ItemEvent event) {
            if(event.getSource()==economy){
                model1=new DefaultComboBoxModel<String>(Economy);
                cities.removeAllItems();
                cities.setModel(model1);
                
            }
            else
            {
                model2=new DefaultComboBoxModel<String>(ac);
                cities.removeAllItems();
                cities.setModel(model2);
            }
        }
    }}

      
    
     

