/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quadequations;

/**
 *
 * @author ooohhh
 */
import java.lang.Math;
public class QuadEquations {

    public static void main(String[] args) {
        QuadraticRoots roots=new QuadraticRoots();
        roots.setA(6);
        roots.setB(5);
        roots.setC(4);
        System.out.println("Value of a "+roots.getA());
        System.out.println("Value of b "+roots.getB());
        System.out.println("Value of c "+roots.getC());
        roots.displayRoots();
    }
}
