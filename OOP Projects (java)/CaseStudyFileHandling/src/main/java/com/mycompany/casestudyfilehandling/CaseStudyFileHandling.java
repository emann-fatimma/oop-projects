/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.casestudyfilehandling;

import java.util.Scanner;
import java.nio.file.Paths;
/**
 *
 * @author ooohhh
 */
public enum MenuOption{
    ZERO(1),
    CREDIT(2),
    DEBIT(3),
    EXIT(4);
    private int value;
    private MenuOption(int value){
        this.value=value;
    }
}

public class CaseStudyFileHandling {
private Scanner input;
    public static void main(String[] args) {
        //System.out.println("Hello World!");
        private MenuOption[] arr=MenuOption.values();
        
    }
private static void open(){
         input=new Scanner(Paths.get("clients.txt"));
}
private static MenuOption getrequest(){
        int request=4;
         System.out.println("1-for acc number\n2-first name\n3-last name\n4-exit");
         try{
         input=new Scanner(System.in);
         do{    
         System.out.println("?");
         request=input.nextInt();
         
         
}while((request>1||request<4));
}
catch(IOException io){
        System.err.println("error");
}
return arr[request-1];
}
}
