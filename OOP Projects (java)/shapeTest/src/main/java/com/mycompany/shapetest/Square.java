/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shapetest;

/**
 *
 * @author ooohhh
 */
public class Square extends Rectangle {
     public Square(){
    super();
    System.out.println("In square no argument constructor");
}
    public Square(double side){
        super(side,side);
         System.out.println("In square no argument constructor");
    }
    public Square(double side,String color,boolean filled){
        super(side,side,color,filled);
         System.out.println("In square no argument constructor");
    }
    public void setside(double side){
        setlen(side);
        setwid(side);
    }
    
    public double getside(){
        return getwidth();
    }
    public void setlen(double side){
        super.setlength(side);
    }
    public void setwid(double side){
        super.setwidth(side);
    }
    public String toString(){
        return String.format("%s%nSide of Square: %f",super.toString(),getside());
    }
}
