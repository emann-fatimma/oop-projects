/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itemstester;

/**
 *
 * @author ooohhh
 */
public abstract class Item implements StateManager{
    private int id;
    private String name;
    public Item(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int getID(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String toString(){
        return String.format("Item Name: %s (%d)", name,id);
    }

    @Override
    public abstract void reset();

    @Override
    public abstract void changeState();
}
