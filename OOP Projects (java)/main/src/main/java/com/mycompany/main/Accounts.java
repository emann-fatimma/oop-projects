/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;
public class Accounts {
private int accid;
private String accname;
private int balance;
public Accounts(){
    accname="Zohaib";
    accid=123;
    balance=3500;
}
public Accounts(String name){
    accname=name;
    accid=123;
    balance=5400;
}
public Accounts(String name, int id){
    accname=name;
    accid=id;
    balance=674;
}
public Accounts(String name, int id, int bal){
    accname=name;
    accid=id;
    balance=bal;
}
public Accounts(Accounts ac){
    accname=ac.accname;
    accid=ac.accid;
    balance=ac.balance;
}
public void displayAccount(){
    System.out.println("Account title: "+accname+" Account Id: "+accid+" Account balance: "+balance);
}
public void setaccid(int a){
    accid=a;
}
public void setaccname(String a){
    accname=a;
}
public void setbalance(int a){
    balance=a;
}

public int getaccid(){
    return accid;
}
public String getaccname(){
    return accname;
}
public int getbalance(){
    return balance;
}
public void deposit(int c){
 balance=balance +c;   
}
public void withdraw(int c){
 balance=balance -c;   
}
}