//25. Write a Java program to check if a linked list is empty or not.
package LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class question25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list1 = new LinkedList<>(); 
        list1.add("priya");
        list1.add("palak");
        list1.add("atul");
        list1.add("harshita");
        list1.add("ronak");
        list1.add("sohan");
        
        LinkedList<String> list2 = new LinkedList<>();
//        list2.add("ronak");
//        list2.add("dwani");
//        list2.add("sourabh");
//        list2.add("priya");
//        list2.add("ronak");
        
        System.out.println("LIST 1 : "+list1);
        System.out.println("LIST 2 : "+list2); 
        
        System.out.println("list1.isEmpty() : "+list1.isEmpty());
        System.out.println("list2.isEmpty() : "+list2.isEmpty());
    }
}

