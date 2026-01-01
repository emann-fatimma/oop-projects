/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testbuilding;
import java.util.ArrayList;

public class TestBuilding {

    public static void main(String[] args) {
        ArrayList<Building1> AB=new ArrayList<>();
        
       
       Building1 b1=new Building1("OOP HOME",250,15);
       b1.setLocation(33.5,42);
       Building1 b2=new Building1("Informa Heights",400,20);
       b2.setLocation(34,44);
       AB.add( b1);
       AB.add(b2);
       AB.contains(b1);
       for(Building1 i:AB){
           if(i.getRegistrationStatus()==true)
          System.out.println( i.Name+" is registered with LDA");
           else
               System.out.println(i.Name+" is not registered with LDA");
         
       }
       System.out.println("Total Buildings: "+AB.get(1).totalBuilding);
    }
}
