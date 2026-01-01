/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shapetest;

import java.util.ArrayList;

/**
 *
 * @author ooohhh
 */
public class Country implements Stats {
    private String name;
    private int[] provincesAreas;
    private ArrayList <Integer> statesAreas;
    @Override
    public double computeArea(){
        double area=0;
        for(int i=0;i<provincesAreas.length;i++){
            area+=provincesAreas[i];
        }
        for(Integer j:statesAreas){
            area+=j;
        }
        return area;
    }
    public void reset(){
         for(int i=0;i<provincesAreas.length;i++){
          provincesAreas[i]=0;
         }
         for(Integer j:statesAreas){
             j=0;
         }

    }
    
    
    
}
