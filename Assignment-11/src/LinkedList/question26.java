//26. Write a Java program to replace an element in a linked list.
package LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class question26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list1 = new LinkedList<>(); 
        list1.add("priya");
        list1.add("palak");
        list1.add("atul");
        list1.add("harshita");
        list1.add("ronak");
        list1.add("sohan"); 
        
        System.out.println("LIST 1 : "+list1);
        
        list1.set(2,"motu");
      
        System.out.println("LIST AFTER REPLACING AN ELEMENT");
        System.out.println("LIST 1 "+list1);
    }
}

