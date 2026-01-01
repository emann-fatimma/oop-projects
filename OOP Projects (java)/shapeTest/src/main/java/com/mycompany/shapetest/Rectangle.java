/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shapetest;

/**
 *
 * @author ooohhh
 */
public class Rectangle extends Shape {
    private double length;
    private double width;
    public Rectangle(){
        super();
        System.out.println("In rectangle no argument constructor");
        length=1.0;
        width=1.0;
    }
    public Rectangle(double width,double length){
        super();
        System.out.println("In rectangle 2 argument constructor");
        this.width=width;
        this.length=length;
    }
    public Rectangle(double width,double length,String color,boolean filled){
        super(color,filled);
        System.out.println("In rectangle 4 argument constructor");
        this.width=width;
        this.length=length;
         }
    public void setwidth(double x){
        width=x;
    }
    public void setlength(double x){
        length=x;
    }
    public double getlength(){
        return length;
    }
    public double getwidth(){
        return width;
    }
    @Override
    public double getArea(){
        return length*width;
    }
    @Override
    public double getPerimeter(){
        return 2*length+2*width;
    }
    public String toString(){
        return String.format("A Rectangle with width=%f and length= %f, which is a subclass of %s",width,length,super.toString());
    }
   public double computeArea(){
       System.out.println("Area="+getArea()+units);
       return getArea();
   };
   public void reset(){
       width=0;
       length=0;
   };
}
