
package com.mycompany.accounttest;
import java.util.ArrayList;
import java.util.Scanner;


public class AccountTest {

    public static void main(String[] args) {
        BankAccount A1=new BankAccount("Zohaib");
        BankAccount A2=new BankAccount("Ali",7000);
        A1.deposit(100);
        A1.deposit(20);
        A1.deposit(1);
        A1.deposit(789);
        A1.withdraw(333);
        A1.withdraw(123);
        Scanner input;
         input = new Scanner(System.in);
         System.out.println("Enter deposit Value: ");
         for(int i=0;i<=5;i++){
        double x=input.nextDouble();
        A2.deposit(x);
        }
      
    }
