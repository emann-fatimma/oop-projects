/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testplayer;

/**
 *
 * @author ooohhh
 */
public abstract class Player {
    //FA22-BSE-123          MUHAMMAD ZOHAIB YAR KHAN
    private String playerID;
    private String name;
    private boolean status;
    private static int totalMatches;
    public abstract double playerAverage();
    
    public Player(String playerID,String name,boolean status){
       this.playerID=playerID;
       this.name=name;
       this.status=status;
       totalMatches++;
    }
    public void setPlayerID(String id){
        playerID=id;
    }
    public void setName(String n){
        name=n;
    }
    public void Status(boolean s){
        status=s;
    }
    public void setTotalMatches(int tm){
        totalMatches=tm;
    }
    public String getPlayerID(){
        return playerID;
    }
    public String getName(){
        return name;
    }
    public boolean getStatus(){
        return status;
    }
    public int getTotalMatches(){
        return totalMatches;
    }
    public String toString(){
        return String.format("Player ID:%s \nPlayer Name:%s \nPlayer Status:%s",playerID,name,(status)?"Batsman":"Bowler");
    }
}
