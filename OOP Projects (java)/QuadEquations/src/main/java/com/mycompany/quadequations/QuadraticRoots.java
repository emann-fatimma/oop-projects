/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quadequations;

/**
 *
 * @author ooohhh
 */
public class QuadraticRoots {
    private int a;
    private int b;
    private int c;
    public void setA(int a){
        this.a=a;
    }
    public void setB(int b){
        this.b=b;
    }
    public void setC(int c){
        this.b=b;
    }
    public int getA(){
        return a;
    }
    public int getB(){
        return b;
    }
    public int getC(){
        return c;
    }
    public void computeRoots(){
        double disc=(b*b)-(4*a*c);
        if(disc>0){
            double root1=(-b+Math.sqrt(disc))/2*a;
            double root2=(-b-Math.sqrt(disc))/2*a;
            System.out.println("Roots are x="+root1+" y="+root2);
        }
        else if(disc==0){
            double root=-b/2*a;
            System.out.println("Root is "+root);
        }
        else if(disc<0){
            double real=-b/(2*a);
            double imaginary=Math.sqrt(-disc)/(2*a);
            System.out.println("Complex roots are x="+real+" y="+imaginary);
        }
        }
    public void displayRoots(){
        computeRoots();
    }
    
}
