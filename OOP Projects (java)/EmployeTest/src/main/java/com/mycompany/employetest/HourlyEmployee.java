/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employetest;
import java.util.Scanner;
/**
 *
 * @author ooohhh
 */
public class HourlyEmployee extends Employe {
    private int hourlyIncome;
    private int totalHours;
      
      Scanner input = new Scanner(System.in);
    public HourlyEmployee(String name, int empID,int hourlyIncome){
        super(name, empID);
        this.hourlyIncome=hourlyIncome;
        System.out.println("Enter total hours");
        totalHours=input.nextInt();
    }

    public void sethourlyIncome(int x){
        hourlyIncome=x;
    }
    public void settotalHours(int x){
        totalHours=x;
    }
    public double gethourlyIncome(){
        return hourlyIncome;
    }
    public int gettotalHours(){
        return totalHours;
    }
    public int Calculate_the_hourly_income(){
        return (int) (hourlyIncome*totalHours);
    }
    @Override
    public String toString(){
        System.out.println(super.toString());
        return String.format("This month Salary:%d*%d=%d", totalHours,hourlyIncome,Calculate_the_hourly_income());
    }
}
/*public class Invoice implements Payable{
private final String partNumber;
private final String partDescription;
private int quantity;
private double pricePerItem;
public Invoice(String partNumber, String partDescription, int quantity, double pricePerItem)
 {
 if (quantity < 0) // validate quantity 
throw new IllegalArgumentException("Quantity must be >= 0");
 if (pricePerItem < 0.0) // validate pricePerItem
 throw new IllegalArgumentException( "Price per item must be >= 0");
    this.quantity = quantity;
    this.partNumber = partNumber;
    this.partDescription = partDescription;
    this.pricePerItem = pricePerItem;
 }
public String getPartNumber()
 {
 return partNumber; // should validate
 }
 // get description
 public String getPartDescription()
 {
 return partDescription;
 }
 // set quantity
 public void setQuantity(int quantity)
 {
 if (quantity < 0) // validate quantity
 throw new IllegalArgumentException("Quantity must be >= 0");
     this.quantity = quantity;
 }

 // get quantity
 public int getQuantity()
 {
 return quantity;
 }
 // set price per item
 public void setPricePerItem(double pricePerItem)
 {
 if (pricePerItem < 0.0) // validate pricePerItem
 throw new IllegalArgumentException("Price per item must be >= 0");
    this.pricePerItem = pricePerItem;
 }
 // get price per item
 public double getPricePerItem()
 {
 return pricePerItem;
 }
public String toString()
 {
    return String.format("%s: %n%s: %s (%s) %n%s: %d %n%s: $%,.2f", "invoice", "part number", getPartNumber(), getPartDescription(), "quantity", getQuantity(), "price per item", getPricePerItem());
 }
public double getPaymentAmount()
{
    return getQuantity() * getPricePerItem(); // calculate total cost
}
}
