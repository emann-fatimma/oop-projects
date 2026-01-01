/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testplayer;

/**
 *
 * @author ooohhh
 */
public class Batsman extends Player {
    //FA22-BSE-123          MUHAMMAD ZOHAIB YAR KHAN
private int totalRun;

public Batsman(String playerID,String name, boolean status,int totalRun){
    super(playerID,name,status);
    this.totalRun=totalRun;
}
public void setTotalRun(int runs){
    totalRun=runs;
}
public int getTotalRun(){
    return totalRun;
}
    @Override
    public double playerAverage() {
        if(totalRun<0){
        throw new IllegalArgumentException("Invalid Information"); 
        }
        else
            return (double)totalRun/getTotalMatches();
        }
    public String toString(){
        return String.format("%s \nTotal Runs:%d ",super.toString(),totalRun);
    }
    
}
