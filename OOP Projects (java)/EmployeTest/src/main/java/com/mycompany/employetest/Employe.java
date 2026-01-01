/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employetest;

/**
 *
 * @author ooohhh
 */
public class Employe {
    private String name;
    private int empID;
    public Employe(String name,int empID){
        this.name=name;
        this.empID=empID;
    }
    public void setname(String x){
        name=x;
    }
    public void setempID(int x){
        empID=x;
    }
    public String getname(){
        return name;
    }
    public int getempID(){
        return empID;
    }
    public String toString(){
       return String.format("Employee:%s(ID:%d)",name,empID);
    }
}
