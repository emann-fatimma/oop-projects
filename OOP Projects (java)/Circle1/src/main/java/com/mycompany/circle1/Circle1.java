/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.circle1;

/**
 *
 * @author ooohhh
 */
public class Circle1 {

    public static void main(String[] args) {
        TestingCircle c = new TestingCircle(); 
        c.setRadius(5.0);
        System.out.println("Area : "+c.area());
        System.out.println("Perimeter : "+c.perimeter());
       c.displayCircle();
    
    }
}
