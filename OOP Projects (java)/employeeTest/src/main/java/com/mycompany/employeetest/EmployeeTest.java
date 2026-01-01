/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeetest;
import java.util.Scanner;
/**
 *
 * @author ooohhh
 */
public class EmployeeTest {

    public static void main(String[] args) {
    PieceWorker P=new PieceWorker("Mudassir","Ali","151",350,200);
        SalariedEmployee S=new SalariedEmployee("Zohaib","Yar","123",40000);
        HourlyEmployee H=new HourlyEmployee("Aroosh","Imran","017",300,150);
        CommissionEmployee C=new CommissionEmployee("Eman","Fatiima","031",20000,2);
        BasePlusCommissionEmployee B=new BasePlusCommissionEmployee("Minahil","Ehsan","175",2000,1.5,35000);
        Employee[] E={P,S,H,C,B};
        for(Employee e:E){
            System.out.println(e);
            System.out.println("Earnings: "+e.earnings());
        }
        
    }
}
