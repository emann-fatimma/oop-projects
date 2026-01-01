/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.circletest;

/**
 *
 * @author ooohhh
 */
public class Circle implements GeometricObject {
    protected double radius=1;
    public Circle(double radius){
        this.radius=radius;
    }
    public double getPerimeter(){
    return 2*3.14*radius;
    }
    public double getArea(){
        return 3.14*radius*radius;
    }
    
}
