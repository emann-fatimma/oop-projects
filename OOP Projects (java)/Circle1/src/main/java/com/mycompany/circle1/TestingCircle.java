/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.circle1;

/**
 *
 * @author ooohhh
 */
public class TestingCircle {
    private double radius;
    private String color; 
    public TestingCircle(){
        radius=3.00;
        color="red";
    }
    public TestingCircle(double rad){
        radius=rad;
        color="red";
    }
    public TestingCircle(TestingCircle cr){
        radius=cr.getRadius();
        color=cr.getColor();
    }
    public TestingCircle(double rad, String col){
        radius=rad;
        color=col;
    }
    public void displayCircle(){
        System.out.println("Radius: "+getRadius());
        System.out.println("Color: "+getColor());
        System.out.println("Perimeter: "+perimeter());
        System.out.println("Area: "+area());        
    }
    public void setRadius(double radius){
        this.radius=radius;
        
    }
    public double getRadius(){
        return radius;
    }
    public void setColor(String color){
        this.color=color;
    }
    public String getColor(){
        return color;
    }
    public double area(){
        return 3.14*radius*radius;
    }
    public double perimeter(){
        return 2*3.14*radius;
    }
    
}
