/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizza;

import java.awt.FlowLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;

/**
 *
 * @author ooohhh
 */
public class PizzaFrame extends JFrame{
    private int mushroom,olive,cheese;
    private int bill;
    private JRadioButton Rbtn1;
    private JRadioButton Rbtn2;
    private JRadioButton Rbtn3;
    private JCheckBox Cb1;
    private JCheckBox Cb2;
    private JCheckBox Cb3;
    private ButtonGroup group;
    private JLabel label;
     public PizzaFrame(){
         super("PIZZA ORDER");
         setLayout(new FlowLayout());
         Rbtn1=new JRadioButton("small");
         Rbtn2=new JRadioButton("medium");
         Rbtn3=new JRadioButton("large");
         add(Rbtn1);
         add(Rbtn2);
         add(Rbtn3);
         group=new ButtonGroup();
         group.add(Rbtn1);
         group.add(Rbtn2);
         group.add(Rbtn3);
         Cb1=new JCheckBox("mushroom");
         Cb2=new JCheckBox("olive");
         Cb3=new JCheckBox("cheese");
         add(Cb1);
         add(Cb2);
         add(Cb3);
         label=new JLabel("Price: ");
         add(label);
         PizzaHandler Handler=new PizzaHandler();
         Rbtn1.addItemListener(Handler);
         Rbtn2.addItemListener(Handler);
         Rbtn3.addItemListener(Handler);
         Cb1.addItemListener(Handler);
         Cb2.addItemListener(Handler);
         Cb3.addItemListener(Handler);
         
         
     }
     public class PizzaHandler implements ItemListener{

        @Override
        public void itemStateChanged(ItemEvent e) {
            if(e.getSource()==Rbtn1){
                bill=0;
                bill=olive+mushroom+cheese;
                bill+=250;
            }
            else if(e.getSource()==Rbtn2){
                bill=0;
                bill=olive+mushroom+cheese;
                bill+=500;
        }
            else if(e.getSource()==Rbtn3){
                bill=0;
                bill=olive+mushroom+cheese;
                bill+=750;
            }
            else if(e.getSource()==Cb1){
                mushroom=50;
               if(e.getStateChange()==1)
                    bill=bill+mushroom;
               else{
                   bill=bill-mushroom;
                   mushroom=0;
               }
               
            }
            else if(e.getSource()==Cb2){
                olive=50;
                if(e.getStateChange()==1)
                    bill=bill+olive;
                else{
                     bill=bill-olive;
                     olive=0;
                        }
            }
            else if(e.getSource()==Cb3){
                cheese=60;
               if(e.getStateChange()==1)
                    bill=bill+cheese;
               else{
                   bill=bill-cheese;
                   cheese=0;
               }
            }
           
            label.setText(String.format("Price: %d", bill));
         
        }
     }
} 

