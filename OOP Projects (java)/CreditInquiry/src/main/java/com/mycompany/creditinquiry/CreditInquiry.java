/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.creditinquiry;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 *
 * @author ooohhh
 */
public class CreditInquiry {
    private final static int[] choices={1,2,3,4};

    public static void main(String[] args) throws IOException {
        int accountType=getRequest();
        while(accountType!=4){
            switch(accountType){
                case 1:
                    System.out.println("Accounts with zero balance");
                    break;    
                case 2:
                    System.out.println("Accounts with credit balance");
                    break;
                case 3:
                    System.out.println("Accounts with debit balance");
                    break;
            }
            readRecords(accountType);
            accountType=getRequest();
            
        }
    }
    private static int getRequest(){
        int request=4;
        System.out.println("Enter Request\n1-zero balance\n2-credit balance\n3-debit balance\n4-end");
        try{
            Scanner input=new Scanner(System.in);
            do{
                System.out.println("?");
                request=input.nextInt();
            }while((request<1)||(request>4));
        }
        catch(NoSuchElementException e){
            System.err.println("Invalid input. Terminating...");
        }
        return choices[request-1];
    }
    private static void readRecords(int accountType) throws IOException{
        try(Scanner input=new Scanner(Paths.get("zeeee.txt")))
        {
            while(input.hasNext()){
                int Account=input.nextInt();
                String firstName=input.next();
                String lastName=input.next();
                double balance=input.nextDouble();
               if(shouldDisplay(accountType,balance))
                    System.out.println(Account+firstName+lastName+balance);
               else
                   input.nextLine();
            }
        }
        catch(NoSuchElementException | IOException | IllegalStateException e){
                System.err.println("Error processing file. Terminating...");
                System.exit(1);
                }
    }
        private static boolean shouldDisplay(int accountType, double balance){
            if((accountType==2)&&(balance<0))
                return true;
            else if((accountType==3)&&(balance>0))
                return true;
            else if((accountType==1)&&(balance==0))
                return true;
            return false;
        }
}
