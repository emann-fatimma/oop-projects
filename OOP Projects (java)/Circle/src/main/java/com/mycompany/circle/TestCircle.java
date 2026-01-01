package com.mycompany.circle;


public class TestCircle {
    public static void main(String[] args){
       Circle c = new Circle(); 
        c.setRadius(5.0);
        System.out.println("Area : "+c.area());
        System.out.println("Perimeter : "+c.perimeter());
    }
}
