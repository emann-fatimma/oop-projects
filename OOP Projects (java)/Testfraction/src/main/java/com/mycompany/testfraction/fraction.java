/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testfraction;

/**
 *
 * @author ooohhh
 */
public class fraction {
    private int numerator;
    private int denominator;
    public fraction(){
        numerator=3;
        denominator=1;
    }
    public fraction(int numerator,int denominator){
        this.numerator=numerator;
        this.denominator=denominator;
    }
    public void setNumerator(int a){
        numerator=a;
    }
    public int getNumerator(){
        return numerator;
    }
    public void setDenominator(int b){
    
        if(denominator!=0)
                denominator=b;
    }
    public int getDenominator(){
        return denominator;
    }
    public void addNumbers(int num){
        (numerator/denominator)+num;
    }
    public void simplifyFraction(){
        
    }
    public void simplify()
    {
       int temp1= numerator;
       int temp2=denominator;
    }
    public void displayFraction(){
        System.out.println("Fraction is: "+numerator+"/"+denominator);
    }
    
       
}
