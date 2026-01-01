/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hhhhhhhh;

/**
 *
 * @author ooohhh
 */
public class Building {
    public class Building1 {
    public String Name;
    private int Height;
    private int numFloors;
    private Location1 buildingLocation;
    public static int totalBuilding;
    
    
    public Building(String Name,int Height,int numFloors){
        this.Height=Height;
        this.Name=Name;
        this.numFloors=numFloors;
        buildingLocation.latitude=20.5;
        buildingLocation.longitude=50.0;
        totalBuilding++;
    }
    public void setLocation(double x,double y){
       buildingLocation.latitude=x;
       buildingLocation.longitude=y;   
    }
    public boolean getRegistrationStatus(){
        if(Height<300&&numFloors<20)
            return true;
        else if(Height>300&&(numFloors>=25&&numFloors<=40))
                return true;
        else if(buildingLocation.latitude>=30.0&&buildingLocation.latitude<=35.0&&buildingLocation.longitude>=40&&buildingLocation.longitude<=45)
            return true;
        else
            return false;
    }
}
}
