/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shapetest;

/**
 *
 * @author ooohhh
 */
public class ShapeTest {

    public static void main(String[] args) {
        Rectangle R1=new Rectangle();
        Rectangle R2= new Rectangle(8,11.3);
        Rectangle R3=new Rectangle(6.6,9.3,"blue",true);
        Square S1=new Square();
        Square S2= new Square(5);
        Square S3=new Square(7.9,"orange",false);
        Shape[] shape=new Shape[6];
        shape[0]=R1;
        shape[1]=R2;
        shape[2]=R3;
        shape[3]=S1;
        shape[4]=S2;
        shape[5]=S3;
        for(Shape i:shape){
            System.out.println(i);
            System.out.println("Area:"+i.getArea());
            System.out.println("Perimeter"+i.getPerimeter());
            
        }
    }
}
