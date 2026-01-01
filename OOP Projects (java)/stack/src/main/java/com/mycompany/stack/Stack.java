
package com.mycompany.stack;


public class Stack {

    public static void main(String[] args) {
         Test stack=new Test(4);   
        stack.push(5);
        stack.push(9);
        stack.push(8);
        stack.peek();
        stack.push(10);
        stack.push(5);
        stack.search(5);
        stack.peek();
        stack.pop();
        stack.peek();
    }
}
