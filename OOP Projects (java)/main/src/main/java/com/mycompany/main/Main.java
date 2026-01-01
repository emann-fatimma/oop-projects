package com.mycompany.main;
import java.util.Scanner;
public class Main {

  public static void main(String[] args){
    Accounts acc =new Accounts();
    Scanner input;
     input = new Scanner(System.in);
    acc.displayAccount();
    acc.setaccid(123);
    acc.setbalance(5000);
    acc.setaccname("Zohaib");
    acc.displayAccount();
      System.out.println("Enter deposit Value: ");
     int x=input.nextInt();
    acc.deposit(x);
    acc.displayAccount();
      System.out.println("Enter withdrawl value: ");
     int y=input.nextInt();
    acc.withdraw(y);
    acc.displayAccount();
    Accounts A1=new Accounts();
    A1.displayAccount();
    Accounts A2=new Accounts("B");
    A2.displayAccount();
    Accounts A3=new Accounts("A",78);
    A3.displayAccount();
    Accounts A4=new Accounts("Z",100,1000);
    A4.displayAccount();
    Accounts A5=new Accounts(acc);
    A5.displayAccount();
}
}