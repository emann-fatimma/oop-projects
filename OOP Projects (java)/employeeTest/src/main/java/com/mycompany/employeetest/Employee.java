/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeetest;

/**
 *
 * @author ooohhh
 */
public abstract class Employee {
   private final String firstName;
private final String lastName;
private final String socialSecurityNumber;
// constructor
public Employee(String firstName, String lastName,String socialSecurityNumber){
this. firstName =firstName;
this.lastName= lastName;
this.socialSecurityNumber = socialSecurityNumber;
}
// return first name
public String getFirstName(){
    return firstName;
}
public String getLastName(){
return lastName;
}
//return social security number
public String getSocialSecurityNumber(){
return socialSecurityNumber;
}
// return String representation of Employee object
public String toString(){
return String.format("%s %s social security number: %s" ,
getFirstName(), getLastName() , getSocialSecurityNumber()) ;
}// abstract method must be overridden by concrete subcl asses
public abstract double earnings() ;
}
