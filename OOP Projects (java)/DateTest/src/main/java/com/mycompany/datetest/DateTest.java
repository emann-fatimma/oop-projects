/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datetest;
import java.util.Scanner;
 
public class DateTest {

    public static void main(String[] args) {
       
      Date d1=new Date(2020,8,15);
      d1.dispDate();
      Date d2=new Date(d1);
      d2.dispDate();
    
    Scanner input=new Scanner(System.in);
    System.out.println("Enter the day: ");
    int day=input.nextInt();
    System.out.println("Enter the month: ");
    int month=input.nextInt();
    System.out.println("Enter the year: ");
    int year=input.nextInt();
    Date d5=new Date(year,month,day);
    Date d3=new Date(d2);
    Date d4=new Date(d3);
    d3.setMonth(9);
    d1.dispDate();
    d2.dispDate();
    d3.dispDate();
    d4.dispDate();
    d5.dispDate();
    int m=d1.getMonth();
    m=9;
    System.out.println("m value is: "+m);
    System.out.println(d1.getMonth());
    }}
