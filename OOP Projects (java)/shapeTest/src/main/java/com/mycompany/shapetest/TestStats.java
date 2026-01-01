/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shapetest;

import java.util.ArrayList;

/**
 *
 * @author ooohhh
 */
public class TestStats {
      public static void printStats(Stats x){
             System.out.println(x.computeArea());
             x.reset();
         }
     public static void main(String[] args) {
       ArrayList <Stats> s=new ArrayList<>();

       s.add(new Rectangle());
       s.add(new Square());
       s.add(new Country());
       for(Stats i:s){
           printStats(i);
       }
     }
}
