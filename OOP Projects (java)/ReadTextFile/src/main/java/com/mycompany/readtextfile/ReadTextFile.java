/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.readtextfile;
import java.util.Scanner;
import java.io.IOException;
import java.lang.IllegalStateException;
import java.util.NoSuchElementException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
/**
 *
 * @author ooohhh
 */
public class ReadTextFile {
    private static Scanner input;

    public static void main(String[] args) {
        openFile();
        readRecords();
        closeFile();
    }
    public static void openFile(){
        try{
        input=new Scanner(Paths.get("clients.txt"));
        }
        catch(IOException io){
            System.out.println("Error Opening file. Terminating...");
            System.exit(1);
        }
    }
    public static void readRecords(){
        System.out.println("Account\tFirst Name\tLast Name\tBalance");
        try{
            while(input.hasNext()){
                System.out.println(input.nextInt() +"\t"+input.next()+"\t"+input.next()+"\t"+input.nextDouble());
            }
        }
            catch(NoSuchElementException e){
                    System.err.println("element does not exist. Terminating...");
                    //System.exit(1);
                    }
        catch(IllegalStateException e){
            System.err.println("Error reading from file. Terminating...");
            //System.exit(1);
        }
    }
    public static void closeFile(){
        if(input!=null)
            input.close();
    }
}
