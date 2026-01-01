/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeetest;

/**
 *
 * @author ooohhh
 */
public class PieceWorker extends Employee {
     private double wage;
    private double pieces;
    public PieceWorker(String firstName, String lastName,String socialSecurityNumber,double wage,double pieces){
        super(firstName,lastName,socialSecurityNumber);
        this.wage=wage;
        this.pieces=pieces;
    }
     @Override
    public double earnings(){
        return wage*pieces;
    }
     @Override
    public String toString(){
        return String.format("Piece worker employee:%s\nEarnings: %f ",super.toString(),earnings());
    }
}
