//17. Write a Java program to join two linked lists.
package LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class question17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>(); 
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        
        LinkedList<String> list1 = new LinkedList<>();
        list1.add("ram");
        list1.add("shyam");
        list1.add("rahul");
        list1.add("riya");
        list1.add("shubham");
        list1.add("shree");
        System.out.println("LIST 1: "+list);
        System.out.println("LIST 2: "+list1);
        list.addAll(list1);
        System.out.println("AFTER JOINING BOTH LIST: ");
        System.out.println(list);
    }
}
