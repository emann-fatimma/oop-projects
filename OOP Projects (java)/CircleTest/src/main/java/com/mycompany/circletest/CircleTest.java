/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.circletest;
import java.util.ArrayList;

/**
 *
 * @author ooohhh
 */
public class CircleTest {

    public static void main(String[] args) {
        ArrayList <GeometricObject> GO= new ArrayList<>();
        GO.add(new Circle(4));
        GO.add(new Circle(3));
        GO.add(new Circle(7));
        GO.add(new ResizableCircle(6));
        GO.add(new ResizableCircle(11));
        for(GeometricObject i:GO){
            System.out.println(i.getPerimeter());
            System.out.println(i.getArea());
        }
        Circle[] c=new Circle[5];
        ResizableCircle[] r=new ResizableCircle[5];
        int j=0;
        int k=0;
        for(int i=0;i<5;i++){
            if(GO.get(i) instanceof Circle){
                c[j++]=(Circle)GO.get(i);
            }
            else
                r[k++]=(ResizableCircle)GO.get(i);
            }
        }
   }

