/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.selectionsorttest;

/**
 *
 * @author ooohhh
 */
public class SelectionSortTest {
    
    public static <T extends Comparable<T>> void selectionSort(T[] data){
        for(int i=0;i<data.length-1;i++){
            for(int index=i+1;index<data.length;index++){
                if(data[index].compareTo(data[i])>0){
                T temp=data[i];
                data[i]=data[index];
                data[index]=temp;
               }
            }
        }
    }

    public static void main(String[] args) {
         Integer[] data1={9,2,3,4,5};
        Double[] data2={1.1,2.1,3.1,4.1,2.2,1.4,0.5};
        selectionSort(data1);
        selectionSort(data2);
        for(int i=0;i<data1.length;i++){
            System.out.printf("%d ",data1[i]);
        }
        System.out.println("");
        for(int i=0;i<data2.length;i++){
            System.out.printf("%.2f ",data2[i]);
    }
}
}
