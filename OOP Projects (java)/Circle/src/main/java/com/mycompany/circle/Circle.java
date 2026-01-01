
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.circle;

/**
 *
 * @author ooohhh
 */


public class Circle {

    private double radius;
    public void setRadius(double radius){
        this.radius=radius;
        
    }
    public double getRadius(){
        return radius;
    }
    public double area(){
        return 3.14*radius*radius;
    }
    public double perimeter(){
        return 2*3.14*radius;
    }
}