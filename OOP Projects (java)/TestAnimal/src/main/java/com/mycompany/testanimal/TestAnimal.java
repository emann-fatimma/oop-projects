/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testanimal;
import java.util.ArrayList;
/**
 *
 * @author ooohhh
 */
public class TestAnimal {

    public static void main(String[] args) {
       
       Animal a1=new Animal();
        Fish f1=new Fish();
        Frog fro1=new Frog();
        Bird b1=new Bird();
        ArrayList <Animal> aa=new ArrayList<>();
         aa.add(a1);
        aa.add(f1);
        aa.add(fro1);
        aa.add(b1);
               for(Animal i:aa){
           i.move();
            System.out.println(i.toString());
        }
    }}
