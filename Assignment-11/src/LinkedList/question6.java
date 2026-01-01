//6. Write a Java program to insert elements into the linked list at the first and last positions 
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Mango");
        list.add("Grapes");
        list.add("Watermelon");
        
        System.out.println("ORIGINAL LIST");
        System.out.println(list);
        
        System.out.println("Enter the Element for first postion");
        String first = sc.nextLine();
        list.addFirst(first);
        System.out.println("Enter the Element for Last postion");
        String last = sc.nextLine();
        list.addLast(last);
        
        System.out.println("LIST AFTER ADDING FIRST AND LAST");
        System.out.println("LIST : "+list);
    }
}
