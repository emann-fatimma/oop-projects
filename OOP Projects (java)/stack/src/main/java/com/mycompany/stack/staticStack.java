/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stack;

/**
 *
 * @author ooohhh
 */
public class staticStack {
      private int stackSize;
    private int[] stackArr;
    private int topIndex;
    
    public staticStack(int size){
        stackSize=size;
        stackArr=new int[stackSize];
        topIndex=-1;
    }
    
    public void push(int entry){
        if(this.isStackFull()){
            System.out.println("Stack Overflow");
                    }
        System.out.println("Adding: "+entry);
        stackArr[++topIndex] = entry;
            }
    public int pop(){
        if(this.isStackEmpty()){
    	System.out.println("Stack underflow.");
	}
	int entry = this.stackArr[topIndex--];
	System.out.println("Removed entry: "+entry);
	return entry;
    }
     public int peek() {
         return stackArr[topIndex];
     }
     public boolean isStackEmpty() {
         return (topIndex == -1);
     }
     public boolean isStackFull() {
         return (topIndex == stackSize - 1);
     }
     
     public void search(int x){
         int found=0;
         for(int i=0;i<stackSize;i++){
             if(x==stackArr[i]){
                 System.out.println("Value found at"+i);
                 found++;
             }
             if(found==0)
                 System.out.println("Value not found");
         }
     }
}
