/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testingcombobox;
import javax.swing.ImageIcon;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JTextField;

/**
 *
 * @author ooohhh
 */
public class ComboBoxFrame extends JFrame{
    private JComboBox<String>imagesJComboBox;
    private JLabel country;
    private JLabel city;
    private String[] countryNames={"Pakistan","Austrailia"};
    private String[] cityNames={"Islamabad","Canberra"};
    private Icon[] icons={
        new ImageIcon(getClass().getResource(countryNames[0])),
        new ImageIcon(getClass().getResource(countryNames[1])),
    };
    public ComboBoxFrame(){
        super("TESTING JCOMBOBOX");
        setLayout(new FlowLayout());
        imagesJComboBox=new JComboBox<String>(countryNames);
        imagesJComboBox.setMaximumRowCount(2);
        imagesJComboBox.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent event){
                if(event.getStateChange()==ItemEvent.SELECTED)
                    country.setIcon(icons[imagesJComboBox.getSelectedIndex()]);
            }
        });
        add(imagesJComboBox);
        country=new JLabel(icons[0]);
        add(country);
    }
}
