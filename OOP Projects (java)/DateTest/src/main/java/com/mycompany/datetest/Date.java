/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.datetest;

/**
 *
 * @author ooohhh
 */
public class Date {
    private int year;
    private int month;
    private int day;
    public Date(int y,int m,int d){
    year=y;
    month=m;
    day=d;
}
    public Date(Date d1){
    year=d1.year;
    month=d1.month;
    day=d1.day;
    }
    public void setYear(int y){
        year=y;
    }
    public void setMonth(int m){
        month=m;
    }
    public void setDay(int d){
        day=d;
    }
    public int getYear(){
        return year;
    }
     public int getMonth(){
        return month;
    }
      public int getDay(){
        return day;
    }
      public void incYear(){
          year=year+1;
      }
      public void incMonth(){
          if(month>=1||month<12)
              month=month+1;
      
          else if(month==12){
              incYear();
              month=1;
          }
      }
       public void incDay(){
           if(day==30){
               incMonth();
               day=1;
           }
           else
               day=day+1;
       } 
       public void dispDate(){
           System.out.println(getDay()+"/"+getMonth()+"/"+getYear());
       }
       public String toString(){
           return String.format("%d/%d/%d",getDay(),getMonth(),getYear());
       }
   
}
