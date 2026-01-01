//1. Write a Java program to append the specified element to the end of a linked list.
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("sohan");
        list.add("mohan");
        list.add("siya");
        list.add("riya");
        list.add("rajesh");
        list.add("priya");
        list.add("ronak");
        list.add("rahul");
        
        
        System.out.println("LINKED LIST : "+list);
        System.out.println("Enter any String which you want to append in list : ");
        String elem = sc.nextLine();
        list.addLast(elem);
        System.out.println("LINKED LIST : "+list);
    }
}
