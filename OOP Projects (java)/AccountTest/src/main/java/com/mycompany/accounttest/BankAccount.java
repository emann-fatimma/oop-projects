
package com.mycompany.accounttest;
import java.util.ArrayList;

public class BankAccount {
    private String accname;
    private double balance;
    private  ArrayList<Double>transactionAmount;
    public BankAccount(String accname)
    {
        this.accname=accname;
        balance=500;
        ArrayList<Double>transactionAmount=new ArrayList<>();
    }
    public BankAccount(String accname,double balance)
    {
        this.accname=accname;
        this.balance=balance;
        ArrayList<Double>transactionAmount=new ArrayList<>();
    }
    public void printBalance(){
        System.out.println("Account Balance: "+balance);
         }
    public void deposit(double x){
        balance=balance+x;
        transactionAmount.add(+x);
        if(transactionAmount.size()>5){
            transactionAmount.remove(0);
        }
                else
            transactionAmount.add(+x);
                
    }
    public void withdraw(double x){
        balance=balance-x;
        transactionAmount.add(-x);
         if(transactionAmount.size()>5){
            transactionAmount.remove(0);
        }
                else
            transactionAmount.add(-x);
         }
    public double computeTransactionBalance(){
        double total=0;
        for(double i : transactionAmount){
            total=total+i;
        }
        return total;
    }
    public void printCreditTransactions() 
    {
        System.out.println("Credit transactions among the last 5 transactions are");
        for(double i:transactionAmount){
            if(i<0)
                System.out.println(i);
        }
    }
    
}
