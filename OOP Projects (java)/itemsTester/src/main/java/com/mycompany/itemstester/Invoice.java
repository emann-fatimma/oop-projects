/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itemstester;

import java.util.ArrayList;

/**
 *
 * @author ooohhh
 */
public class Invoice {
    private ArrayList<InvoiceItem> arr=new ArrayList<>();
    public Invoice(ArrayList<InvoiceItem>arr){
        this.arr=arr;
    }
    public void addItem(InvoiceItem i){
        arr.add(i);
    }
    public void show(){
        for(InvoiceItem i:arr){
            System.out.println(i);
        }
    }
}
