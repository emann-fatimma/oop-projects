/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studenttest;
import java.util.Scanner;
/**
 *
 * @author ooohhh
 */
public class StudentTest {

    public static void main(String[] args) {
        Student s1=new Student("Zohaib",77,50);
        Scanner input;
        input=new Scanner(System.in);
        System.out.println("Input marks of Student");
        double x=input.nextDouble();
        s1.setMarks(x);
        s1.Result();
    }
}
