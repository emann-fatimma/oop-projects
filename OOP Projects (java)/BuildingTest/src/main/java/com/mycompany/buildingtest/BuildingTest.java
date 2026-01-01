/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.buildingtest;

/**
 *
 * @author ooohhh
 */
public class BuildingTest {

    public static void main(String[] args) {
        String[] building;
        Building b1=new Building("OOP HOME",200,15);
        Building b2=new Building("Informa Heights",400,23);
            Building[] arr={b1,b2};
       if(b1.getRegistrationStatus(33.5, 42)==true){
           System.out.println("OOP Home is registered with LDA");
       }
       else
           System.out.println("OOP Home is not registered with LDA");
        if(b2.getRegistrationStatus(34, 44)==true)
              System.out.println("Informa Heights is registered with LDA");
        else
            System.out.println("Informa Heights is not registered with LDA");
        
   
    }
}
