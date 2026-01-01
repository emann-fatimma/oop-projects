/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itemstester;

/**
 *
 * @author ooohhh
 */
public class PrescriptionItem extends Item{
    private int potency;
    private int dose;
    private int currentStatus;
    
    public PrescriptionItem(int potency,int dose){
        super(id,name);
       this.potency=potency;
       this.dose=dose;
       currentStatus=1;
    }
public void setCurrentStatus(int currentStatus){
    this.currentStatus=currentStatus;
}
public int getCurrentStatus(){
    return currentStatus;
}
    @Override
    public void reset() {
       setCurrentStatus(1);
    }

    @Override
    public void changeState() {
        if(getCurrentStatus()==1){
           setCurrentStatus(2);
        }
        else if(getCurrentStatus()==2){
            setCurrentStatus(3);
        }
        else if(getCurrentStatus()==3){
            setCurrentStatus(1);
        }
    }
}
