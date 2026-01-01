//24. Write a Java program to compare two linked lists.
package LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class question24 {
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
        list2.add("priya");
        list2.add("palak");
        list2.add("atul");
        list2.add("harshita");
        list2.add("ronak");
        list2.add("sohan");
//        list2.add("ronak");
//        list2.add("dwani");
//        list2.add("sourabh");
//        list2.add("priya");
//        list2.add("ronak");
        
        System.out.println(list1.containsAll(list2)); 
    }
}

