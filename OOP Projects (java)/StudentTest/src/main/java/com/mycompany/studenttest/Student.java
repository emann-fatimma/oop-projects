/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studenttest;

/**
 *
 * @author ooohhh
 */
public class Student {
    private String name;
    private double marks;
    private static int passLimit;
    
    static{
        System.out.println("You are required to pass the course inorder to study further");
    }
    public void setMarks(double marks){
        this.marks=marks;
    }
    public static void updatePasslimit(int x){
        passLimit=x;
    }
    public boolean isPassed(){
        if(marks>=passLimit)
            return true;
        else
            return false;
    }
    public Student(String name,double marks,int passLimit){
        this.name=name;
        this.marks=marks;
        this.passLimit=passLimit;
    }
    public void Result(){
        if(isPassed()==true)
            System.out.println("PASS");
        else
            System.out.println("FAIL");
    }
}
