/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shapetest;

/**
 *
 * @author ooohhh
 */
public abstract class Shape implements Stats {
    private String color="red";
    private boolean filled=true;
    public Shape(){
        color="green";
        filled=true;
    }
    public Shape(String color,boolean filled){
        this.color=color;
        this.filled=filled;
    }
   public void setColor(String x){
       color=x;
   }
   public String getColor(){
       return color;
   }
   public void setFilled(boolean x){
       filled=x;
   }
   public boolean isFilled(){
       return filled;
   }
    @Override
   public String toString(){
        return String.format("A <<%s>> Shape with<<%s>> color.",(isFilled()?"Filled":"not filled"),color);
   }
   public double getArea(){
       System.out.println("We can't calculate the area");
       return 0;
   }
   public double getPerimeter(){
       System.out.println("we can't calculate the perimeter");
       return 0;
   }
   public abstract double computeArea();
   public abstract void reset();
    String units="sq.km";
}
