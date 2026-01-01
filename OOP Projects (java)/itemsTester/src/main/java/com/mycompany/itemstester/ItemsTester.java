/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.itemstester;
import java.util.Formatter;
import java.util.Scanner;
/**
 *
 * @author ooohhh
 */
public class ItemsTester {
    private static Invoice myInvoice=new Invoice();
    private static Formatter output;
    public static void main(String[] args) {
        Item[] itemsArray=new Items[3];
        processItems(itemsArray);
        
    }
public static Item[] processItems(Item[] itemsArray){
    for(int i = 0;i<itemsArray.length;i++){
        if(itemsArray.get(i)instanceof ItemInvoice){
            myInvoice.setDiscount(10);
        }
        else if(itemsArray.get(i)instanceof PrescriptionItem){
            PrescriptionItem p=new PrescriptionItem(5,2);
              try{
            output=new Formatter("PrescriptionItems.ser");
            }
            catch(SecurityException s){
                System.out.println("File is secured. Terminating...");
                System.exit(1); 
        }
            Scanner input=new Scanner(System.in);
            System.out.println("Enter ID and Name");
            while(input.hasNext()){
                output.format("%d    %s", p.getID(),p.getName());
                System.out.print("Enter 1 to terminate program");
                      int x=input.nextInt();
                      if(x==1)
                          break;
            }
            if(output !=null)
            output.close();
            
            System.out.println("Now Reading file");
            try{
             while(input.hasNext()){
                System.out.println(input.nextInt() +"    "+input.next());
            }}
            catch(IOException io){
                System.out.println("Error in reading file.Terminating...");
            }
            if(input!=null)
            input.close();
        myInvoice.show();
    }
       
}

