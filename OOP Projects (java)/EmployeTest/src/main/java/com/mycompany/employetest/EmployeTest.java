/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employetest;

/**
 *
 * @author ooohhh
 */
public class EmployeTest {

    public static void main(String[] args) {
        HourlyEmployee He=new HourlyEmployee("Zohaib",123,300);
        PermanentEmployee Pe=new PermanentEmployee("Yar",69,320);
        System.out.println("Income of hourly employee: "+He.Calculate_the_hourly_income()+"\nIncome of Permenant Employee: "+Pe.calculate_the_income());
        System.out.println(He);
        System.out.println(Pe);
    }
}
