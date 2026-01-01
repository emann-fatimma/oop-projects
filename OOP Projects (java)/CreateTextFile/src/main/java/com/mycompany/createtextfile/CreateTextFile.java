/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.createtextfile;
import java.io.FileNotFoundException;
import java.lang.SecurityException;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.NoSuchElementException;
import java.util.Scanner;
/**
 *
 * @author ooohhh
 */
public class CreateTextFile {
    private static Formatter output;
    public static void main(String[] args) {
        openFile();
        addRecords();
        closeFile();
    }
    public static void openFile(){
        try{
            output=new Formatter("clients.txt");
        }
        catch(SecurityException s){
            System.out.println("File is secured. Terminating...");
            System.exit(1);
        }
        catch(FileNotFoundException f){
            System.out.println("Error in finding file. Terminating...");
            System.exit(1);
        }
    }
    public static void addRecords(){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter Account Number, first name, last name and balance \nEnter end of file indicator to terminate input");
        while(input.hasNext()){
            try{
                output.format("%d   %s   %s   %2f", input.nextInt(),input.next(),input.next(),input.nextDouble());
            }
            catch(FormatterClosedException f){
                System.out.println("Error writing to file. Terminating...");
                break;
               // System.exit(1);
            }
            catch(NoSuchElementException e){
                System.out.println("Invalid input. Terminating...");
                input.nextLine();
                //System.exit(1);
            }
            System.out.print("Enter 1 to terminate program");
            int x=input.nextInt();
            if(x==1)
                break;
            
        }
    }
    public static void closeFile(){
        if(output !=null)
            output.close();
    }
}
