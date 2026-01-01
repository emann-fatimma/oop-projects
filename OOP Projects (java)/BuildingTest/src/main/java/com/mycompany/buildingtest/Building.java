/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.buildingtest;

/**
 *
 * @author ooohhh
 */
public class Building {
    private String Name;
    private int Height;
    private int numFloors;
    private Location buildingLocation;
    private int totalBuilding;
    
    
    
    public Building(String Name,int Height, int numFloors){
        this.Name=Name;
        this.Height=Height;
        this.numFloors=numFloors;
    }
     public void setLocation(Location buildingLocation){
        this.buildingLocation=buildingLocation;
    }
     
     
     public boolean getRegistrationStatus(double latitude,double longitude){
         if(numFloors<=20 && Height<300)
             return true;
         else if((numFloors>20 && numFloors<40) && Height>300)
             return true;
         else if ((latitude>30 && latitude<35) && (longitude>40 && longitude<45))
             return true;
        else
             return false;
     }

}
