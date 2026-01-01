/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testanimal;

/**
 *
 * @author ooohhh
 */
public class Frog extends Animal{
     @Override
     public void move(){
        System.out.println("Jumping");
    }
     @Override
     public String toString(){
          System.out.println(super.toString());
       return String.format("you are better than fish and bird"); 
    }
}
