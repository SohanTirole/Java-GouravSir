 //18. Write a Java program to copy a linked list to another linked list.
package LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class question18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>(); 
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        
        System.out.println("LIST 1: "+list); 
        
        LinkedList<String> list1 = new LinkedList<>(list); 
         
        System.out.println("AFTER COPING LIST: ");
        System.out.println("COPIED LIST: "+list1);
    }
}
