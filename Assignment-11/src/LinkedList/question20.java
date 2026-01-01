 //20. Write a Java program to retrieve, but not remove, the first element of a linked list.
package LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class question20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>(); 
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        
        System.out.println("LIST 1: "+list); 
        
        System.out.println(list.getFirst());
        System.out.println("LIST 1: "+list);
    }
}
