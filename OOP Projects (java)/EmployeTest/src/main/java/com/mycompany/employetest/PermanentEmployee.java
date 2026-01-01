/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employetest;

/**
 *
 * @author ooohhh
 */
public class PermanentEmployee extends Employe {
    private int hourlyIncome;
    
    public PermanentEmployee(String name, int empID,int hourlyIncome) {
        super(name, empID);
        this.hourlyIncome=hourlyIncome;
    }
     public void sethourlyIncome(int x){
        hourlyIncome=x;
    }
      public double gethourlyIncome(){
        return hourlyIncome;
    }
      public int calculate_the_income(){
          return (int) (hourlyIncome*180);
      }
      public String toString(){
         System.out.println(super.toString());
          return String.format("This month Salary is: @%d Pkr/Hour=%d",hourlyIncome,calculate_the_income());
      }
}
