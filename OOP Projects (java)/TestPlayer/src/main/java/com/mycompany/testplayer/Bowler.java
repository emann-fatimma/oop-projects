/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testplayer;

/**
 *
 * @author ooohhh
 */
public class Bowler extends Player {
    //FA22-BSE-123          MUHAMMAD ZOHAIB YAR KHAN
private int totalWickets;

public Bowler(String playerID,String name,boolean status,int totalWickets){
    super(playerID,name,status);
    this.totalWickets=totalWickets;
}
public void setTotalWickets(int wickets){
    totalWickets=wickets;
}
public int getTotalWickets(){
    return totalWickets;
}
    @Override
    public double playerAverage() {
        if(totalWickets<0)
        throw new IllegalArgumentException("Invalid information"); 
        else
            return (double)totalWickets/getTotalMatches();
    }
     public String toString(){
        return String.format("%s \nTotal Wickets:%d ",super.toString(),totalWickets);
    }
}
