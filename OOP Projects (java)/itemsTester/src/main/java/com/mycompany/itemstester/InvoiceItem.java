/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itemstester;

/**
 *
 * @author ooohhh
 */
public class InvoiceItem extends Item {
    private double price;
    private int quantity;
    private double discount;
    private boolean Availability;
    
    public InvoiceItem(double price,int quantity){
        super(id,name);
        this.price=price;
        this.quantity=quantity;
        discount=0;
        Availability=true;
    }
    public void setDiscount(double discount){
        this.discount=discount;
    }

    @Override
    public void reset() {
        Availability=true;
    }

    @Override
    public void changeState() {
        if(Availability==true){
            Availability=false;
        System.out.println(Availability ?"Available" : "UnAvailable");
        }
        else{
            Availability=true;
            System.out.println(Availability ?"Available" : "UnAvailable");
        }
    }
    public double computePrice(){
       price=quantity*price;
       price=price-price*discount/100;
       return price;
    }
    public String toString(){
        return String.format("%s \n Price: %2f\tQuantity: %d\tTotal: %2f(@%2f % discount",super.toString(),quantity,computePrice(),discount );
    }
}
