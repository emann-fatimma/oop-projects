/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.distancetest;

/**
 *
 * @author ooohhh
 */
public class Distance {
    private int inches;
    private int feet;
    public Distance(){
        inches=6;
        feet=6;
    }
    public Distance(int inches,int feet){
        this.inches=inches;
        this.feet=feet;
        }
    public void addinches(int inches){
        if(this.inches==12)
            feet=feet+1;
        else
            this.inches=this.inches+inches%12;
        
    }
    public void printDistance(){
         System.out.println("The distance is:"+feet+"\""+inches+"\"");
    }
}
